package grafos;

import datos.Ambiente;

/**
 * ACTIVIDAD 6 - Grafo ponderado del campus y búsquedas (BFS y A*).
 * RESPONSABLE: [NOMBRE DEL INTEGRANTE DE A6].
 *
 * *** ESQUELETO VACÍO: implementa el grafo y las dos búsquedas con tus propias estructuras. ***
 * NO CAMBIES LAS FIRMAS públicas: Main las usa. Mientras un método lance
 * UnsupportedOperationException, Main avisa "aún no está implementado" y sigue funcionando.
 *
 * Qué pide el PDF para esta actividad:
 *   - representación explicada y justificada (lista de adyacencia propia frente a matriz);
 *   - BFS: recorrido por niveles con una cola;
 *   - A*: f(n) = g(n) + h(n), con h = distancia euclidiana entre las coordenadas (x, y) de los
 *     ambientes (admisible con los datos de DatosCampus);
 *   - explicar para qué sirve el resultado dentro del sistema.
 *
 * Caso de prueba: Auditorio (id 8) a Laboratorio de sistemas (id 6). A* debe dar 145 m
 * (ids 8, 5, 3, 4, 6); BFS da un camino de 4 tramos que mide más (8, 0, 1, 2, 6 = 160 m).
 */
public class Grafo {

    /**
     * Construye el grafo a partir del vector de ambientes y la matriz de distancias
     * (distancias[a][b] > 0 si hay pasillo directo; 0 si no). Este constructor NO debe lanzar
     * excepciones: Main lo ejecuta al iniciar.
     */
    public Grafo(Ambiente[] ambientes, int[][] distancias) {
        // TODO(A6): construir la lista de adyacencia propia.
    }

    /**
     * Camino con MENOS TRAMOS entre origen y destino.
     * @return ids de los ambientes del camino, incluidos origen y destino; arreglo vacío si no hay camino
     */
    public int[] bfs(int origen, int destino) {
        // TODO(A6)
        throw new UnsupportedOperationException("A6: bfs");
    }

    /**
     * Camino de MENOR DISTANCIA entre origen y destino.
     * @return ids de los ambientes del camino, incluidos origen y destino; arreglo vacío si no hay camino
     */
    public int[] aEstrella(int origen, int destino) {
        // TODO(A6)
        throw new UnsupportedOperationException("A6: aEstrella");
    }

    /** Nodos que expandió la última búsqueda (sirve para comparar BFS con A*). */
    public int ultimosNodosExplorados() {
        // TODO(A6)
        throw new UnsupportedOperationException("A6: ultimosNodosExplorados");
    }
}
