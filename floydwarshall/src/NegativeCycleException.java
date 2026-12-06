
/**
 * Исключение, выбрасываемое при обнаружении отрицательного цикла
 * в графе (после работы алгоритма Флойда — Уоршелла).
 */
public class NegativeCycleException extends RuntimeException {

    private final int vertex;

    public NegativeCycleException(int vertex) {
        super("Обнаружен отрицательный цикл, проходящий через вершину " + vertex);
        this.vertex = vertex;
    }

    public int getVertex() {
        return vertex;
    }
}