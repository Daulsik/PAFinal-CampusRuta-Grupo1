package lineales;

import datos.Ambiente;


public class ListaDoble {

    private static class Nodo {
        Ambiente dato;
        Nodo siguiente;
        Nodo anterior;

        Nodo(Ambiente dato) {
            this.dato = dato;
            this.siguiente = null;
            this.anterior = null;
        }
    }

    private Nodo primero;
    private Nodo ultimo;
    private int cantidad;

    public ListaDoble() {
        this.primero = null;
        this.ultimo = null;
        this.cantidad = 0;
    }

    /** Inserta una parada al inicio del itinerario. */
    public void agregarAlInicio(Ambiente a) {
        if (a == null) return;
        Nodo nuevo = new Nodo(a);
        if (primero == null) {
            primero = ultimo = nuevo;
        } else {
            nuevo.siguiente = primero;
            primero.anterior = nuevo;
            primero = nuevo;
        }
        cantidad++;
    }

    /** Inserta una parada al final del itinerario. */
    public void agregarAlFinal(Ambiente a) {
        if (a == null) return;
        Nodo nuevo = new Nodo(a);
        if (primero == null) {
            primero = ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            nuevo.anterior = ultimo;
            ultimo = nuevo;
        }
        cantidad++;
    }

    /**
     * Elimina la parada cuyo ambiente tiene ese id.
     * @return true si la eliminó; false si no estaba
     */
    public boolean eliminar(int idAmbiente) {
        Nodo actual = primero;
        while (actual != null) {
            if (actual.dato.getId() == idAmbiente) {
                if (primero == ultimo) { // Caso borde: único nodo
                    primero = ultimo = null;
                } else if (actual == primero) { // Caso borde: primer nodo
                    primero = actual.siguiente;
                    primero.anterior = null;
                } else if (actual == ultimo) { // Caso borde: último nodo
                    ultimo = actual.anterior;
                    ultimo.siguiente = null;
                } else { // Nodo intermedio
                    actual.anterior.siguiente = actual.siguiente;
                    actual.siguiente.anterior = actual.anterior;
                }
                cantidad--;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    /**
     * Busca la parada con ese id de ambiente.
     * @return su posición (0 = primera) o -1 si no está
     */
    public int buscar(int idAmbiente) {
        Nodo actual = primero;
        int pos = 0;
        while (actual != null) {
            if (actual.dato.getId() == idAmbiente) {
                return pos;
            }
            actual = actual.siguiente;
            pos++;
        }
        return -1;
    }

    /** Texto con el recorrido de la primera a la última parada: "A -> B -> C" ("(itinerario vacío)" si no hay). */
    public String recorrerAdelante() {
        if (primero == null) {
            return "(itinerario vacío)";
        }
        StringBuilder sb = new StringBuilder();
        Nodo actual = primero;
        while (actual != null) {
            sb.append(actual.dato.getNombre());
            if (actual.siguiente != null) {
                sb.append(" -> ");
            }
            actual = actual.siguiente;
        }
        return sb.toString();
    }

    /** Texto con el recorrido de la última a la primera parada: "C -> B -> A" ("(itinerario vacío)" si no hay). */
    public String recorrerAtras() {
        if (ultimo == null) {
            return "(itinerario vacío)";
        }
        StringBuilder sb = new StringBuilder();
        Nodo actual = ultimo;
        while (actual != null) {
            sb.append(actual.dato.getNombre());
            if (actual.anterior != null) {
                sb.append(" -> ");
            }
            actual = actual.anterior;
        }
        return sb.toString();
    }

    /** Cantidad de paradas. */
    public int tamanio() {
        return cantidad;
    }

    /** true si no hay paradas. */
    public boolean estaVacia() {
        return primero == null;
    }

    /** Última parada, o null si la lista está vacía. */
    public Ambiente ultimo() {
        return (ultimo != null) ? ultimo.dato : null;
    }

    /** Paradas en orden, de la primera a la última (arreglo vacío si no hay). */
    public Ambiente[] aArreglo() {
        Ambiente[] arreglo = new Ambiente[cantidad];
        Nodo actual = primero;
        int i = 0;
        while (actual != null) {
            arreglo[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return arreglo;
    }
}
