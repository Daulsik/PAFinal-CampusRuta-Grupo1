import datos.Ambiente;
import datos.DatosCampus;
import decision.ArbolDecision;
import grafos.Grafo;
import lineales.ListaDoble;
import lineales.OperacionesEstaticas;
import pilacola.Accion;
import pilacola.Cola;
import pilacola.Pila;
import pilacola.Solicitud;
import recursividad.MergeSort;
import recursividad.Recursion;

import java.util.List;
import java.util.Scanner;

/**
 * ACTIVIDAD 8 - Integración final: menú de CampusRuta.
 *
 * Este programa NO reimplementa nada: solo conecta los módulos de cada actividad.
 * Cada módulo recibe la salida del anterior:
 *
 *   Matriz de afluencia (A2) -> Árbol de decisión (A7) -> destino
 *   destino + Grafo (A6)     -> ruta (BFS y A*) -> distancia total (recursión A5)
 *   ruta                     -> Itinerario, lista doble (A3)
 *   cada cambio del itinerario -> Pila de acciones (A4) para deshacer
 *   destino con turnos       -> Cola de solicitudes (A4) -> reporte con Merge Sort (A5)
 *
 * Si un módulo aún no está implementado (UnsupportedOperationException), el menú
 * lo avisa y sigue funcionando.
 */
public class Main {

    /** Valor que devuelven los métodos de lectura cuando se acaba la entrada (Ctrl+D / Ctrl+Z). */
    private static final int FIN = Integer.MIN_VALUE;
    private static final Scanner ENTRADA = new Scanner(System.in);

    // ---- Datos del campus (A1/A2) ----
    private static final Ambiente[] AMBIENTES = DatosCampus.ambientes();
    private static final int[][] DISTANCIAS = DatosCampus.distancias();
    private static final int[][] AFLUENCIA = DatosCampus.afluencia();
    private static final String[] FRANJAS = DatosCampus.FRANJAS;

    // ---- Módulos de las demás actividades ----
    private static final Grafo GRAFO = new Grafo(DISTANCIAS, coordenadas(true), coordenadas(false)); // A6
    private static final ArbolDecision ARBOL = new ArbolDecision(AMBIENTES, AFLUENCIA); // A7

    // ---- Estado de la sesión del usuario ----
    private static int ubicacion = 0;            // id del ambiente donde está el usuario
    private static int franja = 3;               // índice de la franja horaria actual
    private static Ambiente destino = null;      // último destino recomendado
    private static ListaDoble itinerario = new ListaDoble();        // A3
    private static Pila<Accion> historial = new Pila<>();           // A4 (LIFO)
    private static Cola<Solicitud> solicitudes = new Cola<>();      // A4 (FIFO)
    private static int ultimaSolicitud = 0;

    // =====================================================================
    //  MENÚ PRINCIPAL
    // =====================================================================

    public static void main(String[] args) {
        System.out.println("CampusRuta - Evaluación Integral Final (Actividad 8: integración)");
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int opcion = leerEntero("Elige una opción", 0, 10);
            switch (opcion) {
                case FIN:
                case 0:
                    continuar = false;
                    break;
                case 1:
                    ejecutar("Vector y matriz (A2)", Main::verAmbientes);
                    break;
                case 2:
                    ejecutar("Vector y matriz (A2)", Main::opcionOrdenar);
                    break;
                case 3:
                    ejecutar("Árbol de decisión (A7)", Main::opcionRecomendar);
                    break;
                case 4:
                    ejecutar("Grafo y recursividad (A6, A5)", Main::opcionRuta);
                    break;
                case 5:
                    menuItinerario();
                    break;
                case 6:
                    ejecutar("Pila (A4)", Main::deshacer);
                    break;
                case 7:
                    menuSolicitudes();
                    break;
                case 8:
                    ejecutar("Merge Sort (A5)", Main::reportePrioridad);
                    break;
                case 9:
                    ejecutar("Demostración", Main::demostracion);
                    break;
                case 10:
                    cambiarUbicacionYFranja();
                    break;
                default:
                    break;
            }
        }
        System.out.println("Hasta luego.");
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("================ CampusRuta ================");
        System.out.println("Ubicación: " + AMBIENTES[ubicacion].getNombre()
                + " | Franja: " + FRANJAS[franja]
                + " | Destino: " + (destino == null ? "(sin elegir)" : destino.getNombre()));
        System.out.println("--------------------------------------------");
        System.out.println(" 1. Ver ambientes y afluencia                [A2 vector y matriz]");
        System.out.println(" 2. Ordenar ambientes por afluencia          [A2 ordenamiento]");
        System.out.println(" 3. Recomendar destino                       [A7 árbol de decisión]");
        System.out.println(" 4. Calcular ruta al destino (BFS y A*)      [A6 grafo, A5 recursión]");
        System.out.println(" 5. Itinerario (ver, agregar, quitar)        [A3 lista doble]");
        System.out.println(" 6. Deshacer la última acción                [A4 pila]");
        System.out.println(" 7. Solicitudes de atención                  [A4 cola]");
        System.out.println(" 8. Reporte de solicitudes por prioridad     [A5 Merge Sort]");
        System.out.println(" 9. DEMOSTRACIÓN automática del flujo completo");
        System.out.println("10. Cambiar mi ubicación o franja horaria");
        System.out.println(" 0. Salir");
    }

    // =====================================================================
    //  A2 - Vector y matriz
    // =====================================================================

    private static void verAmbientes() {
        double[] promedio = OperacionesEstaticas.promedioPorFranja(AFLUENCIA);
        System.out.println("Afluencia (% de ocupación) por ambiente y franja:");
        for (int f = 0; f < FRANJAS.length; f++) {
            System.out.println("  F" + (f + 1) + " = " + FRANJAS[f]);
        }
        System.out.printf("%-3s %-26s", "ID", "Ambiente");
        for (int f = 0; f < FRANJAS.length; f++) {
            System.out.printf(" %6s", "F" + (f + 1));
        }
        System.out.println();
        for (int i = 0; i < AMBIENTES.length; i++) {
            System.out.printf("%-3d %-26s", AMBIENTES[i].getId(), AMBIENTES[i].getNombre());
            for (int f = 0; f < FRANJAS.length; f++) {
                System.out.printf(" %6d", AFLUENCIA[i][f]);
            }
            System.out.println();
        }
        System.out.printf("%-30s", "Promedio");
        for (double p : promedio) {
            System.out.printf(" %6.1f", p);
        }
        System.out.println();
    }

    private static void opcionOrdenar() {
        int f = elegirFranja();
        if (f != FIN) {
            ordenarPorAfluencia(f);
        }
    }

    private static void ordenarPorAfluencia(int f) {
        int[] orden = OperacionesEstaticas.ordenarPorAfluencia(AFLUENCIA, f);
        System.out.println("Ambientes de MENOR a MAYOR afluencia en " + FRANJAS[f] + ":");
        for (int k = 0; k < orden.length; k++) {
            System.out.println("  " + (k + 1) + ". " + AMBIENTES[orden[k]].getNombre()
                    + " (" + AFLUENCIA[orden[k]][f] + "%)");
        }
        System.out.println("Comparaciones realizadas por el ordenamiento: "
                + OperacionesEstaticas.ultimasComparaciones());
    }

    // =====================================================================
    //  A7 - Árbol de decisión
    // =====================================================================

    private static void opcionRecomendar() {
        System.out.println("¿Qué necesitas?");
        for (int i = 0; i < ArbolDecision.NECESIDADES.length; i++) {
            System.out.println("  " + (i + 1) + ". " + ArbolDecision.NECESIDADES[i]);
        }
        int n = leerEntero("Necesidad", 1, ArbolDecision.NECESIDADES.length);
        if (n == FIN) {
            return;
        }
        int f = elegirFranja();
        if (f == FIN) {
            return;
        }
        recomendar(n - 1, f);
        if (destino.atiendePorTurnos()) {
            String r = leerLinea("Este ambiente atiende por turnos. ¿Registrar una solicitud de atención? (s/n)");
            if (r != null && r.equalsIgnoreCase("s")) {
                crearSolicitudInteractiva(destino);
            }
        }
    }

    private static void recomendar(int necesidad, int f) {
        franja = f;
        destino = ARBOL.recomendar(necesidad, f);
        System.out.println("Necesidad: " + ArbolDecision.NECESIDADES[necesidad] + " | Franja: " + FRANJAS[f]);
        System.out.println("Recomendación: " + destino.getNombre());
        System.out.println("Razón: " + ARBOL.explicacion());
    }

    // =====================================================================
    //  A6 + A5 - Grafo, rutas y distancia recursiva
    // =====================================================================

    private static void opcionRuta() {
        int[] ruta = calcularRuta();
        if (ruta == null) {
            return;
        }
        String r = leerLinea("¿Cargar la ruta A* como itinerario? (s/n)");
        if (r != null && r.equalsIgnoreCase("s")) {
            cargarItinerario(ruta);
        }
    }

    /** Calcula la ruta con BFS y con A*, muestra ambas y devuelve la de A* (o null si no se pudo). */
    private static int[] calcularRuta() {
        if (destino == null) {
            System.out.println("Aún no hay destino. Usa primero la opción 3 (recomendar destino).");
            return null;
        }
        if (ubicacion == destino.getId()) {
            System.out.println("Ya estás en el destino (" + destino.getNombre() + ").");
            return null;
        }
        Grafo.Resultado resBfs = GRAFO.bfs(ubicacion, destino.getId());
        Grafo.Resultado resAEstrella = GRAFO.aEstrella(ubicacion, destino.getId());
        int[] porTramos = aArreglo(resBfs.camino);
        int exploradosBfs = resBfs.nodosExplorados;
        int[] porDistancia = aArreglo(resAEstrella.camino);
        int exploradosAEstrella = resAEstrella.nodosExplorados;
        if (!resBfs.encontrado || !resAEstrella.encontrado) {
            System.out.println("No existe camino entre " + AMBIENTES[ubicacion].getNombre()
                    + " y " + destino.getNombre() + ".");
            return null;
        }
        System.out.println("Desde " + AMBIENTES[ubicacion].getNombre() + " hasta " + destino.getNombre() + ":");
        mostrarRuta("BFS (menos tramos)    ", porTramos, exploradosBfs);
        mostrarRuta("A*  (menor distancia) ", porDistancia, exploradosAEstrella);
        return porDistancia;
    }

    /** Coordenadas x (o y) de cada ambiente, en el orden de sus ids; las usa la heurística de A*. */
    private static double[] coordenadas(boolean ejeX) {
        Ambiente[] lista = DatosCampus.ambientes();
        double[] c = new double[lista.length];
        for (int i = 0; i < lista.length; i++) {
            c[i] = ejeX ? lista[i].getX() : lista[i].getY();
        }
        return c;
    }

    /** Convierte la lista de ids que devuelve Grafo en el arreglo que usan el resto de métodos. */
    private static int[] aArreglo(java.util.List<Integer> ids) {
        int[] r = new int[ids.size()];
        for (int i = 0; i < r.length; i++) {
            r[i] = ids.get(i);
        }
        return r;
    }

    private static void mostrarRuta(String titulo, int[] ruta, int explorados) {
        System.out.println(titulo + ": " + nombresRuta(ruta));
        System.out.println("      tramos: " + (ruta.length - 1)
                + " | distancia total (recursiva): " + Recursion.distanciaTotal(ruta, DISTANCIAS, 0) + " m"
                + " | nodos explorados: " + explorados);
    }

    // =====================================================================
    //  A3 - Itinerario (lista doblemente enlazada) + A4 pila de acciones
    // =====================================================================

    private static void cargarItinerario(int[] ruta) {
        itinerario = new ListaDoble();
        historial = new Pila<>();
        for (int id : ruta) {
            itinerario.agregarAlFinal(AMBIENTES[id]);
            historial.push(new Accion(Accion.Tipo.AGREGAR_PARADA, AMBIENTES[id]));
        }
        System.out.println("Itinerario cargado con " + itinerario.tamanio()
                + " paradas (el historial de acciones se reinició).");
    }

    private static void menuItinerario() {
        while (true) {
            System.out.println();
            System.out.println("--- Itinerario (lista doble, A3) ---");
            System.out.println(" 1. Ver recorrido hacia adelante");
            System.out.println(" 2. Ver recorrido hacia atrás");
            System.out.println(" 3. Agregar parada");
            System.out.println(" 4. Eliminar parada");
            System.out.println(" 5. Buscar parada");
            System.out.println(" 6. Distancia total del itinerario (recursividad, A5)");
            System.out.println(" 0. Volver");
            int opcion = leerEntero("Opción", 0, 6);
            if (opcion == FIN || opcion == 0) {
                return;
            }
            final int o = opcion;
            ejecutar("Lista doble (A3)", () -> accionItinerario(o));
        }
    }

    private static void accionItinerario(int opcion) {
        switch (opcion) {
            case 1:
                System.out.println("Adelante: " + itinerario.recorrerAdelante());
                break;
            case 2:
                System.out.println("Atrás:    " + itinerario.recorrerAtras());
                break;
            case 3:
                agregarParada();
                break;
            case 4:
                eliminarParada();
                break;
            case 5:
                buscarParada();
                break;
            case 6:
                distanciaItinerario();
                break;
            default:
                break;
        }
    }

    private static void agregarParada() {
        listarAmbientes();
        int id = leerEntero("Id del ambiente a agregar", 0, AMBIENTES.length - 1);
        if (id == FIN) {
            return;
        }
        if (itinerario.buscar(id) != -1) {
            System.out.println("Ese ambiente ya está en el itinerario.");
            return;
        }
        Ambiente ultimo = itinerario.ultimo();
        if (ultimo != null && DISTANCIAS[ultimo.getId()][id] == 0) {
            System.out.println("No hay pasillo directo entre " + ultimo.getNombre() + " y "
                    + AMBIENTES[id].getNombre() + ". Calcula la ruta con la opción 4.");
            return;
        }
        itinerario.agregarAlFinal(AMBIENTES[id]);
        historial.push(new Accion(Accion.Tipo.AGREGAR_PARADA, AMBIENTES[id]));
        System.out.println("Parada agregada. Itinerario: " + itinerario.recorrerAdelante());
    }

    private static void eliminarParada() {
        if (itinerario.estaVacia()) {
            System.out.println("El itinerario está vacío.");
            return;
        }
        System.out.println("Itinerario actual: " + itinerario.recorrerAdelante());
        int id = leerEntero("Id del ambiente a eliminar", 0, AMBIENTES.length - 1);
        if (id == FIN) {
            return;
        }
        if (itinerario.eliminar(id)) {
            historial.push(new Accion(Accion.Tipo.ELIMINAR_PARADA, AMBIENTES[id]));
            System.out.println("Parada eliminada. Itinerario: " + itinerario.recorrerAdelante());
        } else {
            System.out.println("Ese ambiente no está en el itinerario.");
        }
    }

    private static void buscarParada() {
        int id = leerEntero("Id del ambiente a buscar", 0, AMBIENTES.length - 1);
        if (id == FIN) {
            return;
        }
        int pos = itinerario.buscar(id);
        if (pos == -1) {
            System.out.println(AMBIENTES[id].getNombre() + " no está en el itinerario.");
        } else {
            System.out.println(AMBIENTES[id].getNombre() + " es la parada número " + (pos + 1) + ".");
        }
    }

    private static void distanciaItinerario() {
        int[] ids = idsDe(itinerario.aArreglo());
        if (ids.length < 2) {
            System.out.println("Se necesitan al menos 2 paradas para medir distancia.");
            return;
        }
        if (!tramosConectados(ids)) {
            System.out.println("Hay paradas consecutivas sin pasillo directo (por ejemplo, tras eliminar una intermedia).");
            System.out.println("Vuelve a calcular la ruta con la opción 4 para obtener un itinerario válido.");
            return;
        }
        System.out.println("Distancia total del itinerario: "
                + Recursion.distanciaTotal(ids, DISTANCIAS, 0) + " m");
    }

    // =====================================================================
    //  A4 - Pila: deshacer
    // =====================================================================

    private static void deshacer() {
        if (historial.estaVacia()) {
            System.out.println("No hay acciones para deshacer.");
            return;
        }
        Accion accion = historial.pop();
        if (accion.getTipo() == Accion.Tipo.AGREGAR_PARADA) {
            itinerario.eliminar(accion.getAmbiente().getId());
        } else {
            itinerario.agregarAlFinal(accion.getAmbiente());
        }
        System.out.println("Deshecho: " + accion + " | acciones en el historial: " + historial.tamanio());
        System.out.println("Itinerario: " + itinerario.recorrerAdelante());
    }

    // =====================================================================
    //  A4 - Cola: solicitudes de atención / A5 - Merge Sort
    // =====================================================================

    private static void menuSolicitudes() {
        while (true) {
            System.out.println();
            System.out.println("--- Solicitudes de atención (cola FIFO, A4) ---");
            System.out.println(" 1. Registrar solicitud");
            System.out.println(" 2. Atender la siguiente (orden de llegada)");
            System.out.println(" 3. Ver estado de la cola");
            System.out.println(" 0. Volver");
            int opcion = leerEntero("Opción", 0, 3);
            if (opcion == FIN || opcion == 0) {
                return;
            }
            final int o = opcion;
            ejecutar("Cola (A4)", () -> accionSolicitudes(o));
        }
    }

    private static void accionSolicitudes(int opcion) {
        switch (opcion) {
            case 1:
                crearSolicitudInteractiva(destino);
                break;
            case 2:
                atenderSiguiente();
                break;
            case 3:
                estadoSolicitudes();
                break;
            default:
                break;
        }
    }

    private static void crearSolicitudInteractiva(Ambiente sugerido) {
        Ambiente lugar = sugerido;
        if (lugar == null || !lugar.atiendePorTurnos()) {
            System.out.println("Ambientes que atienden por turnos:");
            for (Ambiente a : AMBIENTES) {
                if (a.atiendePorTurnos()) {
                    System.out.println("  " + a.getId() + ". " + a.getNombre());
                }
            }
            int id = leerEntero("Id del ambiente", 0, AMBIENTES.length - 1);
            if (id == FIN) {
                return;
            }
            if (!AMBIENTES[id].atiendePorTurnos()) {
                System.out.println(AMBIENTES[id].getNombre() + " no atiende por turnos.");
                return;
            }
            lugar = AMBIENTES[id];
        }
        String descripcion = leerLinea("Descripción de la solicitud");
        if (descripcion == null) {
            return;
        }
        if (descripcion.isEmpty()) {
            descripcion = "Consulta general";
        }
        int prioridad = leerEntero("Prioridad (1 = alta, 2 = media, 3 = baja)", 1, 3);
        if (prioridad == FIN) {
            return;
        }
        registrarSolicitud(descripcion, prioridad, lugar);
    }

    private static void registrarSolicitud(String descripcion, int prioridad, Ambiente lugar) {
        Solicitud s = new Solicitud(++ultimaSolicitud, descripcion, prioridad, lugar);
        solicitudes.encolar(s);
        System.out.println("Solicitud registrada: " + s + " | pendientes: " + solicitudes.tamanio());
    }

    private static void atenderSiguiente() {
        if (solicitudes.estaVacia()) {
            System.out.println("No hay solicitudes pendientes.");
            return;
        }
        Solicitud s = solicitudes.desencolar();
        System.out.println("Atendiendo (orden de llegada): " + s + " | pendientes: " + solicitudes.tamanio());
    }

    private static void estadoSolicitudes() {
        System.out.println("Solicitudes pendientes: " + solicitudes.tamanio());
        if (!solicitudes.estaVacia()) {
            System.out.println("Siguiente en ser atendida: " + solicitudes.frente());
        }
    }

    private static void reportePrioridad() {
        List<Solicitud> lista = solicitudes.elementos();
        if (lista.isEmpty()) {
            System.out.println("No hay solicitudes pendientes para reportar.");
            return;
        }
        Solicitud[] ordenadas = MergeSort.ordenarPorPrioridad(lista.toArray(new Solicitud[0]));
        System.out.println("Orden de LLEGADA (así se atiende, FIFO):");
        for (Solicitud s : lista) {
            System.out.println("  " + s);
        }
        System.out.println("Orden por PRIORIDAD (reporte con Merge Sort; no cambia la cola):");
        for (Solicitud s : ordenadas) {
            System.out.println("  " + s);
        }
    }

    // =====================================================================
    //  Demostración automática: flujo completo de punta a punta
    // =====================================================================

    private static void demostracion() {
        System.out.println();
        System.out.println("=== DEMOSTRACIÓN: un estudiante llega al campus y quiere estudiar ===");
        ubicacion = 0;
        franja = 3;
        destino = null;
        itinerario = new ListaDoble();
        historial = new Pila<>();
        solicitudes = new Cola<>();
        ultimaSolicitud = 0;

        paso(1, "A2 vector y matriz",
                "Afluencia de todos los ambientes y ranking de la franja " + FRANJAS[franja]);
        verAmbientes();
        ordenarPorAfluencia(franja);
        pausa();

        paso(2, "A7 árbol de decisión", "¿A dónde conviene ir a estudiar en la franja " + FRANJAS[franja] + "?");
        recomendar(0, franja);
        pausa();

        paso(3, "A6 grafo + A5 recursión", "Mejor ruta desde la entrada hasta el destino");
        int[] ruta = calcularRuta();
        if (ruta == null) {
            System.out.println("La demostración se detiene: no hay ruta.");
            return;
        }
        pausa();

        paso(4, "A3 lista doble", "Cargar la ruta A* como itinerario y recorrerlo en ambos sentidos");
        cargarItinerario(ruta);
        System.out.println("Adelante: " + itinerario.recorrerAdelante());
        System.out.println("Atrás:    " + itinerario.recorrerAtras());
        distanciaItinerario();
        pausa();

        paso(5, "A4 pila (LIFO)", "Deshacer la última parada agregada");
        deshacer();
        pausa();

        paso(6, "A4 cola (FIFO)", "Tres solicitudes llegan en orden; se atiende la primera que llegó");
        registrarSolicitud("Constancia de estudios", 3, ambientePorNombre("Secretaría"));
        registrarSolicitud("Préstamo de libro de algoritmos", 2, ambientePorNombre("Biblioteca"));
        registrarSolicitud("Reserva urgente de laboratorio", 1, ambientePorNombre("Laboratorio de sistemas"));
        atenderSiguiente();
        pausa();

        paso(7, "A5 Merge Sort", "Reporte de lo que queda pendiente, ordenado por prioridad");
        reportePrioridad();

        System.out.println();
        System.out.println("=== Fin de la demostración ===");
    }

    private static void paso(int numero, String actividad, String descripcion) {
        System.out.println();
        System.out.println("--- Paso " + numero + " [" + actividad + "] ---");
        System.out.println(descripcion);
    }

    // =====================================================================
    //  Utilidades
    // =====================================================================

    /** Ejecuta una opción protegiendo el menú: si un módulo falla, el programa sigue. */
    private static void ejecutar(String modulo, Runnable accion) {
        try {
            accion.run();
        } catch (UnsupportedOperationException e) {
            System.out.println("El módulo " + modulo + " aún no está implementado.");
        } catch (RuntimeException e) {
            System.out.println("Error en el módulo " + modulo + ": " + e);
        }
    }

    private static void cambiarUbicacionYFranja() {
        listarAmbientes();
        int id = leerEntero("¿Dónde estás? (id del ambiente)", 0, AMBIENTES.length - 1);
        if (id == FIN) {
            return;
        }
        int f = elegirFranja();
        if (f == FIN) {
            return;
        }
        ubicacion = id;
        franja = f;
        System.out.println("Ubicación: " + AMBIENTES[ubicacion].getNombre() + " | Franja: " + FRANJAS[franja]);
    }

    private static int elegirFranja() {
        for (int f = 0; f < FRANJAS.length; f++) {
            System.out.println("  " + (f + 1) + ". " + FRANJAS[f]);
        }
        int n = leerEntero("Franja horaria", 1, FRANJAS.length);
        return n == FIN ? FIN : n - 1;
    }

    private static void listarAmbientes() {
        for (Ambiente a : AMBIENTES) {
            System.out.println("  " + a.getId() + ". " + a.getNombre());
        }
    }

    private static Ambiente ambientePorNombre(String nombre) {
        return AMBIENTES[OperacionesEstaticas.buscarAmbiente(AMBIENTES, nombre)];
    }

    private static String nombresRuta(int[] ruta) {
        StringBuilder sb = new StringBuilder();
        for (int id : ruta) {
            if (sb.length() > 0) {
                sb.append(" -> ");
            }
            sb.append(AMBIENTES[id].getNombre());
        }
        return sb.toString();
    }

    private static int[] idsDe(Ambiente[] paradas) {
        int[] ids = new int[paradas.length];
        for (int i = 0; i < paradas.length; i++) {
            ids[i] = paradas[i].getId();
        }
        return ids;
    }

    private static boolean tramosConectados(int[] ids) {
        for (int i = 0; i < ids.length - 1; i++) {
            if (DISTANCIAS[ids[i]][ids[i + 1]] == 0) {
                return false;
            }
        }
        return true;
    }

    private static void pausa() {
        leerLinea("  [Enter para continuar]");
    }

    /** Lee una línea; devuelve null si ya no hay más entrada. */
    private static String leerLinea(String mensaje) {
        System.out.print(mensaje + ": ");
        if (!ENTRADA.hasNextLine()) {
            System.out.println();
            return null;
        }
        return ENTRADA.nextLine().trim();
    }

    /** Pide un entero entre min y max (incluidos) y repite hasta que sea válido. */
    private static int leerEntero(String mensaje, int min, int max) {
        while (true) {
            String linea = leerLinea(mensaje + " [" + min + "-" + max + "]");
            if (linea == null) {
                return FIN;
            }
            try {
                int valor = Integer.parseInt(linea);
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // se vuelve a pedir abajo
            }
            System.out.println("  Valor no válido: escribe un número entre " + min + " y " + max + ".");
        }
    }
}
