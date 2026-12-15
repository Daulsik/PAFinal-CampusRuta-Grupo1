package pilacola;

import datos.Ambiente;

/** Solicitud de atención en un ambiente con turnos (secretaría, laboratorio, biblioteca). */
public class Solicitud {

    private final int id;
    private final String descripcion;
    private final int prioridad;      // 1 = alta, 2 = media, 3 = baja
    private final Ambiente destino;

    public Solicitud(int id, String descripcion, int prioridad, Ambiente destino) {
        this.id = id;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.destino = destino;
    }

    public int getId() { return id; }
    public String getDescripcion() { return descripcion; }
    public int getPrioridad() { return prioridad; }
    public Ambiente getDestino() { return destino; }

    @Override
    public String toString() {
        String texto = prioridad == 1 ? "alta" : prioridad == 2 ? "media" : "baja";
        return "#" + id + " [prioridad " + texto + "] " + descripcion + " -> " + destino.getNombre();
    }
}
