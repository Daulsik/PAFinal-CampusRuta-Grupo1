package pilacola;

import datos.Ambiente;

/** Solicitud de atención. La prioridad (1 alta, 2 media, 3 baja) solo se usa en el reporte. */
public class Solicitud {

    private final int numero;          // orden de llegada (sirve de desempate estable)
    private final String descripcion;
    private final int prioridad;
    private final Ambiente ambiente;

    public Solicitud(int numero, String descripcion, int prioridad, Ambiente ambiente) {
        if (prioridad < 1 || prioridad > 3)
            throw new IllegalArgumentException("La prioridad debe ser 1, 2 o 3.");
        this.numero = numero;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.ambiente = ambiente;
    }

    public int getNumero() { return numero; }

    public String getDescripcion() { return descripcion; }

    public int getPrioridad() { return prioridad; }

    public Ambiente getAmbiente() { return ambiente; }

    @Override
    public String toString() {
        String[] nombres = {"", "alta", "media", "baja"};
        return "#" + numero + " [" + ambiente.getNombre() + "] " + descripcion
                + " (prioridad " + nombres[prioridad] + ")";
    }
}
