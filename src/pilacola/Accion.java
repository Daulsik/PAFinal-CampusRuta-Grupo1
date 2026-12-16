package pilacola;

/** Cambio hecho al itinerario; se guarda en la pila para poder deshacerlo. */
public class Accion {

    public enum Tipo { AGREGAR, ELIMINAR }

    private final Tipo tipo;
    private final String ambiente;

    public Accion(Tipo tipo, String ambiente) {
        this.tipo = tipo;
        this.ambiente = ambiente;
    }

    public Tipo getTipo() { return tipo; }

    public String getAmbiente() { return ambiente; }

    @Override
    public String toString() {
        return tipo + " " + ambiente;
    }
}
