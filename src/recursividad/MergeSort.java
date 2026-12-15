package recursividad;

import pilacola.Solicitud;

/**
 * ACTIVIDAD 5 - Algoritmo recursivo de ordenamiento (Merge Sort).
 * RESPONSABLE: [Mucho Mamani Richard].
 *
/**
 * Ordenamiento recursivo Merge Sort para CampusRuta.
*/

public final class MergeSort {

    private MergeSort() { }

    /**
     * Devuelve una COPIA ordenada por prioridad
     * (1 = alta primero).
     * Es estable y no modifica el arreglo original.
     */
    public static Solicitud[] ordenarPorPrioridad(
            Solicitud[] solicitudes) {

        // Verificar si el arreglo es nulo
        if (solicitudes == null) {
            return null;
        }

        // Crear una copia para conservar el arreglo original
        Solicitud[] copia = solicitudes.clone();

        // Ordenar la copia utilizando Merge Sort
        ordenarRecursivo(copia, 0, copia.length - 1);

        return copia;
    }

    /**
     * Divide y ordena recursivamente el arreglo.
     */
    private static void ordenarRecursivo(
            Solicitud[] arreglo, int inicio, int fin) {

        // CASO BASE:
        // Si existe un solo elemento o ninguno,
        // ya se encuentra ordenado.
        if (inicio >= fin) {
            return;
        }

        // Dividir el arreglo en dos mitades
        int medio = inicio + (fin - inicio) / 2;

        // LLAMADAS RECURSIVAS:
        // Ordenar la primera mitad
        ordenarRecursivo(arreglo, inicio, medio);

        // Ordenar la segunda mitad
        ordenarRecursivo(arreglo, medio + 1, fin);

        // Combinar las dos mitades ordenadas
        combinar(arreglo, inicio, medio, fin);
    }

    /**
     * Combina las dos mitades según la prioridad.
     */
    private static void combinar(
            Solicitud[] arreglo, int inicio,
            int medio, int fin) {

        Solicitud[] temporal =
                new Solicitud[fin - inicio + 1];

        int i = inicio;
        int j = medio + 1;
        int k = 0;

        // Comparar las prioridades de ambas mitades
        while (i <= medio && j <= fin) {

            if (arreglo[i].getPrioridad()
                    <= arreglo[j].getPrioridad()) {

                // El <= garantiza estabilidad:
                // ante empate se conserva el orden original.
                temporal[k++] = arreglo[i++];

            } else {

                temporal[k++] = arreglo[j++];
            }
        }

        // Copiar los elementos restantes de la primera mitad
        while (i <= medio) {
            temporal[k++] = arreglo[i++];
        }

        // Copiar los elementos restantes de la segunda mitad
        while (j <= fin) {
            temporal[k++] = arreglo[j++];
        }

        // Copiar los elementos ordenados al arreglo original
        for (int x = 0; x < temporal.length; x++) {
            arreglo[inicio + x] = temporal[x];
        }
    }
}

