package part1;

import model.Edge;
import util.Data;

import java.util.*;

/** Беллман - Форд: стоимости путей и проверка отрицательного цикла. */
public class BellmanFord {

    public static void run() {
        System.out.println("=== Беллман - Форд (стоимость, D→E = -2) ===");
        solve(Data.directedEdgesWithBonus());
        System.out.println();

        System.out.println("=== Беллман - Форд (+ канал E→B вес -4) ===");
        solve(Data.directedEdgesWithNegativeCycle());
        System.out.println();
    }

    private static void solve(List<Edge> edges) {
        int n = Data.N;
        int[] dist = new int[n];
        int[] prev = new int[n];
        Arrays.fill(dist, Data.INF);
        Arrays.fill(prev, -1);
        dist[Data.A] = 0;

        for (int i = 0; i < n - 1; i++)
            for (Edge e : edges)
                if (dist[e.from] < Data.INF && dist[e.from] + e.weight < dist[e.to]) {
                    dist[e.to] = dist[e.from] + e.weight;
                    prev[e.to] = e.from;
                }

        boolean negCycle = false;
        for (Edge e : edges)
            if (dist[e.from] < Data.INF && dist[e.from] + e.weight < dist[e.to]) {
                negCycle = true;
                break;
            }

        for (int i = 0; i < n; i++)
            System.out.println("A -> " + Data.NAMES[i] + " = "
                    + (dist[i] >= Data.INF ? "∞" : dist[i]));

        if (!negCycle) {
            LinkedList<String> path = new LinkedList<>();
            for (int cur = Data.F; cur != -1; cur = prev[cur]) path.addFirst(Data.NAMES[cur]);
            System.out.println("Маршрут A -> F: " + String.join(" -> ", path)
                    + "  (стоимость " + dist[Data.F] + ")");
        } else {
            System.out.println("Обнаружен отрицательный цикл, достижимый из A: "
                    + "конечной минимальной стоимости A -> F НЕ существует.");
        }
    }
}