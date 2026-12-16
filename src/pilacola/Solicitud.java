package pilacola;

/** Solicitud de atención. La prioridad (1 alta, 2 media, 3 baja) solo se usa en el reporte. */
public class Solicitud {

    private static int contador = 0;

    private final int numeroLlegada;   
    private final String descripcion;
    private final String ambienteDestino;
    private final int prioridad;

    public Solicitud(String descripcion, String ambienteDestino, int prioridad) {
        if (prioridad < 1 || prioridad > 3)
            throw new IllegalArgumentException("La prioridad debe ser 1, 2 o 3.");
        this.numeroLlegada = ++contador;
        this.descripcion = descripcion;
        this.ambienteDestino = ambienteDestino;
        this.prioridad = prioridad;
    }

    public int getNumeroLlegada() { return numeroLlegada; }

    public String getDescripcion() { return descripcion; }

    public String getAmbienteDestino() { return ambienteDestino; }

    public int getPrioridad() { return prioridad; }

    @Override
    public String toString() {
        String[] nombres = {"", "alta", "media", "baja"};
        return "#" + numeroLlegada + " [" + ambienteDestino + "] " + descripcion
                + " (prioridad " + nombres[prioridad] + ")";
    }
}
