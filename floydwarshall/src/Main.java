
public class Main {

    public static void main(String[] args) {
        // Вершины: 0, 1, 2, 3
        Graph graph = new Graph(4);
        graph.addEdge(0, 1, 3);
        graph.addEdge(0, 3, 7);
        graph.addEdge(1, 0, 8);
        graph.addEdge(1, 2, 2);
        graph.addEdge(2, 0, 5);
        graph.addEdge(2, 3, 1);
        graph.addEdge(3, 0, 2);

        try {
            FloydWarshallResult result = FloydWarshall.solve(graph);

            System.out.println("Матрица кратчайших расстояний:");
            result.printDistances();

            System.out.println();
            System.out.println("Путь 0 -> 2: " + result.path(0, 2)
                    + " (расстояние " + result.distance(0, 2) + ")");
            System.out.println("Путь 3 -> 1: " + result.path(3, 1)
                    + " (расстояние " + result.distance(3, 1) + ")");

        } catch (NegativeCycleException e) {
            System.err.println(e.getMessage());
        }

        // Пример графа с отрицательным циклом
        Graph negGraph = new Graph(3);
        negGraph.addEdge(0, 1, 1);
        negGraph.addEdge(1, 2, -2);
        negGraph.addEdge(2, 0, -1);

        try {
            FloydWarshall.solve(negGraph);
            System.out.println("Отрицательный цикл не обнаружен");
        } catch (NegativeCycleException e) {
            System.out.println("Пойман: " + e.getMessage());
        }
    }
}