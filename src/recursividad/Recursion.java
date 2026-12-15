package recursividad;

/**
 * ACTIVIDAD 5 - Operación recursiva vinculada al problema.
 * RESPONSABLE: [NOMBRE DEL INTEGRANTE DE A5].
 *
 * *** ESQUELETO VACÍO: implementa el método de forma RECURSIVA (sin bucles). ***
 * NO CAMBIES LA FIRMA pública: Main la usa. Mientras lance UnsupportedOperationException,
 * Main avisa "aún no está implementado" y sigue funcionando.
 *
 * Qué pide el PDF para esta actividad:
 *   - marcar con comentarios el CASO BASE y la LLAMADA RECURSIVA;
 *   - explicar cómo funciona y mostrar el árbol de llamadas de un ejemplo pequeño.
 */
public final class Recursion {

    private Recursion() { }

    /**
     * Suma de las distancias entre paradas consecutivas, desde la posición i hasta el final.
     *
     * @param ids        ids de los ambientes de la ruta, en orden
     * @param distancias matriz de distancias en metros (distancias[a][b] > 0 si hay pasillo)
     * @param i          posición desde la que se suma (la primera llamada usa 0)
     * @return metros totales; 0 si hay una sola parada o ninguna
     */
    public static int distanciaTotal(int[] ids, int[][] distancias, int i) {
        // TODO(A5): CASO BASE: no quedan tramos desde la posición i.
        //           LLAMADA RECURSIVA: tramo i -> i+1 más distanciaTotal(ids, distancias, i + 1).
        throw new UnsupportedOperationException("A5: distanciaTotal");
    }
}
