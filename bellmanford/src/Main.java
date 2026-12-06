
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Вершины: A=0, B=1, C=2, D=3, E=4
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(0, 1,  6));   // A -> B
        edges.add(new Edge(0, 2,  7));   // A -> C
        edges.add(new Edge(1, 2,  8));   // B -> C
        edges.add(new Edge(1, 3,  5));   // B -> D
        edges.add(new Edge(1, 4, -4));   // B -> E
        edges.add(new Edge(2, 3, -3));   // C -> D
        edges.add(new Edge(2, 4,  9));   // C -> E
        edges.add(new Edge(3, 1, -2));   // D -> B
        edges.add(new Edge(4, 0,  2));   // E -> A
        edges.add(new Edge(4, 3,  7));   // E -> D

        BellmanFordResult res = BellmanFord.findShortestPaths(edges, 5, 0);

        System.out.println("Кратчайшие расстояния от вершины A:");
        long[] dist = res.getDist();
        for (int i = 0; i < dist.length; i++) {
            char name = (char) ('A' + i);
            String d = (dist[i] >= BellmanFord.INF) ? "недостижима" : String.valueOf(dist[i]);
            System.out.printf("  A -> %c: %s%n", name, d);
        }
        System.out.println("\nЦикл отрицательного веса: " + res.hasNegativeCycle());

        // Пример с отрицательным циклом 1 -> 2 -> 1 (вес -2)
        List<Edge> negEdges = new ArrayList<>();
        negEdges.add(new Edge(0, 1,  1));
        negEdges.add(new Edge(1, 2, -1));
        negEdges.add(new Edge(2, 1, -1));

        BellmanFordResult negRes = BellmanFord.findShortestPaths(negEdges, 3, 0);
        System.out.println("\nПример с отрицательным циклом: " + negRes.hasNegativeCycle());
    }
}