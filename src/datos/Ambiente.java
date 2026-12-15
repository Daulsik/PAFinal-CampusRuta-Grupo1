package datos;

/**
 * Un lugar del campus. Es a la vez:
 *  - un elemento del vector de ambientes (A2),
 *  - un vértice del grafo (A6),
 *  - una hoja posible del árbol de decisión (A7),
 *  - una parada del itinerario (A3).
 */
public class Ambiente {

    private final int id;
    private final String nombre;
    private final int x;                       // coordenada en metros (para la heurística de A*)
    private final int y;
    private final boolean atiendePorTurnos;    // true: se atiende con cola de solicitudes (A4)

    public Ambiente(int id, String nombre, int x, int y, boolean atiendePorTurnos) {
        this.id = id;
        this.nombre = nombre;
        this.x = x;
        this.y = y;
        this.atiendePorTurnos = atiendePorTurnos;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getX() { return x; }
    public int getY() { return y; }
    public boolean atiendePorTurnos() { return atiendePorTurnos; }

    @Override
    public String toString() {
        return nombre;
    }
}
