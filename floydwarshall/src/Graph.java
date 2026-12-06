
/**
 * Взвешенный ориентированный граф, заданный матрицей смежности.
 * Отсутствие ребра обозначается Double.POSITIVE_INFINITY.
 */
public class Graph {

    private final int n;
    private final double[][] adjacency;

    public Graph(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("Число вершин должно быть положительным");
        }
        this.n = n;
        this.adjacency = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                adjacency[i][j] = (i == j) ? 0.0 : Double.POSITIVE_INFINITY;
            }
        }
    }

    public int size() {
        return n;
    }

    /** Добавить ребро from -> to с весом weight. */
    public void addEdge(int from, int to, double weight) {
        checkVertex(from);
        checkVertex(to);
        adjacency[from][to] = weight;
    }

    /** Получить вес ребра (INF, если ребра нет). */
    public double weight(int from, int to) {
        return adjacency[from][to];
    }

    /** Копия матрицы смежности. */
    public double[][] copyAdjacency() {
        double[][] copy = new double[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(adjacency[i], 0, copy[i], 0, n);
        }
        return copy;
    }

    private void checkVertex(int v) {
        if (v < 0 || v >= n) {
            throw new IndexOutOfBoundsException("Недопустимая вершина: " + v);
        }
    }
}