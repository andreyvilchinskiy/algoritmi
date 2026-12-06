package part2;

import model.Edge;
import util.Data;

import java.util.*;

/** Алгоритм Краскала для минимального остовного дерева. */
public class Kruskal {

    public static void run() {
        List<Edge> edges = new ArrayList<>(Data.undirectedEdges());
        edges.sort(Comparator.comparingInt(e -> e.weight));

        int n = Data.N;
        int[] p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;

        List<String> picked = new ArrayList<>();
        int total = 0;

        for (Edge e : edges) {
            int a = find(p, e.from);
            int b = find(p, e.to);
            if (a != b) {
                p[a] = b;
                picked.add(Data.NAMES[e.from] + "—" + Data.NAMES[e.to]
                        + " (" + e.weight + ")");
                total += e.weight;
                if (picked.size() == n - 1) break;
            }
        }

        System.out.println("=== Краскал ===");
        for (String s : picked) System.out.println("  " + s);
        System.out.println("Ребер: " + picked.size() + ", общая стоимость: " + total);
        System.out.println();
    }

    private static int find(int[] p, int x) {
        while (p[x] != x) {
            p[x] = p[p[x]];
            x = p[x];
        }
        return x;
    }
}