package grafos;

import java.util.*;

public class Grafo {

    /** Arista de la lista de adyacencia: destino y peso (metros). */
    private static class Arista {
        final int destino;
        final int metros;
        Arista(int destino, int metros) {
            this.destino = destino;
            this.metros = metros;
        }
    }

    /** Resultado de una búsqueda. */
    public static class Resultado {
        public final List<Integer> camino;   // ids de los ambientes, origen -> destino
        public final int tramos;
        public final int metros;
        public final int nodosExplorados;
        public final boolean encontrado;

        Resultado(List<Integer> camino, int metros, int nodosExplorados) {
            this.camino = camino;
            this.encontrado = !camino.isEmpty();
            this.tramos = encontrado ? camino.size() - 1 : 0;
            this.metros = metros;
            this.nodosExplorados = nodosExplorados;
        }
    }

    private final int n;                       // número de vértices
    private final List<List<Arista>> adyacencia;
    private final double[] x, y;               // coordenadas en metros (para h(n))

    /**
     * Construye el grafo desde la matriz de distancias (0 = sin pasillo)
     * y las coordenadas de cada ambiente.
     */
    public Grafo(int[][] distancias, double[] x, double[] y) {
        this.n = distancias.length;
        this.x = x;
        this.y = y;
        this.adyacencia = new ArrayList<>();
        for (int i = 0; i < n; i++) adyacencia.add(new ArrayList<>());
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                if (distancias[i][j] > 0)
                    adyacencia.get(i).add(new Arista(j, distancias[i][j]));
    }

    // ---------------------------------------------------------------
    // BFS: menor número de tramos. Complejidad O(V + E)
    // ---------------------------------------------------------------
    public Resultado bfs(int origen, int destino) {
        if (!idValido(origen) || !idValido(destino))
            return new Resultado(new ArrayList<>(), 0, 0);

        boolean[] visitado = new boolean[n];
        int[] padre = new int[n];
        Arrays.fill(padre, -1);
        Queue<Integer> cola = new ArrayDeque<>();   // FIFO
        int explorados = 0;

        visitado[origen] = true;
        cola.add(origen);

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            explorados++;
            if (actual == destino) break;
            for (Arista a : adyacencia.get(actual)) {
                if (!visitado[a.destino]) {
                    visitado[a.destino] = true;
                    padre[a.destino] = actual;
                    cola.add(a.destino);
                }
            }
        }
        if (!visitado[destino]) return new Resultado(new ArrayList<>(), 0, explorados);
        List<Integer> camino = reconstruir(padre, origen, destino);
        return new Resultado(camino, sumarMetros(camino), explorados);
    }

    // ---------------------------------------------------------------
    // A*: menor distancia en metros. f(n) = g(n) + h(n)
    // ---------------------------------------------------------------
    public Resultado aEstrella(int origen, int destino) {
        if (!idValido(origen) || !idValido(destino))
            return new Resultado(new ArrayList<>(), 0, 0);

        final int INF = Integer.MAX_VALUE;
        int[] g = new int[n];
        Arrays.fill(g, INF);
        int[] padre = new int[n];
        Arrays.fill(padre, -1);
        boolean[] cerrado = new boolean[n];
        int explorados = 0;

        // cola de prioridad: {nodo, f} ordenada por f
        PriorityQueue<double[]> abierta =
                new PriorityQueue<>(Comparator.comparingDouble(e -> e[1]));

        g[origen] = 0;
        abierta.add(new double[]{origen, heuristica(origen, destino)});

        while (!abierta.isEmpty()) {
            int actual = (int) abierta.poll()[0];
            if (cerrado[actual]) continue;      // entrada vieja de la cola
            cerrado[actual] = true;
            explorados++;
            if (actual == destino) break;       // el destino salió con la menor f

            for (Arista a : adyacencia.get(actual)) {
                if (cerrado[a.destino]) continue;
                int nuevoG = g[actual] + a.metros;
                if (nuevoG < g[a.destino]) {    // camino mejor encontrado
                    g[a.destino] = nuevoG;
                    padre[a.destino] = actual;
                    double f = nuevoG + heuristica(a.destino, destino);
                    abierta.add(new double[]{a.destino, f});
                }
            }
        }
        if (g[destino] == INF) return new Resultado(new ArrayList<>(), 0, explorados);
        List<Integer> camino = reconstruir(padre, origen, destino);
        return new Resultado(camino, g[destino], explorados);
    }

    /** h(n): distancia euclidiana en línea recta (admisible). */
    private double heuristica(int a, int b) {
        double dx = x[a] - x[b];
        double dy = y[a] - y[b];
        return Math.sqrt(dx * dx + dy * dy);
    }

    private List<Integer> reconstruir(int[] padre, int origen, int destino) {
        LinkedList<Integer> camino = new LinkedList<>();
        for (int v = destino; v != -1; v = padre[v]) camino.addFirst(v);
        return camino;   // empieza en origen porque padre[origen] == -1
    }

    private int sumarMetros(List<Integer> camino) {
        int total = 0;
        for (int i = 0; i < camino.size() - 1; i++) {
            for (Arista a : adyacencia.get(camino.get(i)))
                if (a.destino == camino.get(i + 1)) { total += a.metros; break; }
        }
        return total;
    }

    private boolean idValido(int id) {
        return id >= 0 && id < n;
    }
}
