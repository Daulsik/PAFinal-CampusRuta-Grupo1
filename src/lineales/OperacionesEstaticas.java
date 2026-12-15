package lineales;

import datos.Ambiente;

/**
 * ACTIVIDAD 2 - Estructuras lineales estáticas (vector y matriz).
 * RESPONSABLE: [NOMBRE DEL INTEGRANTE DE A2].
 *
 * *** ESQUELETO VACÍO: implementa cada método con tu propio código (sin java.util). ***
 * NO CAMBIES LAS FIRMAS públicas: Main las usa. Mientras un método lance
 * UnsupportedOperationException, Main avisa "aún no está implementado" y sigue funcionando.
 *
 * Qué pide el PDF para esta actividad:
 *   - mínimo 3 operaciones sobre el VECTOR y 3 sobre la MATRIZ (almacenar, recorrer, buscar,
 *     ordenar, contar, consolidar o analizar);
 *   - un ordenamiento propio (burbuja) con CONTADOR de comparaciones, y mostrar el mejor y el
 *     peor caso con datos ordenados y desordenados;
 *   - comentar la complejidad de cada operación.
 */
public final class OperacionesEstaticas {

    private OperacionesEstaticas() { }

    /**
     * Consolidación sobre la MATRIZ: promedio de afluencia de cada franja (cada columna).
     * @param afluencia matriz [ambiente][franja] con porcentajes de 0 a 100
     * @return vector con un promedio por franja (largo = número de columnas)
     */
    public static double[] promedioPorFranja(int[][] afluencia) {
        // TODO(A2): recorrer la matriz por columnas y acumular.
        throw new UnsupportedOperationException("A2: promedioPorFranja");
    }

    /**
     * Ordena los ambientes de MENOR a MAYOR afluencia en una franja.
     * Debe usar ordenamiento propio (burbuja) y contar las comparaciones.
     * @param afluencia matriz [ambiente][franja]
     * @param franja    columna por la que se ordena
     * @return ids de los ambientes (0 a n-1) en ese orden; la matriz original NO se modifica
     */
    public static int[] ordenarPorAfluencia(int[][] afluencia, int franja) {
        // TODO(A2): burbuja propia; reiniciar y aumentar el contador de comparaciones.
        throw new UnsupportedOperationException("A2: ordenarPorAfluencia");
    }

    /** Número de comparaciones que hizo la última llamada a ordenarPorAfluencia. */
    public static long ultimasComparaciones() {
        // TODO(A2): devolver el contador.
        throw new UnsupportedOperationException("A2: ultimasComparaciones");
    }

    /**
     * Búsqueda lineal en el VECTOR de ambientes, sin distinguir mayúsculas de minúsculas.
     * @return el índice del ambiente o -1 si no existe
     */
    public static int buscarAmbiente(Ambiente[] ambientes, String nombre) {
        // TODO(A2): recorrer el vector comparando nombres.
        throw new UnsupportedOperationException("A2: buscarAmbiente");
    }
}
