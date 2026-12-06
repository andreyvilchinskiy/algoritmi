/*
* Вариант 4
* дана строка s. Необходимо посчитать количество палиндромных подстрок в этой строке.
*/
public class Main {
    public static void main(String[] args) {
        // Создаем экземпляр нашего решения
        Solution solver = new PalindromeCounter();

        // Тестовые данные
        String test1 = "abc"; // Ожидается 3 ("a", "b", "c")
        String test2 = "aaa"; // Ожидается 6 ("a", "a", "a", "aa", "aa", "aaa")
        String test3 = "abba"; // Ожидается 6 ("a", "b", "b", "a", "bb", "abba")

        System.out.println("Строка: \"" + test1 + "\" -> Кол-во палиндромов: " + solver.countSubstrings(test1));
        System.out.println("Строка: \"" + test2 + "\" -> Кол-во палиндромов: " + solver.countSubstrings(test2));
        System.out.println("Строка: \"" + test3 + "\" -> Кол-во палиндромов: " + solver.countSubstrings(test3));
    }
}