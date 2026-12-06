import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите n (число строк): ");
        int n = sc.nextInt();
        System.out.print("Введите m (число столбцов): ");
        int m = sc.nextInt();

        Variant1RightDown solver = new Variant1RightDown();
        long routes = solver.count(n, m);

        System.out.println("Количество маршрутов короля из (0,0) в ("
                + (n - 1) + "," + (m - 1) + "): " + routes);

        sc.close();
    }
}