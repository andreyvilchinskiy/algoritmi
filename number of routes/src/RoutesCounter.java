/**
 * Задача о количестве маршрутов в сетке m x n
 * (движение только вправо и вниз).
 *
 * Рекуррентное соотношение:
 *   dp[i][j] = dp[i-1][j] + dp[i][j-1]
 *
 * Базовые случаи:
 *   dp[0][j] = 1 (первая строка — только вправо)
 *   dp[i][0] = 1 (первый столбец — только вниз)
 */
public class RoutesCounter {

    /** Одномерный DP: память O(n), время O(m*n). */
    public long countRoutes(int m, int n) {
        if (m <= 0 || n <= 0) {
            throw new IllegalArgumentException("Размеры сетки должны быть положительными");
        }
        long[] dp = new long[n];
        // Первая строка: до каждой клетки ровно один путь (движение вправо)
        for (int j = 0; j < n; j++) {
            dp[j] = 1;
        }
        for (int i = 1; i < m; i++) {
            // dp[0] всегда 1 — движение только вниз по первому столбцу
            for (int j = 1; j < n; j++) {
                dp[j] = dp[j] + dp[j - 1];
            }
        }
        return dp[n - 1];
    }

    /** Двумерный DP: нагляднее, память O(m*n). */
    public long countRoutes2D(int m, int n) {
        if (m <= 0 || n <= 0) {
            throw new IllegalArgumentException("Размеры сетки должны быть положительными");
        }
        long[][] dp = new long[m][n];
        for (int i = 0; i < m; i++) dp[i][0] = 1;
        for (int j = 0; j < n; j++) dp[0][j] = 1;
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }

    /** Вывод таблицы DP для наглядности (для небольших сеток). */
    public void printTable(int m, int n) {
        long[][] dp = new long[m][n];
        for (int i = 0; i < m; i++) dp[i][0] = 1;
        for (int j = 0; j < n; j++) dp[0][j] = 1;
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        System.out.println("Таблица DP для сетки " + m + " x " + n + ":");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%6d ", dp[i][j]);
            }
            System.out.println();
        }
    }
}