package lineales;

import datos.Ambiente;

/**
 * ACTIVIDAD 3 - Lista doblemente enlazada de paradas (itinerario del usuario).
 * RESPONSABLE: [NOMBRE DEL INTEGRANTE DE A3].
 *
 * *** ESQUELETO VACÍO: implementa la lista con tu propia clase Nodo (dato, siguiente,
 * anterior) y punteros primero y último, sin java.util. ***
 * NO CAMBIES LAS FIRMAS públicas: Main las usa. Mientras un método lance
 * UnsupportedOperationException, Main avisa "aún no está implementado" y sigue funcionando.
 *
 * Qué pide el PDF para esta actividad:
 *   - recorrido, inserción, búsqueda y eliminación;
 *   - justificar por qué una lista doble y no simple (recorrido en ambos sentidos y
 *     eliminación directa de un nodo);
 *   - probar los casos borde: lista vacía, un solo nodo, eliminar primero, último e intermedio.
 */
public class ListaDoble {

    /** Inserta una parada al inicio del itinerario. */
    public void agregarAlInicio(Ambiente a) {
        // TODO(A3)
        throw new UnsupportedOperationException("A3: agregarAlInicio");
    }

    /** Inserta una parada al final del itinerario. */
    public void agregarAlFinal(Ambiente a) {
        // TODO(A3)
        throw new UnsupportedOperationException("A3: agregarAlFinal");
    }

    /**
     * Elimina la parada cuyo ambiente tiene ese id.
     * @return true si la eliminó; false si no estaba
     */
    public boolean eliminar(int idAmbiente) {
        // TODO(A3): cuidar los casos primero, último, intermedio y único nodo.
        throw new UnsupportedOperationException("A3: eliminar");
    }

    /**
     * Busca la parada con ese id de ambiente.
     * @return su posición (0 = primera) o -1 si no está
     */
    public int buscar(int idAmbiente) {
        // TODO(A3)
        throw new UnsupportedOperationException("A3: buscar");
    }

    /** Texto con el recorrido de la primera a la última parada: "A -> B -> C" ("(itinerario vacío)" si no hay). */
    public String recorrerAdelante() {
        // TODO(A3)
        throw new UnsupportedOperationException("A3: recorrerAdelante");
    }

    /** Texto con el recorrido de la última a la primera parada: "C -> B -> A" ("(itinerario vacío)" si no hay). */
    public String recorrerAtras() {
        // TODO(A3): usar los enlaces "anterior".
        throw new UnsupportedOperationException("A3: recorrerAtras");
    }

    /** Cantidad de paradas. */
    public int tamanio() {
        // TODO(A3)
        throw new UnsupportedOperationException("A3: tamanio");
    }

    /** true si no hay paradas. */
    public boolean estaVacia() {
        // TODO(A3)
        throw new UnsupportedOperationException("A3: estaVacia");
    }

    /** Última parada, o null si la lista está vacía. */
    public Ambiente ultimo() {
        // TODO(A3)
        throw new UnsupportedOperationException("A3: ultimo");
    }

    /** Paradas en orden, de la primera a la última (arreglo vacío si no hay). */
    public Ambiente[] aArreglo() {
        // TODO(A3)
        throw new UnsupportedOperationException("A3: aArreglo");
    }
}
