package part2;

import model.Edge;
import util.Data;

import java.util.*;

/** Алгоритм Прима (старт в A) для минимального остовного дерева. */
public class Prim {

    public static void run() {
        int[][] w = Data.toMatrix(Data.undirectedEdges(), false);
        int n = Data.N;

        boolean[] used = new boolean[n];
        int[] minEdge = new int[n];
        int[] parent = new int[n];
        Arrays.fill(minEdge, Data.INF);
        Arrays.fill(parent, -1);
        minEdge[Data.A] = 0;

        List<String> picked = new ArrayList<>();
        int total = 0;

        for (int i = 0; i < n; i++) {
            int v = -1;
            for (int j = 0; j < n; j++)
                if (!used[j] && (v == -1 || minEdge[j] < minEdge[v])) v = j;
            used[v] = true;
            if (parent[v] != -1) {
                picked.add(Data.NAMES[parent[v]] + "—" + Data.NAMES[v]
                        + " (" + w[v][parent[v]] + ")");
                total += w[v][parent[v]];
            }
            for (int u = 0; u < n; u++)
                if (!used[u] && w[v][u] < minEdge[u]) {
                    minEdge[u] = w[v][u];
                    parent[u] = v;
                }
        }

        System.out.println("=== Прим (старт A) ===");
        for (String s : picked) System.out.println("  " + s);
        System.out.println("Ребер: " + picked.size() + ", общая стоимость: " + total);
        System.out.println();
    }
}