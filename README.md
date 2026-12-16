<!--

-->

# CampusRuta

**Sistema inteligente de rutas, atención y recomendación en el campus**

Evaluación Integral Final · Algoritmo y Estructura de Datos Basados en Inteligencia Artificial

## Enlaces importantes

| Recurso | Enlace |
| --- | --- |
| Video de sustentación (YouTube, no listado) | [PEGAR AQUÍ EL LINK DEL VIDEO] |
| Repositorio en GitHub | [URL DEL REPOSITORIO] |
| Docente con acceso al repositorio (si es privado) | [USUARIO DE GITHUB DEL DOCENTE] |

## Datos del trabajo

| Campo | Detalle |
| --- | --- |
| Institución | ISIL |
| Programa / Carrera | [PROGRAMA O CARRERA] |
| Curso | Algoritmo y Estructura de Datos Basados en Inteligencia Artificial |
| NRC | 4682 |
| Docente | Wilder Julio Espinoza Bravo |
| Fecha de entrega | Martes 15 de diciembre de 2026 (cierre en la plataforma: 23:59) |
| Sustentación | [FECHA Y MODALIDAD DE LA SUSTENTACIÓN] (15 minutos de exposición + 5 de preguntas) |

## Contenido

1. [Integrantes y aporte de cada uno](#1-integrantes-y-aporte-de-cada-uno)
2. [Descripción del problema (A1)](#2-descripción-del-problema-a1)
3. [Cómo se articula la solución](#3-cómo-se-articula-la-solución)
4. [Estructuras utilizadas y justificación](#4-estructuras-utilizadas-y-justificación)
5. [Detalle por actividad (A1 a A8)](#5-detalle-por-actividad-a1-a-a8)
6. [Estructura del repositorio](#6-estructura-del-repositorio)
7. [Cómo ejecutar](#7-cómo-ejecutar)
8. [Guía del menú](#8-guía-del-menú)
9. [Pruebas realizadas](#9-pruebas-realizadas)
10. [Evidencias y capturas](#10-evidencias-y-capturas)
11. [Seguimiento y avances en clases](#11-seguimiento-y-avances-en-clases)
12. [Video de sustentación](#12-video-de-sustentación)
13. [Uso de herramientas de IA](#13-uso-de-herramientas-de-ia)
14. [Limitaciones y mejoras futuras](#14-limitaciones-y-mejoras-futuras)

---

## 1. Integrantes y aporte de cada uno

<!-- Reparto propuesto: ajustarlo a lo que acordó el equipo. Son 5 integrantes (el PDF pide 4 como base y 5 como máximo). El video exige que cada uno diga su aporte; esta tabla lo respalda por escrito. -->

| N° | Nombre completo | Usuario de GitHub | Rol | Actividades | Archivos principales | Aporte en una o dos líneas |
| --- | --- | --- | --- | --- | --- | --- |
| 1 | Huamancha Perez, Jose Jossimar | [@Daulsik](https://github.com/Daulsik) | Coordinación, repositorio e integración | A1, A8 | `README.md`, `src/Main.java`, `src/datos/` | [QUÉ HIZO] |
| 2 | Valdiviezo Castillo, Gabriel Sebastian | [@ToxicValdo](https://github.com/ToxicValdo) | FIFO y LIFO | A4 | `src/pilacola` | Explicar y Justificar el uso de FIFO y LIFO |
| 3 | Paco Becerra, Juan Steve | [@XEPHAROS](https://github.com/XEPHAROS) | Estructuras lineales dinámicas  | A3 | `src/pilacola/`, `src/recursividad/` | [QUÉ HIZO] |
| 4 | Mora Mendieta, Marvin | [@moramendieta1208](https://github.com/moramendieta1208) | Estructuras lineales | A6 | `src/grafos/Grafo.java` | aplicacion de los recorridos |
| 5 | Mucho Mamani, Richard | [@RichardMucho](https://github.com/RichardMucho) | Recursividad y Ordenamiento Recursivo| A5 | `src/recursividad/`, `docs/capturas/` | [QUÉ HIZO] |

Cada integrante revisó y ejecutó el código de al menos otro compañero (revisión cruzada): [QUIÉN REVISÓ A QUIÉN].

---

## 2. Descripción del problema (A1)

<!-- Actividad 1 del PDF: definir el problema real; describir contexto, datos de entrada, restricciones, procesos principales y salida esperada; explicar qué información se gestiona con arreglos o matrices y por qué. Este borrador ya cubre los seis puntos para el caso CampusRuta. Si el equipo cambia de caso, reescribirlo completo. -->

### 2.1 Contexto

En un campus con varios ambientes (aulas, biblioteca, laboratorio, cafetería, secretaría), los estudiantes pierden tiempo decidiendo a dónde ir según la hora y la ocupación de cada lugar, y buscando el camino más conveniente. Además, los ambientes que atienden por turnos (secretaría, laboratorio, biblioteca) reciben solicitudes sin un orden claro de atención.

CampusRuta simula un sistema que resuelve esas cuatro necesidades en un solo programa:

1. Recomienda a qué ambiente ir según la necesidad del estudiante, la franja horaria y la afluencia.
2. Calcula la mejor ruta hasta ese ambiente.
3. Guarda el recorrido como itinerario y permite deshacer los cambios.
4. Gestiona las solicitudes de atención en orden de llegada y las reporta por prioridad.

### 2.2 Datos de entrada

| Dato | Descripción |
| --- | --- |
| Necesidad del usuario | Estudiar, comer, hacer un trámite o usar un laboratorio |
| Franja horaria | Una de 5: 07:00-09:00, 09:00-12:00, 12:00-14:00, 14:00-17:00, 17:00-21:00 |
| Ubicación actual | Uno de los 9 ambientes del campus |
| Catálogo de ambientes | Id, nombre, coordenadas (x, y) en metros y si atiende por turnos |
| Distancias | Matriz de 9 × 9 con los metros de cada pasillo directo (0 = sin pasillo) |
| Afluencia | Matriz de 9 × 5 con el porcentaje de ocupación de cada ambiente en cada franja |
| Solicitudes de atención | Descripción, ambiente de destino y prioridad (1 alta, 2 media, 3 baja) |

### 2.3 Restricciones

- Los datos son simulados y fijos en el código (`src/datos/DatosCampus.java`): 9 ambientes, 13 pasillos y 5 franjas. No hay base de datos ni conexión a internet.
- Solo se puede pasar de un ambiente a otro por un pasillo directo; la distancia se mide en metros.
- La afluencia es un porcentaje entre 0 y 100.
- Las solicitudes se atienden en orden de llegada (FIFO); la prioridad solo se usa para el reporte.
- Interfaz de consola, programada en Java 17 o superior.

### 2.4 Procesos principales

1. Consolidar y ordenar la afluencia por franja (A2).
2. Decidir el destino recomendado con un árbol de decisión (A7).
3. Calcular la ruta con BFS (menos tramos) y con A* (menor distancia) sobre el grafo del campus (A6).
4. Medir la distancia total del recorrido con una función recursiva (A5).
5. Mantener el itinerario en una lista doblemente enlazada (A3).
6. Registrar cada cambio del itinerario en una pila para poder deshacerlo (A4).
7. Registrar y atender solicitudes con una cola, y reportarlas por prioridad con Merge Sort (A4, A5).

### 2.5 Salida esperada

- El ambiente recomendado y la razón de la recomendación.
- La ruta (nombres de los ambientes, número de tramos y metros totales) calculada con BFS y con A*.
- Un itinerario que se puede recorrer hacia adelante y hacia atrás.
- Un historial que permite deshacer la última acción.
- Las solicitudes atendidas en orden de llegada y un reporte ordenado por prioridad.

### 2.6 Esquema entrada, proceso y salida

```text
ENTRADA                          PROCESO                                     SALIDA
necesidad + franja   ->  árbol de decisión (A7)  ->  ambiente recomendado
ubicación + destino  ->  grafo, BFS y A* (A6)    ->  ruta, tramos y metros
ruta                 ->  lista doble (A3)        ->  itinerario en ambos sentidos
cambios              ->  pila (A4)               ->  deshacer
solicitudes          ->  cola (A4) + Merge Sort  ->  atención FIFO y reporte por prioridad
```

### 2.7 Qué información va en vector y en matriz, y por qué

| Estructura | Qué guarda | Por qué es pertinente |
| --- | --- | --- |
| Vector `Ambiente[]` | El catálogo de los 9 ambientes; el índice coincide con el id | El tamaño es conocido y fijo, y se accede a cualquier ambiente por su id en O(1) |
| Vector `String[]` de franjas | Los nombres de las 5 franjas horarias | Tamaño fijo; el índice de la franja es la columna de la matriz de afluencia |
| Matriz `int[][]` de afluencia (9 × 5) | Porcentaje de ocupación por ambiente y franja | Cada dato se identifica con dos índices naturales (ambiente, franja); permite promedios por columna y ordenar por una columna |
| Matriz `int[][]` de distancias (9 × 9) | Metros de cada pasillo directo; 0 si no hay pasillo | Es la matriz de adyacencia ponderada con la que se construye el grafo |

---

## 3. Cómo se articula la solución

`Main` (actividad 8) no reimplementa nada: conecta los módulos. Cada uno recibe la salida del anterior, por eso el sistema es una sola solución y no ejercicios aislados.

```mermaid
flowchart LR
    M["Main: menú (A8)"] --> D["Datos del campus: vector y matriz (A2)"]
    D -->|afluencia| T["Árbol de decisión (A7)"]
    T -->|destino| G["Grafo: BFS y A* (A6)"]
    G -->|ruta| L["Itinerario: lista doble (A3)"]
    L -->|cada cambio| P["Historial: pila (A4)"]
    T -->|destino con turnos| C["Solicitudes: cola (A4)"]
    R["Recursividad (A5)"] -->|distancia total| L
    R -->|Merge Sort por prioridad| C
```

---

## 4. Estructuras utilizadas y justificación

<!-- Cada responsable revisa y completa la fila de su estructura. Esta tabla es la evidencia directa del criterio "Aplicación y justificación de algoritmos y estructuras" (3 puntos): ninguna estructura debe quedar sin su "por qué esta y no otra". Las complejidades deben coincidir con lo que realmente implementaron. -->

| Act. | Estructura | Dónde se usa | Por qué esta y no otra | Complejidad |
| --- | --- | --- | --- | --- |
| A2 | Vector `Ambiente[]` | `src/datos/DatosCampus.java` | Catálogo fijo con acceso directo por id | Acceso O(1); recorrido y búsqueda O(n) |
| A2 | Matriz de afluencia | `src/datos/`, `src/lineales/OperacionesEstaticas.java` | Dos índices naturales (ambiente, franja) | Recorrer O(n · m) |
| A2 | Ordenamiento burbuja con contador | `src/lineales/OperacionesEstaticas.java` | [POR QUÉ BURBUJA Y QUÉ SE OBSERVA CON EL CONTADOR] | [MEJOR Y PEOR CASO] |
| A3 | Lista doblemente enlazada | `src/lineales/ListaDoble.java` | El itinerario cambia de tamaño y se recorre en ambos sentidos; eliminar un nodo usa su enlace anterior sin volver a buscarlo. [CONFIRMAR CON LA IMPLEMENTACIÓN] | Recorrer y buscar O(n); insertar al final O(1) si hay puntero al último |
| A4 | Pila | `src/pilacola/Pila.java` | El último cambio es el primero que se deshace (LIFO); una cola desharía primero el cambio más antiguo | push, pop y peek O(1) |
| A4 | Cola | `src/pilacola/Cola.java` | Las solicitudes se atienden en orden de llegada (FIFO); una pila atendería primero a la última persona | encolar y desencolar O(1) |
| A5 | Recursividad (distancia total) | `src/recursividad/Recursion.java` | Suma de tramos que se define sobre una versión más corta del mismo problema. [CASO BASE] | O(n) |
| A5 | Merge Sort | `src/recursividad/MergeSort.java` | Divide y vencerás; estable, así que conserva el orden de llegada a igual prioridad | O(n log n) |
| A6 | Grafo con lista de adyacencia | `src/grafos/Grafo.java` | 13 pasillos entre 9 ambientes es un grafo disperso: la lista usa O(V + E) de espacio frente a O(V²) de la matriz. [CONFIRMAR] | Espacio O(V + E) |
| A6 | BFS y A* | `src/grafos/Grafo.java` | BFS da el camino con menos tramos; A* usa una heurística para encontrar el de menor distancia explorando menos nodos | BFS O(V + E); A* depende de la heurística |
| A7 | Árbol de decisión | `src/decision/ArbolDecision.java` | Reglas explícitas e interpretables (IA simbólica); cada decisión se puede explicar. [CONFIRMAR] | Decisión O(altura del árbol) |

---

## 5. Detalle por actividad (A1 a A8)

### A1. Planteamiento del problema y modelado inicial

**Responsable:** Huamancha Perez, Jose Jossimar

La descripción completa está en la [sección 2](#2-descripción-del-problema-a1). Los datos del modelo (ambientes, matriz de distancias y matriz de afluencia) están en `src/datos/DatosCampus.java`.

### A2. Estructuras lineales estáticas (vector y matriz)

**Responsable:** Mora Mendieta, Marvin · **Archivos:** `src/lineales/OperacionesEstaticas.java`, `src/datos/`

<!-- Debe quedar escrito: qué operaciones implementaron sobre el vector y cuáles sobre la matriz (mínimo tres cada una: almacenamiento, recorrido, búsqueda, ordenamiento, conteo, consolidación o análisis), la complejidad de cada una y una captura del contador de comparaciones con datos ordenados y desordenados (mejor y peor caso). -->

- Operaciones sobre el vector: [LISTA Y COMPLEJIDAD]
- Operaciones sobre la matriz: [LISTA Y COMPLEJIDAD]
- Eficiencia observada (mejor y peor caso del ordenamiento): [RESULTADO CON EL CONTADOR]

### A3. Estructuras lineales dinámicas 
**Responsable:** Paco Becerra Juan· **Archivos:** `Actividad3.java`

* **Tipo de lista y justificación:** Se implementó una **Lista Doblemente Enlazada** (`Actividad3`), donde cada nodo (`NodoDoble`) almacena el ambiente del campus y dos punteros (`siguiente` y `anterior`), además de las referencias `inicio`, `ultimo` y `actual`. A diferencia de los arreglos estáticos usados para el catálogo fijo de 9 ambientes (`Ambiente[]`), el itinerario calculado por el grafo  requiere una estructura dinámica que permita insertar paradas intermedias (como *Secretaría* o *Cafetería*) y eliminar ambientes en tiempo de ejecución sin desplazar elementos en memoria (registrando cada cambio en la pila de A4). Frente a una lista simple, el doble enlace habilita un **recorrido bidireccional** (`avanzar` y `retroceder` en **$O(1)$**) por si el estudiante toma un pasillo equivocado y necesita regresar al ambiente previo sin reiniciar desde el origen. Asimismo, se descartó una lista circular porque el desplazamiento tiene un inicio (`inicio.anterior == null`) y un destino final (`ultimo.siguiente == null`), no un ciclo continuo.

* **Operaciones implementadas:**
  * `insertarFinal(String ambiente)` — Inserta un ambiente al final del itinerario en **$O(1)$** utilizando la referencia directa al nodo `ultimo`.
  * `insertarDespuesDe(String referencia, String nuevoAmbiente)` — Inserta una parada intermedia después de un ambiente específico actualizando los enlaces vecinos en **$O(n)$** (búsqueda) y **$O(1)$** (reenlace).
  * `mostrarAdelante()` y `mostrarAtras()` — Recorren el itinerario completo de ida (`inicio -> ultimo`) y de regreso (`ultimo -> inicio`) en **$O(n)$**.
  * `avanzar()` y `retroceder()` — Desplazan el puntero de ubicación `actual` paso a paso en ambos sentidos en **$O(1)$**.
  * `buscar(String ambiente)` — Verifica de forma secuencial si un ambiente está incluido en el itinerario en **$O(n)$**.
  * `eliminar(String ambiente)` — Desconecta un nodo reajustando los punteros `anterior` y `siguiente` en **$O(n)$**.

* **Casos borde probados:**
  * **Lista vacía (`inicio == null`):** Verificación segura al intentar recorrer, avanzar, retroceder, buscar o eliminar sin lanzar `NullPointerException`.
  * **Lista con un único nodo (`inicio == ultimo`):** Eliminación del único ambiente del itinerario restableciendo `inicio`, `ultimo` y `actual` a `null` sin errores de enlace.
  * **Eliminación en los extremos:** Borrado del primer nodo (`actual == inicio`) actualizando `inicio.anterior = null`, y borrado del último nodo (`actual == ultimo`) actualizando `ultimo.siguiente = null`.
  * **Inserción intermedia después del último nodo:** Actualización automática de la referencia `ultimo` cuando la referencia coincide con el final de la ruta.
  * **Navegación en los límites:** Intentar `avanzar()` estando en el destino final (`ultimo`) o `retroceder()` estando en el origen (`inicio`) manteniendo el puntero en el límite sin desbordarse.
<details>
<summary><strong>Ver código completo de <code>Actividad3.java</code></strong></summary>

```java
import java.util.Scanner;

public class Actividad3 {

    public static class NodoDoble {
        public String ambiente;
        public NodoDoble siguiente;
        public NodoDoble anterior;

        public NodoDoble(String ambiente) {
            this.ambiente = ambiente;
            this.siguiente = null;
            this.anterior = null;
        }
    }

    private NodoDoble inicio;
    private NodoDoble ultimo;
    private NodoDoble actual;

    public Actividad3() {
        this.inicio = null;
        this.ultimo = null;
        this.actual = null;
    }

    // inserción al final optimizada O(1)
    public void insertarFinal(String ambiente) {
        NodoDoble nuevo = new NodoDoble(ambiente);
        if (inicio == null) {
            inicio = ultimo = actual = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            nuevo.anterior = ultimo;
            ultimo = nuevo;
        }
    }

    // Inserción intermedia después de un ambiente O(n) busqueda + O(1) enlace
    public boolean insertarDespuesDe(String referencia, String nuevoAmbiente) {
        NodoDoble temp = inicio;
        while (temp != null) {
            if (temp.ambiente.equalsIgnoreCase(referencia)) {
                NodoDoble nuevo = new NodoDoble(nuevoAmbiente);
                nuevo.siguiente = temp.siguiente;
                nuevo.anterior = temp;

                if (temp.siguiente != null) {
                    temp.siguiente.anterior = nuevo;
                } else {
                    ultimo = nuevo;
                }
                temp.siguiente = nuevo;
                return true;
            }
            temp = temp.siguiente;
        }
        return false;
    }

    // recorrido hacia adelante O(n)
    public void mostrarAdelante() {
        if (inicio == null) {
            System.out.println("Itinerario vacío (NULL).");
            return;
        }
        NodoDoble temp = inicio;
        System.out.print("Itinerario (Ida):     ");
        while (temp != null) {
            if (temp == actual) {
                System.out.print("[" + temp.ambiente + " (ESTAS AQUI)] <-> ");
            } else {
                System.out.print(temp.ambiente + " <-> ");
            }
            temp = temp.siguiente;
        }
        System.out.println("NULL");
    }

    // recorrido hacia atrás O(n)
    public void mostrarAtras() {
        if (ultimo == null) {
            System.out.println("Itinerario vacío (NULL).");
            return;
        }
        NodoDoble temp = ultimo;
        System.out.print("Itinerario (Regreso): ");
        while (temp != null) {
            System.out.print(temp.ambiente + " <-> ");
            temp = temp.anterior;
        }
        System.out.println("NULL");
    }

    // Navegacion bidireccional paso a paso: O(1)
    public void avanzar() {
        if (actual != null && actual.siguiente != null) {
            actual = actual.siguiente;
            System.out.println("-> Avanzando a: " + actual.ambiente);
        } else {
            System.out.println("-> Ya estás en el destino final (o itinerario vacío).");
        }
    }

    public void retroceder() {
        if (actual != null && actual.anterior != null) {
            actual = actual.anterior;
            System.out.println("<- Retrocediendo a: " + actual.ambiente);
        } else {
            System.out.println("<- Ya estás en el punto de inicio (o itinerario vacío).");
        }
    }

    // Busqueda secuencial: O(n)
    public boolean buscar(String ambiente) {
        NodoDoble temp = inicio;
        while (temp != null) {
            if (temp.ambiente.equalsIgnoreCase(ambiente)) {
                return true;
            }
            temp = temp.siguiente;
        }
        return false;
    }

    // Eliminación segura cubriendo casos borde: O(n)
    public boolean eliminar(String ambiente) {
        NodoDoble temp = inicio;
        while (temp != null) {
            if (temp.ambiente.equalsIgnoreCase(ambiente)) {
                if (inicio == ultimo) { // Caso borde: único nodo
                    inicio = ultimo = actual = null;
                } else if (temp == inicio) { // Caso borde: primer nodo
                    inicio = temp.siguiente;
                    inicio.anterior = null;
                    if (actual == temp) actual = inicio;
                } else if (temp == ultimo) { // Caso borde: último nodo
                    ultimo = temp.anterior;
                    ultimo.siguiente = null;
                    if (actual == temp) actual = ultimo;
                } else { // Nodo intermedio
                    temp.anterior.siguiente = temp.siguiente;
                    temp.siguiente.anterior = temp.anterior;
                    if (actual == temp) actual = temp.siguiente;
                }
                return true;
            }
            temp = temp.siguiente;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Actividad3 itinerario = new Actividad3();

        itinerario.insertarFinal("Aulas");
        itinerario.insertarFinal("Cafetería");
        itinerario.insertarFinal("Biblioteca");

        int opcion;
        do {
            System.out.println("\n=== CAMPUSRUTA - A3: LISTA DOBLEMENTE ENLAZADA ===");
            itinerario.mostrarAdelante();
            System.out.println("1. Agregar ambiente al final");
            System.out.println("2. Insertar parada intermedia");
            System.out.println("3. Avanzar al siguiente ambiente");
            System.out.println("4. Retroceder al ambiente anterior");
            System.out.println("5. Mostrar recorrido inverso (Regreso)");
            System.out.println("6. Buscar ambiente en el itinerario");
            System.out.println("7. Eliminar ambiente del itinerario");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del ambiente a agregar: ");
                    itinerario.insertarFinal(sc.nextLine());
                    System.out.println("-> Ambiente agregado.");
                    break;
                case 2:
                    System.out.print("Insertar después de: ");
                    String ref = sc.nextLine();
                    System.out.print("Nuevo ambiente: ");
                    String nuevo = sc.nextLine();
                    System.out.println(itinerario.insertarDespuesDe(ref, nuevo)
                            ? "-> Parada intermedia insertada."
                            : "-> Ambiente de referencia no encontrado.");
                    break;
                case 3:
                    itinerario.avanzar();
                    break;
                case 4:
                    itinerario.retroceder();
                    break;
                case 5:
                    itinerario.mostrarAtras();
                    break;
                case 6:
                    System.out.print("Ambiente a buscar: ");
                    System.out.println(itinerario.buscar(sc.nextLine())
                            ? "-> SÍ está en el itinerario."
                            : "-> NO está en el itinerario.");
                    break;
                case 7:
                    System.out.print("Ambiente a eliminar: ");
                    System.out.println(itinerario.eliminar(sc.nextLine())
                            ? "-> Ambiente eliminado."
                            : "-> Ambiente no encontrado.");
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
        sc.close();
    }
}
```
</details>

### A4. Estructuras LIFO y FIFO (pila y cola)

**Responsable:** Valdiviezo Castillo, Gabriel Sebastian · **Archivos:** `src/pilacola/Pila.java`, `src/pilacola/Cola.java`

<!-- Debe quedar escrito: por qué pila en el historial y por qué cola en las solicitudes (el PDF exige explicar por qué una y no la otra en cada escenario); cómo se controla pila o cola vacía; si se implementaron con vector o con nodos. -->

- Pila (historial para deshacer): [JUSTIFICACIÓN Y CÓMO SE IMPLEMENTÓ]
- Cola (solicitudes de atención): [JUSTIFICACIÓN Y CÓMO SE IMPLEMENTÓ]

### A5. Recursividad y ordenamiento recursivo

**Responsable:** Mucho Mamani, Richard · **Archivos:** `src/recursividad/Recursion.java`, `src/recursividad/MergeSort.java`

<!-- Debe quedar escrito: el caso base y la llamada recursiva de cada algoritmo, señalados también con comentarios CASO BASE y LLAMADA RECURSIVA en el código; el árbol de llamadas de un ejemplo pequeño (por ejemplo, un vector de 8 elementos) como captura o diagrama. -->

- Operación recursiva del problema

En el proyecto CampusRuta: Sistema inteligente de rutas, atención y recomendación en el campus, se implementan dos algoritmos recursivos que permiten resolver problemas relacionados con el recorrido de los estudiantes y la gestión de solicitudes de atención.  

El primero permite calcular la distancia total de una ruta entre los ambientes del campus. El segundo utiliza el algoritmo Merge Sort para ordenar las solicitudes según su prioridad, conservando el orden de llegada cuando tienen la misma prioridad. 


1- Recursiva 

Descripción: 

CampusRuta implementa una operación recursiva mediante el método distanciaTotal(), perteneciente a la clase Recursion.java. Su finalidad es calcular la distancia total que recorrerá un estudiante desde su ubicación actual hasta el ambiente recomendado. 

El método distanciaTotal() permite calcular cuántos metros recorrerá un estudiante desde su ubicación actual hasta el ambiente recomendado por CampusRuta. 

Su funcionamiento consiste en sumar la distancia entre dos ambientes consecutivos y volver a llamar al mismo método para calcular los siguientes tramos. 

 1- Caso base: Cuando se llega al último ambiente de la ruta, devuelve 0 porque ya no existen más distancias que sumar. 

 2- Llamada recursiva: Suma la distancia del tramo actual con el resultado de la siguiente llamada, incrementando la posición i en uno. 

Ejemplo Practico: 



<img width="623" height="122" alt="Captura de pantalla 2026-12-15 180553" src="https://github.com/user-attachments/assets/26ce2aca-884c-4de4-801b-a2bc23e2a2d6" />


El cálculo recursivo sería: 

120 + 80 + 60 = 260 metros 

- Merge Sort: caso base, llamada recursiva 

Descripción: 

CampusRuta utiliza el algoritmo Merge Sort. El método ordenará las solicitudes de atención por prioridad, manteniendo el orden de llegada cuando dos solicitudes tengan la misma prioridad. 

La implementación debe cumplir cuatro condiciones: 

- Dividir el arreglo en dos mitades. 

- Ordenar cada mitad mediante llamadas recursivas. 

- Combinar las mitades comparando las prioridades. 

- Mantener el arreglo original sin modificaciones y devolver una copia ordenada. 

El algoritmo Merge Sort utiliza la técnica de divide y vencerás para ordenar las solicitudes de atención de CampusRuta. 

 Funcionamiento: 

1- Caso base: Cuando el arreglo tiene un solo elemento o está vacío (inicio >= fin), termina la recursividad porque ya está ordenado. 

2- División: Se calcula la posición media para separar el arreglo en dos partes.  

3- Llamada recursiva: Se vuelve a ejecutar el método ordenarRecursivo() para ordenar cada mitad. 

4- Combinación: El método combinar() compara las prioridades y construye una lista ordenada. 

- Ejemplo de árbol de llamadas

Árbol de llamadas recursivas

Para demostrar su funcionamiento, se utiliza un vector de 8 elementos que representa las prioridades de ocho solicitudes:

Vector inicial:

[3, 1, 2, 1, 3, 2, 1, 3]

Árbol de división y combinación:

<img width="417" height="454" alt="Captura de pantalla 2026-12-15 183550" src="https://github.com/user-attachments/assets/67e98b06-e2a6-4d06-b911-24f84b25da5a" />

Caso base

El caso base se cumple cuando el vector tiene un solo elemento o está vacío (inicio >= fin). En ese momento, el algoritmo deja de realizar llamadas recursivas porque el elemento ya está ordenado.

Llamada recursiva

El método ordenarRecursivo() se llama a sí mismo para ordenar la primera y la segunda mitad del vector. Después, el método combinar() compara las prioridades y une ambas mitades en orden ascendente.

Resultado del ordenamiento

- Prioridad 1: alta.

- Prioridad 2: media.

- Prioridad 3: baja.

Vector ordenado:

[1, 1, 1, 2, 2, 3, 3, 3]

El algoritmo es estable: cuando dos solicitudes tienen la misma prioridad, conserva su orden original de llegada. Además, trabaja sobre una copia del vector para no modificar los datos originales.

Complejidad del algoritmo

La complejidad temporal de Merge Sort es:

O(n log n)

Esto se debe a que el vector se divide en aproximadamente log n niveles y en cada nivel se procesan los n elementos durante la combinación.

La complejidad espacial es O(n) debido al arreglo auxiliar utilizado para combinar los elementos.
### A6. Grafos y búsqueda

**Responsable:** Marvin Mora Mendieta · **Archivos:** `src/grafos/Grafo.java`

- **Representación del grafo:** El campus se modela como un grafo no dirigido y
  ponderado. Cada ambiente es un vértice (9 en total) y cada pasillo directo es
  una arista (13 en total) cuyo peso son los metros del pasillo. Se eligió una
  **lista de adyacencia** (un `ArrayList` de aristas por cada vértice) y no la
  matriz de 9 × 9. Con 13 pasillos de los 36 pares posibles, el grafo es
  disperso. La lista usa O(V + E) de espacio, frente a O(V²) de la matriz, y
  recorrer los vecinos de un ambiente cuesta solo su grado, no 9 posiciones. La
  lista se construye una sola vez a partir de la matriz de distancias de
  `DatosCampus` (la entrada distancias[i][j] > 0 es un pasillo).

- **BFS (búsqueda en anchura):** Usa una cola FIFO. Se encola el origen y se
  marca como visitado. Luego se desencola un ambiente, se visitan sus vecinos
  no visitados, se guarda de quién llegó cada uno (arreglo `padre[]`) y se
  encolan. Como explora por niveles, el primer momento en que llega al destino
  es con el **menor número de tramos**. La ruta se reconstruye siguiendo `padre[]`
  desde el destino hasta el origen. BFS ignora los metros, por eso puede
  devolver una ruta con pocos tramos pero más larga en distancia.
  Complejidad: O(V + E).

- **A\*:** f(n) = g(n) + h(n), donde g(n) es la distancia real acumulada en metros
  desde el origen hasta n, y h(n) es la distancia euclidiana en línea recta
  entre las coordenadas (x, y) de n y las del destino. Usa una cola de
  prioridad ordenada por f(n). En cada paso expande el ambiente con menor f,
  y si encuentra un camino mejor a un vecino, actualiza su g y su padre. Se
  detiene al sacar el destino de la cola. Es admisible porque cada pasillo mide
  al menos lo que mide la línea recta entre sus extremos, así que h nunca
  sobreestima el costo real y A* devuelve la ruta de **menor distancia**,
  explorando menos nodos que un recorrido sin heurística.
  Complejidad: depende de la heurística; en el peor caso O(E log V).

- **Utilidad del resultado:** La ruta es el recorrido que se entrega al estudiante
  hacia el ambiente recomendado por el árbol de decisión (A7). El resultado
  (lista de ambientes, tramos y metros) alimenta la lista doble del itinerario
  (A3), y la distancia total se verifica con la función recursiva (A5). BFS
  responde "¿cuál es el camino con menos cambios de pasillo?" y A*
  "¿cuál es el camino más corto en metros?", y el sistema muestra ambos.
  Caso de comparación: de Auditorio a Laboratorio de sistemas, A* da
  Auditorio, Cafetería, Biblioteca, Sala de estudio, Laboratorio con 145 m,
  mientras que BFS da 4 tramos.







### A7. Árbol de decisión (IA básica)

**Responsable:** - · **Archivos:** `src/decision/ArbolDecision.java`

<!-- Debe quedar escrito: diagrama del árbol (nodos de decisión, ramas, hojas); qué decisión produce dentro del sistema; relación con la IA básica del sílabo (IA simbólica, árboles de decisión, interpretabilidad); límites frente a machine learning. Opcional: entropía y ganancia de información para justificar el orden de las preguntas. -->

- Diagrama del árbol: [DIAGRAMA O CAPTURA]
- Decisión que produce: [TEXTO]
- Relación con IA básica: [TEXTO]
- Limitaciones: [TEXTO]

### A8. Integración final y sustentación

**Responsable:** Huamancha Perez, Jose Jossimar · **Archivos:** `src/Main.java`, este `README.md`

`Main` muestra un menú de consola que ejecuta cada módulo y protege el programa: si un módulo falla, avisa y el menú sigue funcionando. La opción 9 recorre automáticamente el flujo completo (A2, A7, A6 con A5, A3, A4 y A5) y es lo que se muestra en el video. El resto de entregables de la actividad son el repositorio, este README, el [video](#12-video-de-sustentación) y la exposición final.

---

## 6. Estructura del repositorio

```text
campusruta/
├── README.md
├── .gitignore
├── src/
│   ├── Main.java                 menú de integración (A8)
│   ├── datos/                    Ambiente y DatosCampus: ambientes, distancias, afluencia (A1, A2)
│   ├── lineales/                 OperacionesEstaticas y ListaDoble (A2, A3)
│   ├── pilacola/                 Pila, Cola, Solicitud y Accion (A4)
│   ├── recursividad/             Recursion y MergeSort (A5)
│   ├── grafos/                   Grafo, BFS y A* (A6)
│   └── decision/                 ArbolDecision (A7)
├── docs/
│   ├── CONTRATO.md               firmas que usa Main (uso interno del equipo)
│   └── capturas/                 evidencias de ejecución y diagramas
└── pruebas/                      pruebas (opcional)
```

---

## 7. Cómo ejecutar

**Requisito:** Java 17 o superior (`java -version` y `javac -version` deben funcionar).

**Linux o macOS**

```bash
git clone [URL DEL REPOSITORIO]
cd [CARPETA DEL REPOSITORIO]
find src -name "*.java" > fuentes.txt
javac -encoding UTF-8 -d out @fuentes.txt
java -cp out Main
```

**Windows (símbolo del sistema)**

```bat
git clone [URL DEL REPOSITORIO]
cd [CARPETA DEL REPOSITORIO]
javac -encoding UTF-8 -d out src\Main.java src\datos\*.java src\lineales\*.java src\pilacola\*.java src\recursividad\*.java src\grafos\*.java src\decision\*.java
java -cp out Main
```

**Windows (PowerShell)**

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Path src -Filter *.java).FullName
java -cp out Main
```

Si en Windows las tildes se ven mal, ejecutar antes `chcp 65001` y lanzar el programa con `java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out Main`.

**Demostración rápida:** al abrir el menú, elegir la opción **9** y presionar Enter en cada pausa.

---

## 8. Guía del menú

| Opción | Qué hace | Actividad |
| --- | --- | --- |
| 1 | Muestra los ambientes, la afluencia por franja y los promedios | A2 |
| 2 | Ordena los ambientes por afluencia en una franja y muestra las comparaciones | A2 |
| 3 | Recomienda un destino según necesidad y franja, y explica la razón | A7 |
| 4 | Calcula la ruta al destino con BFS y A*, con tramos, metros y nodos explorados | A6, A5 |
| 5 | Submenú del itinerario: ver en ambos sentidos, agregar, eliminar, buscar y medir distancia | A3, A5 |
| 6 | Deshace la última acción del itinerario | A4 |
| 7 | Submenú de solicitudes: registrar, atender la siguiente y ver el estado | A4 |
| 8 | Reporte de solicitudes pendientes ordenado por prioridad (la cola no cambia) | A5 |
| 9 | Demostración automática del flujo completo | A8 |
| 10 | Cambia la ubicación del usuario y la franja horaria | A8 |

---

## 9. Pruebas realizadas

<!-- Completar la columna "Resultado" después de ejecutar con los módulos ya implementados por cada responsable. Agregar los casos borde propios de cada módulo. -->

| N° | Caso | Entrada | Resultado esperado | Resultado obtenido |
| --- | --- | --- | --- | --- |
| 1 | Recomendar estudio por la tarde | Estudiar, franja 14:00-17:00 | Sala de estudio (70 % frente a 85 % de la Biblioteca) | [OK / FALLA] |
| 2 | Recomendar estudio por la noche | Estudiar, franja 17:00-21:00 | Biblioteca (75 % frente a 80 % de la Sala de estudio) | [OK / FALLA] |
| 3 | Ruta corta | Entrada principal a Sala de estudio | 3 tramos y 125 m | [OK / FALLA] |
| 4 | Ruta donde A* mejora a BFS | Auditorio a Laboratorio de sistemas | A*: 145 m (Auditorio, Cafetería, Biblioteca, Sala de estudio, Laboratorio); BFS: 4 tramos | [OK / FALLA] |
| 5 | Deshacer sin historial | Opción 6 al iniciar | Mensaje "No hay acciones para deshacer" | [OK / FALLA] |
| 6 | Atender sin solicitudes | Opción 7, atender siguiente, con la cola vacía | Mensaje "No hay solicitudes pendientes" | [OK / FALLA] |
| 7 | Agregar parada sin pasillo directo | Itinerario terminado en Secretaría; agregar Biblioteca | Rechazo con mensaje y sugerencia de usar la opción 4 | [OK / FALLA] |
| 8 | Entrada inválida | Escribir letras o un número fuera de rango en el menú | El programa vuelve a pedir el dato sin cerrarse | [OK / FALLA] |
| 9 | [CASO BORDE DE LA LISTA: ELIMINAR EL ÚNICO NODO] | [ENTRADA] | [ESPERADO] | [OK / FALLA] |
| 10 | [CASO BORDE DE LA COLA O DE MERGE SORT] | [ENTRADA] | [ESPERADO] | [OK / FALLA] |

---

## 10. Evidencias y capturas

<!-- Guardar las imágenes en docs/capturas/ con estos nombres (o cambiar los enlaces). Capturar con los módulos definitivos. -->

| Evidencia | Captura |
| --- | --- |
| Menú principal | ![Menú principal](docs/capturas/01-menu-principal.png) |
| Afluencia y ordenamiento (A2) | ![A2](docs/capturas/02-afluencia-ordenamiento.png) |
| Recomendación del árbol de decisión (A7) | ![A7](docs/capturas/03-recomendacion.png) |
| Rutas con BFS y A* (A6, A5) | ![A6](docs/capturas/04-rutas-bfs-astar.png) |
| Itinerario en ambos sentidos (A3) | ![A3](docs/capturas/05-itinerario.png) |
| Deshacer con la pila (A4) | ![A4 pila](docs/capturas/06-deshacer.png) |
| Cola de solicitudes (A4) | ![A4 cola](docs/capturas/07-solicitudes.png) |
| Reporte con Merge Sort (A5) | ![A5](docs/capturas/08-reporte-prioridad.png) |
| Demostración completa (opción 9) | ![Demostración](docs/capturas/09-demostracion.png) |
| Historial de commits del equipo | ![Commits](docs/capturas/10-historial-commits.png) |

---

## 11. Seguimiento y avances en clases

<!-- Criterio de la rúbrica (3 puntos): asistencia a las clases entre semana, avances mostrados y uso de la retroalimentación del docente. Registrar aquí cada sesión en la que se mostró avance. -->

| Fecha | Sesión o clase | Qué se mostró | Retroalimentación del docente | Qué se ajustó |
| --- | --- | --- | --- | --- |
| [FECHA] | [SESIÓN] | [AVANCE] | [COMENTARIO] | [CAMBIO] |
| [FECHA] | [SESIÓN] | [AVANCE] | [COMENTARIO] | [CAMBIO] |

El historial de commits de [URL DEL REPOSITORIO]/commits/main muestra el trabajo de los cinco integrantes.

---

## 12. Video de sustentación

**Link del video (YouTube, no listado):** [PEGAR AQUÍ EL LINK DEL VIDEO]

Duración: [MINUTOS]. Participan con cámara prendida: Huamancha Perez Jose Jossimar, Valdiviezo Castillo Gabriel Sebastian, Paco Becerra Juan Steve, Mora Mendieta Marvin y Mucho Mamani Richard.

| Minutos | Bloque | Quién habla |
| --- | --- | --- |
| [0:00-1:00] | Presentación del equipo, del curso y del caso | [NOMBRE] |
| [1:00-2:30] | Problema y modelado (A1) | [NOMBRE] |
| [2:30-5:30] | Vector, matriz y lista doble (A2, A3) | [NOMBRE] |
| [5:30-8:30] | Pila, cola y recursividad (A4, A5) | [NOMBRE] |
| [8:30-10:30] | Grafo y búsqueda (A6) | [NOMBRE] |
| [10:30-12:00] | Árbol de decisión e IA básica (A7) | [NOMBRE] |
| [12:00-14:00] | Demostración integrada (A8) | [NOMBRE] |
| [14:00-15:00] | Decisiones técnicas y aporte de cada integrante | Todos |

---

## 13. Uso de herramientas de IA

<!-- Sección opcional pero recomendable: las sesiones 5 a 15 trabajaron con IA como apoyo crítico y no como sustituto. Completar con honestidad: qué herramienta se usó, para qué y qué se verificó o corrigió. Si no se usó IA en alguna parte, escribirlo. -->

| Integrante | Herramienta | Para qué se usó (resumen del pedido) | Qué se verificó o corrigió | Archivo |
| --- | --- | --- | --- | --- |
| [NOMBRE] | [HERRAMIENTA] | [PARA QUÉ] | [QUÉ SE REVISÓ] | [ARCHIVO] |

Todo el código fue leído, ejecutado y entendido por el equipo, y cada integrante puede explicar cualquier módulo.

---

## 14. Limitaciones y mejoras futuras

- Los datos del campus son simulados y fijos; una versión real los leería de un archivo o de una base de datos.
- La interfaz es de consola; podría ser gráfica o web.
- La heurística de A* usa distancia euclidiana, que sirve porque los pasillos miden al menos la línea recta; con tiempos de caminata o pisos distintos habría que redefinirla.
- El árbol de decisión usa reglas escritas a mano; no aprende de los datos. Con muchas variables conviene un modelo de machine learning, que es menos interpretable pero escala mejor.
- Deshacer la eliminación de una parada la vuelve a agregar al final del itinerario, no en su posición original.
- [AGREGAR LIMITACIONES PROPIAS DE CADA MÓDULO]

---

