
/**
 * Результат работы алгоритма Беллмана-Форда.
 */
public class BellmanFordResult {
    private final long[] dist;
    private final boolean hasNegativeCycle;

    public BellmanFordResult(long[] dist, boolean hasNegativeCycle) {
        this.dist = dist;
        this.hasNegativeCycle = hasNegativeCycle;
    }

    /** Массив кратчайших расстояний от источника. */
    public long[] getDist() {
        return dist;
    }

    /** Признак наличия цикла отрицательного веса, достижимого из источника. */
    public boolean hasNegativeCycle() {
        return hasNegativeCycle;
    }
}