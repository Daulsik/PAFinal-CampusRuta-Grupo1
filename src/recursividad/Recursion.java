package recursividad;

/**
 * ACTIVIDAD 5 - Operación recursiva vinculada al problema.
 * RESPONSABLE: [Mucho Mamani Richard].
 *
**
 * Recursividad aplicada al proyecto CampusRuta.
 *
 * Calcula la distancia total de una ruta sumando
 * las distancias entre ambientes consecutivos.
 */

public final class Recursion {

    private Recursion() { }

    /**
     * Suma las distancias entre paradas consecutivas,
     * desde la posición i hasta el final.
     *
     * @param ids        ids de los ambientes de la ruta
     * @param distancias matriz de distancias en metros
     * @param i          posición desde la que se suma
     * @return metros totales del recorrido
     */
    public static int distanciaTotal(
            int[] ids, int[][] distancias, int i) {

        // CASO BASE:
        // Si se llegó al último ambiente, no quedan
        // más tramos por recorrer.
        if (ids == null || distancias == null
                || i >= ids.length - 1) {
            return 0;
        }

        // Obtener la distancia entre el ambiente actual
        // y el siguiente ambiente de la ruta.
        int distanciaActual =
                distancias[ids[i]][ids[i + 1]];

        // LLAMADA RECURSIVA:
        // Sumar la distancia actual con las distancias
        // de los siguientes ambientes.
        return distanciaActual
                + distanciaTotal(ids, distancias, i + 1);
    }
}
