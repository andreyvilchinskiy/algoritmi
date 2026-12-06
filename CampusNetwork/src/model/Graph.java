package model;

import java.util.List;

/** Контейнер исходных данных: имена вершин, матрица/список рёбер. */
public class Graph {
    public final String[] names;
    public final int n;

    public Graph(String[] names) {
        this.names = names;
        this.n = names.length;
    }
}