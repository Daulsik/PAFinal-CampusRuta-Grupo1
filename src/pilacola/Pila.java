package pilacola;

public class Pila<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> abajo;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> tope;
    private int tamano;

    public Pila() {
        this.tope = null;
        this.tamano = 0;
    }

    public void push(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.abajo = tope;
        tope = nuevo;
        tamano++;
    }

  
    public T pop() {
        if (estaVacia()) return null;
        T dato = tope.dato;
        tope = tope.abajo;
        tamano--;
        return dato;
    }

  
    public T peek() {
        return estaVacia() ? null : tope.dato;
    }

    public boolean estaVacia() { return tope == null; }

    public int tamano() { return tamano; }
}
