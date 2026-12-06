import java.util.HashMap;
import java.util.Map;

public class Solver {
    private final int rows;
    private final int cols;
    private final Map<Long, Long> memo;

    public Solver(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.memo = new HashMap<>();
    }

    public long countWays(int row, long mask) {
        // Если мы дошли до конца доски (все строки обработаны)
        if (row == rows) {
            // Если маска пуста, значит мы идеально замостили всё
            return mask == 0 ? 1 : 0;
        }

        // Формируем ключ для мемоизации
        long key = ((long) row << 20) | mask;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        // Ищем первую свободную клетку в текущей строке
        // Если вся строка занята, переходим на следующую
        int col = 0;
        while (col < cols && ((mask >> col) & 1) == 1) {
            col++;
        }

        if (col == cols) {
            long nextMask = mask >> cols;
            long result = countWays(row + 1, nextMask);
            memo.put(key, result);
            return result;
        }

        long totalWays = 0;

        // Пытаемся поставить фигуры так, чтобы они покрывали клетку

        // Вариант 1: Горизонтальная фигура 1x2
        if (col + 1 < cols && ((mask >> (col + 1)) & 1) == 0) {
            long newMask = mask | (1L << col) | (1L << (col + 1));
            totalWays += countWays(row, newMask);
        }

        // Вариант 2: Горизонтальная фигура 1x3
        if (col + 2 < cols && ((mask >> (col + 1)) & 1) == 0 && ((mask >> (col + 2)) & 1) == 0) {
            long newMask = mask | (1L << col) | (1L << (col + 1)) | (1L << (col + 2));
            totalWays += countWays(row, newMask);
        }

        // Вариант 3: Вертикальная фигура 2x1
        if (row + 1 < rows) {
            if (((mask >> (col + cols)) & 1) == 0) {
                long newMask = mask | (1L << col) | (1L << (col + cols));
                totalWays += countWays(row, newMask);
            }
        }

        // Вариант 4: Вертикальная фигура 3x1 (Фиолетовая вертикальная на картинке)
        if (row + 2 < rows) {
            if (((mask >> (col + cols)) & 1) == 0 && ((mask >> (col + 2 * cols)) & 1) == 0) {
                long newMask = mask | (1L << col) | (1L << (col + cols)) | (1L << (col + 2 * cols));
                totalWays += countWays(row, newMask);
            }
        }

        memo.put(key, totalWays);
        return totalWays;
    }
}