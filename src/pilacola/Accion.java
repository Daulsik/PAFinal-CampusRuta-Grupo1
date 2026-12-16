package pilacola;

import datos.Ambiente;


public class Accion {

    public enum Tipo { AGREGAR_PARADA, ELIMINAR_PARADA }

    private final Tipo tipo;
    private final Ambiente ambiente;

    public Accion(Tipo tipo, Ambiente ambiente) {
        this.tipo = tipo;
        this.ambiente = ambiente;
    }

    public Tipo getTipo() { return tipo; }

    public Ambiente getAmbiente() { return ambiente; }

    @Override
    public String toString() {
        String verbo = (tipo == Tipo.AGREGAR_PARADA) ? "agregar parada" : "eliminar parada";
        return verbo + " " + ambiente.getNombre();
    }
}
