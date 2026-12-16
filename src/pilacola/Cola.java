package pilacola;

import java.util.ArrayList;
import java.util.List;

/** Cola (FIFO) con nodos enlazados, con punteros al frente y al fin. */
public class Cola<T> {

    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tamano;

    public Cola() {
        this.frente = null;
        this.fin = null;
        this.tamano = 0;
    }

    /** Agrega al final: O(1). */
    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (fin == null) {          // cola vacía
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
        tamano++;
    }

    /** Saca y devuelve el frente; null si la cola está vacía. */
    public T desencolar() {
        if (estaVacia()) return null;
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;   // quedó vacía: evita puntero colgante
        tamano--;
        return dato;
    }

    /** Devuelve el frente sin sacarlo; null si la cola está vacía. */
    public T frente() {
        return estaVacia() ? null : frente.dato;
    }

    public boolean estaVacia() { return frente == null; }

    public int tamano() { return tamano; }

    /** Copia del contenido en orden de llegada, sin modificar la cola (para el reporte). */
    public List<T> comoLista() {
        List<T> lista = new ArrayList<>();
        for (Nodo<T> n = frente; n != null; n = n.siguiente) lista.add(n.dato);
        return lista;
    }
}
