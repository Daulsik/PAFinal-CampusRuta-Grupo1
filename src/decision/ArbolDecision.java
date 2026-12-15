package decision;

import datos.Ambiente;

/**
 * ACTIVIDAD 7 - Árbol de decisión (IA básica simbólica): recomienda el ambiente destino.
 * RESPONSABLE: [NOMBRE DEL INTEGRANTE DE A7].
 *
 * *** ESQUELETO VACÍO: implementa un árbol con nodos dinámicos (nodo de decisión con
 * condición y ramas, y nodos hoja con el ambiente recomendado), no una cadena de if. ***
 * NO CAMBIES LAS FIRMAS públicas: Main las usa. Mientras un método lance
 * UnsupportedOperationException, Main avisa "aún no está implementado" y sigue funcionando.
 *
 * Qué pide el PDF para esta actividad:
 *   - un árbol de decisión sencillo, por ejemplo: necesidad -> franja horaria ->
 *     afluencia alta o baja -> hoja (ambiente);
 *   - explicar la decisión que produce, su relación con la IA básica (reglas explícitas,
 *     interpretable) y sus límites frente a machine learning;
 *   - opcional: entropía y ganancia de información para justificar el orden de las preguntas.
 *
 * Casos de prueba: "Estudiar" en la franja 4 (14:00-17:00) debe dar Sala de estudio
 * (70 % contra 85 % de la Biblioteca); en la franja 5 (17:00-21:00) debe dar Biblioteca
 * (75 % contra 80 %).
 */
public class ArbolDecision {

    /** Necesidades que el usuario puede elegir en el menú (el índice es el parámetro "necesidad"). */
    public static final String[] NECESIDADES = {
        "Estudiar", "Comer", "Hacer un trámite", "Usar un laboratorio"
    };

    /**
     * Recibe el vector de ambientes y la matriz de afluencia [ambiente][franja] para armar el árbol.
     * Este constructor NO debe lanzar excepciones: Main lo ejecuta al iniciar.
     */
    public ArbolDecision(Ambiente[] ambientes, int[][] afluencia) {
        // TODO(A7): construir los nodos del árbol.
    }

    /**
     * @param necesidad índice en NECESIDADES
     * @param franja    índice de franja horaria (columna de la matriz de afluencia)
     * @return ambiente recomendado (la hoja a la que llega el árbol)
     */
    public Ambiente recomendar(int necesidad, int franja) {
        // TODO(A7): recorrer el árbol y guardar el camino de decisiones para explicacion().
        throw new UnsupportedOperationException("A7: recomendar");
    }

    /** Texto con el camino de decisiones de la última recomendación (explicabilidad). */
    public String explicacion() {
        // TODO(A7)
        throw new UnsupportedOperationException("A7: explicacion");
    }
}
