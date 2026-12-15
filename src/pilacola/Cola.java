package pilacola;

import java.util.List;

/**
 * ACTIVIDAD 4 - Cola (FIFO): solicitudes de atención en orden de llegada.
 * RESPONSABLE: [NOMBRE DEL INTEGRANTE DE A4].
 *
 * *** ESQUELETO VACÍO: implementa la cola con vector circular o con nodos enlazados
 * (frente y final), sin java.util. El import de List es solo para la firma de elementos(). ***
 * NO CAMBIES LAS FIRMAS públicas: Main las usa. Mientras un método lance
 * UnsupportedOperationException, Main avisa "aún no está implementado" y sigue funcionando.
 *
 * Qué pide el PDF para esta actividad:
 *   - encolar y desencolar en O(1), y control de cola vacía;
 *   - explicar por qué aquí va una COLA y no una pila (se atiende primero a quien llegó primero).
 */
public class Cola<T> {

    /** Inserta al final de la cola. */
    public void encolar(T elemento) {
        // TODO(A4)
        throw new UnsupportedOperationException("A4: Cola.encolar");
    }

    /** Quita y devuelve el elemento del frente. Debe lanzar IllegalStateException si está vacía. */
    public T desencolar() {
        // TODO(A4)
        throw new UnsupportedOperationException("A4: Cola.desencolar");
    }

    /** Devuelve el elemento del frente sin quitarlo. Debe lanzar IllegalStateException si está vacía. */
    public T frente() {
        // TODO(A4)
        throw new UnsupportedOperationException("A4: Cola.frente");
    }

    /** true si no hay elementos. */
    public boolean estaVacia() {
        // TODO(A4)
        throw new UnsupportedOperationException("A4: Cola.estaVacia");
    }

    /** Cantidad de elementos. */
    public int tamanio() {
        // TODO(A4)
        throw new UnsupportedOperationException("A4: Cola.tamanio");
    }

    /** COPIA de los elementos en orden de atención (el frente primero). No debe modificar la cola. */
    public List<T> elementos() {
        // TODO(A4)
        throw new UnsupportedOperationException("A4: Cola.elementos");
    }
}
