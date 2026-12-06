public class Main {

    public static void main(String[] args) {
        RoutesCounter counter = new RoutesCounter();

        int[][] grids = {
                {3, 3},
                {3, 7},
                {10, 10},
                {18, 18}
        };

        System.out.println("=== Задача о количестве маршрутов ===\n");
        for (int[] g : grids) {
            int m = g[0], n = g[1];
            long r1 = counter.countRoutes(m, n);
            long r2 = counter.countRoutes2D(m, n);
            System.out.printf("Сетка %2d x %2d: %-12d (1D)   %-12d (2D)%n",
                    m, n, r1, r2);
        }

        System.out.println();
        counter.printTable(4, 5);
    }
}