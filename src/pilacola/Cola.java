package pilacola;

import java.util.ArrayList;
import java.util.List;


public class Cola<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tamanio;

    /** Agrega al final: O(1). */
    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (fin == null) {
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
        tamanio++;
    }


    public T desencolar() {
        if (estaVacia()) return null;
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;   
        tamanio--;
        return dato;
    }

    public T frente() {
        return estaVacia() ? null : frente.dato;
    }

    public boolean estaVacia() { return frente == null; }

    public int tamanio() { return tamanio; }

   
    public List<T> elementos() {
        List<T> lista = new ArrayList<>();
        for (Nodo<T> n = frente; n != null; n = n.siguiente) lista.add(n.dato);
        return lista;
    }
}
