public class PalindromeCounter implements Solution {

    @Override
    public int countSubstrings(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int count = 0;
        int n = s.length();

        // Проходим по каждому символу, который может быть центром палиндрома
        for (int i = 0; i < n; i++) {
            // Случай 1: Палиндром нечетной длины (центр - один символ)
            // Пример: "aba", центр 'b'
            count += expandAroundCenter(s, i, i);

            // Случай 2: Палиндром четной длины (центр - между двумя символами)
            // Пример: "abba", центр между 'b' и 'b'
            count += expandAroundCenter(s, i, i + 1);
        }

        return count;
    }

    /**
     * Вспомогательный метод, который расширяется от центра и считает палиндромы.
     */
    private int expandAroundCenter(String s, int left, int right) {
        int count = 0;
        // Пока индексы в пределах строки и символы совпадают
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;  // расширяемся влево
            right++; // расширяемся вправо
        }
        return count;
    }
}