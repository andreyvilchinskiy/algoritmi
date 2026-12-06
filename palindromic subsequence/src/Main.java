import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Создаем экземпляр решателя
        PalindromicSubsequenceSolver solver = new PalindromicSubsequenceSolver();

        // Способ 1: Ввод из консоли
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите строку из заглавных латинских букв:");

        if (scanner.hasNext()) {
            String input = scanner.next();

            // Проверка на соответствие условию (заглавные буквы)
            if (input.matches("[A-Z]+")) {
                int result = solver.findLongestPalindromeLength(input);
                System.out.println("Длина наибольшего палиндрома: " + result);
            } else {
                System.out.println("Ошибка: строка должна состоять только из заглавных латинских букв.");
            }
        }

        scanner.close();
    }
}