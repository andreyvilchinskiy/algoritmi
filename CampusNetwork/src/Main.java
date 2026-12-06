import part1.BellmanFord;
import part1.Dijkstra;
import part1.FloydWarshall;
import part2.Kruskal;
import part2.Prim;

public class Main {
    public static void main(String[] args) {
        // ===== Часть 1 =====
        Dijkstra.run();
        BellmanFord.run();
        FloydWarshall.run();

        // ===== Часть 2 =====
        Prim.run();
        Kruskal.run();

        /*
         * ОТВЕТ: да, путь A→B в дереве Прима остаётся кратчайшим.
         *
         * Дерево Прима: A→C(3), C→B(2), C→D(4), D→E(2), E→F(3); сумма = 14.
         * Путь A→B в дереве:  A→C→B = 3 + 2 = 5.
         * Путь A→B в полном графе: A→C→B = 5 (прямое A→B = 6 - дороже).
         *
         * 5 == 5 < 6 → путь в дереве кратчайший.
         * (В общем случае MST не гарантирует кратчайших путей между
         *  всеми парами; здесь для A→B совпало.)
         */
    }
}