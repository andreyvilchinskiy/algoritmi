
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Результат работы алгоритма Флойда — Уоршелла:
 * матрица расстояний и матрица "следующих" вершин для восстановления путей.
 */
public class FloydWarshallResult {

    private static final double INF = Double.POSITIVE_INFINITY;

    private final double[][] dist;
    private final int[][] next;
    private final boolean hasNegativeCycle;

    public FloydWarshallResult(double[][] dist, int[][] next, boolean hasNegativeCycle) {
        this.dist = dist;
        this.next = next;
        this.hasNegativeCycle = hasNegativeCycle;
    }

    public double[][] getDist() {
        return dist;
    }

    public int[][] getNext() {
        return next;
    }

    public boolean hasNegativeCycle() {
        return hasNegativeCycle;
    }

    /** Кратчайшее расстояние между вершинами from и to. */
    public double distance(int from, int to) {
        return dist[from][to];
    }

    /**
     * Восстанавливает кратчайший путь from -> to.
     * Возвращает пустой список, если пути не существует.
     */
    public List<Integer> path(int from, int to) {
        if (next[from][to] == -1) {
            return Collections.emptyList();
        }
        List<Integer> path = new ArrayList<>();
        path.add(from);
        int current = from;
        while (current != to) {
            current = next[current][to];
            path.add(current);
        }
        return path;
    }

    /** Печать матрицы расстояний (INF выводится как "INF"). */
    public void printDistances() {
        int n = dist.length;
        for (int i = 0; i < n; i++) {
            StringBuilder sb = new StringBuilder("[");
            for (int j = 0; j < n; j++) {
                if (j > 0) sb.append(", ");
                sb.append(dist[i][j] == INF ? "INF" : format(dist[i][j]));
            }
            sb.append("]");
            System.out.println(sb);
        }
    }

    private static String format(double v) {
        if (v == Math.rint(v)) {
            return String.valueOf((long) v);
        }
        return String.valueOf(v);
    }
}