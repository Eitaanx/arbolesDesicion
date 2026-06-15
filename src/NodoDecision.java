import java.util.function.Predicate;

/**
 * Nodo genérico capaz de representar una pregunta o un resultado final.
 *
 * @param <T> tipo de dato que será evaluado por el árbol
 */
class NodoDecision<T> {
    // Los nodos de decisión usan pregunta, condición y dos ramas.
    private String pregunta;
    private Predicate<T> condicion;
    private NodoDecision<T> ramaSi;
    private NodoDecision<T> ramaNo;

    // Los nodos hoja solo necesitan un resultado no nulo.
    private String resultado;

    /**
     * Crea una hoja. Una hoja termina el recorrido porque ya contiene la
     * respuesta que debe devolverse.
     */
    public NodoDecision(String resultado) {
        this.resultado = resultado;
    }

    /**
     * Crea un nodo de decisión. Predicate permite guardar una regla booleana
     * que puede ejecutarse posteriormente sobre cualquier objeto de tipo T.
     */
    public NodoDecision(String pregunta, Predicate<T> condicion) {
        this.pregunta = pregunta;
        this.condicion = condicion;
    }

    /** Conecta la rama que se recorre cuando la condición es verdadera. */
    public void setRamaSi(NodoDecision<T> ramaSi) {
        this.ramaSi = ramaSi;
    }

    /** Conecta la rama que se recorre cuando la condición es falsa. */
    public void setRamaNo(NodoDecision<T> ramaNo) {
        this.ramaNo = ramaNo;
    }

    /**
     * Recorre el árbol de forma recursiva.
     *
     * Cada llamada avanza exactamente a uno de los hijos. El proceso termina
     * al llegar a una hoja, por lo que el árbol debe estar completo y no debe
     * contener ciclos.
     */
    public String evaluar(T dato) {
        // Caso base de la recursión: una hoja ya tiene la respuesta final.
        if (resultado != null) {
            return resultado;
        }

        // La condición selecciona una sola rama y delega allí la evaluación.
        if (condicion.test(dato)) {
            return ramaSi.evaluar(dato);
        }
        return ramaNo.evaluar(dato);
    }
}

