public class Main {
    public static void main(String[] args) {
        int rows = 5;
        int cols = 6;

        Solver solver = new Solver(rows, cols);

        long result = solver.countWays(0, 0);

        System.out.println("Количество способов замостить прямоугольник " + rows + "x" + cols + ": " + result);

    }
}