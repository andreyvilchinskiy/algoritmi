public class PalindromicSubsequenceSolver {

    /**
     * Находит длину наибольшей палиндромной подпоследовательности.
     */
    public int findLongestPalindromeLength(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        int n = s.length();
        int[][] dp = new int[n][n];

        // База: палиндром длины 1 (одиночный символ)
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }

        // Заполняем таблицу по диагонали (от длины 2 до n)
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i < n - len + 1; i++) {
                int j = i + len - 1;

                if (s.charAt(i) == s.charAt(j)) {
                    // Если символы совпадают, они добавляются к палиндрому внутри
                    if (len == 2) {
                        dp[i][j] = 2;
                    } else {
                        dp[i][j] = dp[i + 1][j - 1] + 2;
                    }
                } else {
                    // Если не совпадают, берем максимум из двух вариантов:
                    // 1. Исключить левый символ
                    // 2. Исключить правый символ
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }

        // Ответ находится в правом верхнем углу таблицы
        return dp[0][n - 1];
    }
}