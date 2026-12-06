/**
 * Вариант 1: король за один ход может передвинуться
 * на одну клетку вниз или вправо.
 */
public class Variant1RightDown {

    public long count(int n, int m) {
        if (n <= 0 || m <= 0) return 0;

        long[][] dp = new long[n][m];

        // Первая строка: попасть можно только двигаясь вправо
        for (int j = 0; j < m; j++) {
            dp[0][j] = 1;
        }
        // Первый столбец: попасть можно только двигаясь вниз
        for (int i = 0; i < n; i++) {
            dp[i][0] = 1;
        }

        // Заполнение таблицы по рекуррентной формуле
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }

        return dp[n - 1][m - 1];
    }
}