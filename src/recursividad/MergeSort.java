package recursividad;

import pilacola.Solicitud;

/**
 * ACTIVIDAD 5 - Algoritmo recursivo de ordenamiento (Merge Sort).
 * RESPONSABLE: [NOMBRE DEL INTEGRANTE DE A5].
 *
 * *** ESQUELETO VACÍO: implementa Merge Sort propio (dividir, ordenar cada mitad de forma
 * recursiva y combinar), sin Arrays.sort ni Collections.sort. ***
 * NO CAMBIES LA FIRMA pública: Main la usa. Mientras lance UnsupportedOperationException,
 * Main avisa "aún no está implementado" y sigue funcionando.
 *
 * Qué pide el PDF para esta actividad:
 *   - marcar con comentarios el CASO BASE y la LLAMADA RECURSIVA;
 *   - complejidad O(n log n) y el árbol de llamadas de un ejemplo pequeño (por ejemplo, 8 elementos).
 */
public final class MergeSort {

    private MergeSort() { }

    /**
     * Devuelve una COPIA ordenada por prioridad (1 = alta primero).
     * Debe ser ESTABLE: a igual prioridad se conserva el orden de llegada.
     * No debe modificar el arreglo original.
     */
    public static Solicitud[] ordenarPorPrioridad(Solicitud[] solicitudes) {
        // TODO(A5): copiar el arreglo y ordenar la copia con Merge Sort recursivo.
        throw new UnsupportedOperationException("A5: ordenarPorPrioridad");
    }
}
