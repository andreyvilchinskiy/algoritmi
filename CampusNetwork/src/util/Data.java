package util;

import model.Edge;

import java.util.ArrayList;
import java.util.List;

/** Все исходные данные задачи в одном месте. */
public final class Data {

    public static final int INF = Integer.MAX_VALUE / 2;

    public static final String[] NAMES = {"A", "B", "C", "D", "E", "F"};
    public static final int N = 6;

    // индексы для читаемости
    public static final int A = 0, B = 1, C = 2, D = 3, E = 4, F = 5;

    private Data() {}

    /** Часть 1: направленные каналы с задержками. */
    public static List<Edge> directedEdges() {
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(A, B, 4));
        edges.add(new Edge(A, C, 2));
        edges.add(new Edge(C, B, 1));
        edges.add(new Edge(B, D, 5));
        edges.add(new Edge(C, D, 8));
        edges.add(new Edge(D, E, 2));
        edges.add(new Edge(B, E, 10));
        edges.add(new Edge(E, F, 3));
        return edges;
    }

    /** Часть 1: те же каналы, но D→E = -2. */
    public static List<Edge> directedEdgesWithBonus() {
        List<Edge> edges = directedEdges();
        edges.removeIf(e -> e.from == D && e.to == E);
        edges.add(new Edge(D, E, -2));
        return edges;
    }

    /** Часть 1: дополнительный канал E→B с весом -4. */
    public static List<Edge> directedEdgesWithNegativeCycle() {
        List<Edge> edges = directedEdgesWithBonus();
        edges.add(new Edge(E, B, -4));
        return edges;
    }

    /** Часть 2: неориентированные участки кабеля. */
    public static List<Edge> undirectedEdges() {
        List<Edge> edges = new ArrayList<>();
        edges.add(new Edge(A, B, 6));
        edges.add(new Edge(A, C, 3));
        edges.add(new Edge(B, C, 2));
        edges.add(new Edge(B, D, 5));
        edges.add(new Edge(C, D, 4));
        edges.add(new Edge(C, E, 7));
        edges.add(new Edge(D, E, 2));
        edges.add(new Edge(D, F, 6));
        edges.add(new Edge(E, F, 3));
        return edges;
    }

    /** Матрица смежности из списка рёбер (для направленного графа). */
    public static int[][] toMatrix(List<Edge> edges, boolean directed) {
        int[][] m = new int[N][N];
        for (int[] row : m) java.util.Arrays.fill(row, INF);
        for (int i = 0; i < N; i++) m[i][i] = 0;
        for (Edge e : edges) {
            m[e.from][e.to] = e.weight;
            if (!directed) m[e.to][e.from] = e.weight;
        }
        return m;
    }
}