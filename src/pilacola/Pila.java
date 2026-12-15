package pilacola;

/**
 * ACTIVIDAD 4 - Pila (LIFO): historial de acciones para DESHACER.
 * RESPONSABLE: [NOMBRE DEL INTEGRANTE DE A4].
 *
 * *** ESQUELETO VACÍO: implementa la pila con vector o con nodos enlazados, sin java.util. ***
 * NO CAMBIES LAS FIRMAS públicas: Main las usa. Mientras un método lance
 * UnsupportedOperationException, Main avisa "aún no está implementado" y sigue funcionando.
 *
 * Qué pide el PDF para esta actividad:
 *   - push y pop en O(1), y control de pila vacía;
 *   - explicar por qué aquí va una PILA y no una cola (el último cambio es el primero que se deshace).
 */
public class Pila<T> {

    /** Apila en la cima. */
    public void push(T elemento) {
        // TODO(A4)
        throw new UnsupportedOperationException("A4: Pila.push");
    }

    /** Desapila y devuelve la cima. Debe lanzar IllegalStateException si la pila está vacía. */
    public T pop() {
        // TODO(A4)
        throw new UnsupportedOperationException("A4: Pila.pop");
    }

    /** Devuelve la cima sin quitarla. Debe lanzar IllegalStateException si está vacía. */
    public T peek() {
        // TODO(A4)
        throw new UnsupportedOperationException("A4: Pila.peek");
    }

    /** true si no hay elementos. */
    public boolean estaVacia() {
        // TODO(A4)
        throw new UnsupportedOperationException("A4: Pila.estaVacia");
    }

    /** Cantidad de elementos. */
    public int tamanio() {
        // TODO(A4)
        throw new UnsupportedOperationException("A4: Pila.tamanio");
    }
}
