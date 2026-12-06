package part1;

import util.Data;

/** Флойд - Уоршалл: матрица кратчайших расстояний между всеми парами. */
public class FloydWarshall {

    public static void run() {
        int n = Data.N;
        int[][] d = Data.toMatrix(Data.directedEdges(), true);

        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (d[i][k] < Data.INF && d[k][j] < Data.INF)
                        d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);

        System.out.println("=== Флойд — Уоршалл (матрица кратчайших расстояний) ===");
        System.out.print("      ");
        for (String s : Data.NAMES) System.out.printf("%4s", s);
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%4s  ", Data.NAMES[i]);
            for (int j = 0; j < n; j++)
                System.out.printf("%4s", d[i][j] >= Data.INF ? "∞" : d[i][j]);
            System.out.println();
        }

        int[] dijkstraA = {0, 3, 2, 8, 10, 13};
        boolean same = true;
        for (int j = 0; j < n; j++)
            if (d[Data.A][j] != dijkstraA[j]) same = false;
        System.out.println("Строка A совпадает с результатом Дейкстры: " + same);
        System.out.println();
    }
}