package pilacola;

import datos.Ambiente;

/**
 * Acción sobre el itinerario que se guarda en la Pila para poder deshacerla.
 *  - AGREGAR_PARADA  -> deshacer = quitar esa parada del itinerario.
 *  - ELIMINAR_PARADA -> deshacer = volver a agregar la parada (al final del itinerario).
 */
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
        return (tipo == Tipo.AGREGAR_PARADA ? "agregar parada " : "eliminar parada ") + ambiente.getNombre();
    }
}
