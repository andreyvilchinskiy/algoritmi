
import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестирование задачи 1 ===");

        // Проверка базовых случаев
        int n1 = 1;
        int n2 = 2;
        System.out.printf("n = %d, Результат: %s%n", n1, SequenceCounter.countSequences(n1));
        System.out.printf("n = %d, Результат: %s%n", n2, SequenceCounter.countSequences(n2));

        // Проверка рекуррентности
        int n3 = 3;
        System.out.printf("n = %d, Результат: %s (Ожидалось 5)%n", n3, SequenceCounter.countSequences(n3));

        int n4 = 4;
        System.out.printf("n = %d, Результат: %s (Ожидалось 8)%n", n4, SequenceCounter.countSequences(n4));

        System.out.println("\n--- Проверка на большом n (где полный перебор невозможен) ---");

        // n = 64
        int bigN = 64;
        BigInteger result64 = SequenceCounter.countSequences(bigN);
        System.out.printf("n = %d, Результат: %s%n", bigN, result64);

        // n = 100
        int hugeN = 100;
        BigInteger result100 = SequenceCounter.countSequences(hugeN);
        System.out.printf("n = %d, Результат: %s%n", hugeN, result100);

        // Интерактивный режим для пользователя
        System.out.println("\n--- Интерактивный режим ---");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите n для расчета: ");
        if (scanner.hasNextInt()) {
            int userN = scanner.nextInt();
            System.out.printf("Для n = %d ответ: %s%n", userN, SequenceCounter.countSequences(userN));
        }
        scanner.close();
    }
}