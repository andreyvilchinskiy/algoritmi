
/**
 * Реализация алгоритма Флойда — Уоршелла.
 * Сложность: O(n^3) по времени, O(n^2) по памяти.
 */
public final class FloydWarshall {

    private FloydWarshall() { }

    public static FloydWarshallResult solve(Graph graph) {
        int n = graph.size();
        double[][] dist = graph.copyAdjacency();

        // next[i][j] — следующая вершина после i на пути i -> j
        int[][] next = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && dist[i][j] != Double.POSITIVE_INFINITY) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                if (dist[i][k] == Double.POSITIVE_INFINITY) {
                    continue;
                }
                for (int j = 0; j < n; j++) {
                    if (dist[k][j] == Double.POSITIVE_INFINITY) {
                        continue;
                    }
                    double candidate = dist[i][k] + dist[k][j];
                    if (candidate < dist[i][j]) {
                        dist[i][j] = candidate;
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        // Проверка на отрицательные циклы
        boolean negativeCycle = false;
        int badVertex = -1;
        for (int i = 0; i < n; i++) {
            if (dist[i][i] < 0) {
                negativeCycle = true;
                badVertex = i;
                break;
            }
        }

        FloydWarshallResult result =
                new FloydWarshallResult(dist, next, negativeCycle);

        if (negativeCycle) {
            throw new NegativeCycleException(badVertex);
        }
        return result;
    }
}