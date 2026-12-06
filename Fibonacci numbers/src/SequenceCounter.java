
import java.math.BigInteger;

/**
 * Класс для подсчета количества последовательностей нулей и единиц длины n,
 * в которых не встречаются две идущие подряд единицы.
 */
public class SequenceCounter {

    /**
     * Метод вычисляет количество последовательностей длины n.
     * Используется рекуррентная формула: K_n = K_{n-1} + K_{n-2}
     * (по сути, числа Фибоначчи).
     *
     * @param n Длина последовательности.
     * @return Количество допустимых последовательностей.
     */
    public static BigInteger countSequences(int n) {
        // Базовые случаи
        if (n <= 0) {
            return BigInteger.ZERO;
        }
        if (n == 1) {
            return BigInteger.valueOf(2);
        }
        if (n == 2) {
            return BigInteger.valueOf(3);
        }

        // Инициализация для динамического программирования
        BigInteger prev2 = BigInteger.valueOf(2);
        BigInteger prev1 = BigInteger.valueOf(3);
        BigInteger current = BigInteger.ZERO;

        for (int i = 3; i <= n; i++) {
            current = prev1.add(prev2);

            prev2 = prev1;
            prev1 = current;
        }

        return current;
    }

    // Альтернативная реализация для маленьких n (n < 93) с использованием long
    // Работает быстрее, если не нужна длинная арифметика.
    public static long countSequencesLong(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 2;
        if (n == 2) return 3;

        long prev2 = 2;
        long prev1 = 3;
        long current = 0;

        for (int i = 3; i <= n; i++) {
            current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }
        return current;
    }
}