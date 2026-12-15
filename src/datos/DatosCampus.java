package datos;

/**
 * Datos SIMULADOS y fijos del campus (A1). No hay base de datos ni archivos:
 * el PDF acepta una solución "funcional o simulada".
 *
 * Pasillos (id-id: metros). Son 13 y todos son de doble sentido:
 *   0-1: 40   0-7: 40   0-8: 40   1-2: 40   1-3: 45   1-5: 40   2-4: 45
 *   2-6: 40   2-7: 40   3-4: 40   3-5: 45   4-6: 20   5-8: 40
 *
 * Los ids son los índices del vector de ambientes y las coordenadas (x, y) están en metros.
 * La distancia de cada pasillo es >= la distancia en línea recta entre sus extremos,
 * por lo que la distancia euclidiana es una heurística ADMISIBLE para A*.
 */
public final class DatosCampus {

    /** Franjas horarias (columnas de la matriz de afluencia). */
    public static final String[] FRANJAS = {
        "07:00-09:00", "09:00-12:00", "12:00-14:00", "14:00-17:00", "17:00-21:00"
    };

    private DatosCampus() { }

    /** Vector de ambientes: el índice del vector coincide con el id del ambiente. */
    public static Ambiente[] ambientes() {
        return new Ambiente[] {
            new Ambiente(0, "Entrada principal",        0, 40, false),
            new Ambiente(1, "Patio central",           40, 40, false),
            new Ambiente(2, "Pabellón de aulas",       40,  0, false),
            new Ambiente(3, "Biblioteca",              80, 60, true),
            new Ambiente(4, "Sala de estudio",         80, 20, false),
            new Ambiente(5, "Cafetería",               40, 80, false),
            new Ambiente(6, "Laboratorio de sistemas", 80,  0, true),
            new Ambiente(7, "Secretaría",               0,  0, true),
            new Ambiente(8, "Auditorio",                0, 80, false)
        };
    }

    /**
     * Matriz de distancias en metros entre ambientes (simétrica).
     * distancias[a][b] > 0  -> hay pasillo directo de a hacia b.
     * distancias[a][b] == 0 -> NO hay pasillo directo.
     */
    public static int[][] distancias() {
        int n = 9;
        int[][] d = new int[n][n];
        conectar(d, 0, 1, 40);
        conectar(d, 0, 7, 40);
        conectar(d, 0, 8, 40);
        conectar(d, 1, 2, 40);
        conectar(d, 1, 3, 45);
        conectar(d, 1, 5, 40);
        conectar(d, 2, 4, 45);
        conectar(d, 2, 6, 40);
        conectar(d, 2, 7, 40);
        conectar(d, 3, 4, 40);
        conectar(d, 3, 5, 45);
        conectar(d, 4, 6, 20);
        conectar(d, 5, 8, 40);
        return d;
    }

    /**
     * Matriz de afluencia: filas = ambientes, columnas = franjas.
     * Cada valor es el porcentaje de ocupación (0 a 100), simulado.
     */
    public static int[][] afluencia() {
        return new int[][] {
            /* 0 Entrada principal        */ {60, 30, 40, 35, 70},
            /* 1 Patio central            */ {30, 40, 80, 50, 45},
            /* 2 Pabellón de aulas        */ {50, 85, 40, 80, 90},
            /* 3 Biblioteca               */ {20, 50, 60, 85, 75},
            /* 4 Sala de estudio          */ {10, 35, 45, 70, 80},
            /* 5 Cafetería                */ {40, 45, 95, 60, 55},
            /* 6 Laboratorio de sistemas  */ {15, 70, 30, 90, 85},
            /* 7 Secretaría               */ {25, 60, 70, 55, 35},
            /* 8 Auditorio                */ { 5, 20, 15, 30, 40}
        };
    }

    private static void conectar(int[][] d, int a, int b, int metros) {
        d[a][b] = metros;
        d[b][a] = metros;
    }
}
