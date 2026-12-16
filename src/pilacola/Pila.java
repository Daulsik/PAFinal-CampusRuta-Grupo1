package pilacola;


public class Pila<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> abajo;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> tope;
    private int tamanio;

    public void push(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.abajo = tope;
        tope = nuevo;
        tamanio++;
    }

   
    public T pop() {
        if (estaVacia()) return null;
        T dato = tope.dato;
        tope = tope.abajo;
        tamanio--;
        return dato;
    }

    /** Devuelve el tope sin sacarlo; null si la pila está vacía. */
    public T peek() {
        return estaVacia() ? null : tope.dato;
    }

    public boolean estaVacia() { return tope == null; }

    public int tamanio() { return tamanio; }
}
