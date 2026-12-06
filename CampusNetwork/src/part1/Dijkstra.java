package part1;

import model.Edge;
import util.Data;

import java.util.*;

/** Алгоритм Дейкстры: минимальные задержки от A до всех вершин + маршрут A→F. */
public class Dijkstra {

    public static void run() {
        int[][] w = Data.toMatrix(Data.directedEdges(), true);
        int n = Data.N;

        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] used = new boolean[n];
        Arrays.fill(dist, Data.INF);
        Arrays.fill(prev, -1);
        dist[Data.A] = 0;

        for (int i = 0; i < n; i++) {
            int v = -1;
            for (int j = 0; j < n; j++)
                if (!used[j] && (v == -1 || dist[j] < dist[v])) v = j;
            if (v == -1 || dist[v] == Data.INF) break;
            used[v] = true;
            for (int u = 0; u < n; u++)
                if (w[v][u] < Data.INF && dist[v] + w[v][u] < dist[u]) {
                    dist[u] = dist[v] + w[v][u];
                    prev[u] = v;
                }
        }

        System.out.println("=== Дейкстра (задержки от A) ===");
        for (int i = 0; i < n; i++)
            System.out.println("A -> " + Data.NAMES[i] + " = "
                    + (dist[i] >= Data.INF ? "∞" : dist[i]));

        LinkedList<String> path = new LinkedList<>();
        for (int cur = Data.F; cur != -1; cur = prev[cur]) path.addFirst(Data.NAMES[cur]);
        System.out.println("Маршрут A -> F: " + String.join(" -> ", path)
                + "  (задержка " + dist[Data.F] + " мс)");
        System.out.println();
    }
}