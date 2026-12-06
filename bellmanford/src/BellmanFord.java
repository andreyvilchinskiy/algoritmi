
import java.util.Arrays;
import java.util.List;

/**
 * Реализация алгоритма Беллмана-Форда.
 */
public class BellmanFord {

    /** "Бесконечность" с запасом, чтобы избежать переполнения при сложении. */
    public static final long INF = Long.MAX_VALUE / 2;

    private BellmanFord() {
    }

    public static BellmanFordResult findShortestPaths(List<Edge> edges,
                                                      int numVertices,
                                                      int source) {
        if (numVertices <= 0) {
            throw new IllegalArgumentException("numVertices must be positive");
        }
        if (source < 0 || source >= numVertices) {
            throw new IllegalArgumentException("source out of range");
        }

        long[] dist = new long[numVertices];
        Arrays.fill(dist, INF);
        dist[source] = 0;

        // Шаг 1: релаксация всех рёбер (V-1) раз
        for (int i = 0; i < numVertices - 1; i++) {
            boolean updated = false;
            for (Edge e : edges) {
                if (dist[e.getU()] != INF
                        && dist[e.getU()] + e.getWeight() < dist[e.getV()]) {
                    dist[e.getV()] = dist[e.getU()] + e.getWeight();
                    updated = true;
                }
            }
            if (!updated) {
                break;
            }
        }

        // Шаг 2: проверка на цикл отрицательного веса
        boolean hasNegativeCycle = false;
        for (Edge e : edges) {
            if (dist[e.getU()] != INF
                    && dist[e.getU()] + e.getWeight() < dist[e.getV()]) {
                hasNegativeCycle = true;
                break;
            }
        }

        return new BellmanFordResult(dist, hasNegativeCycle);
    }
}