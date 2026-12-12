import ru.leti.wise.task.graph.model.Color;
import ru.leti.wise.task.graph.model.Edge;
import ru.leti.wise.task.graph.model.Graph;
import ru.leti.wise.task.graph.model.Vertex;
import ru.leti.wise.task.plugin.graph.GraphCharacteristic;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Подсчитывает число путей длины k из зелёной вершины
 * в красную вершину, где k задаётся весом зелёной вершины.
 * @author Рязанов Андрей 5382
 */
public class CountPathsOfLengthK implements GraphCharacteristic {

    /**
     * Создаёт единичную матрицу n x n.
     */
    public static int[][] getIdentityMatrix(int n) {
        int[][] I = new int[n][n];
        for (int i = 0; i < n; i++) {
            I[i][i] = 1;
        }
        return I;
    }

    /**
     * Оптимизированное умнцожение двух матриц размера n x n (порядок циклов i -> k -> j).
     */
    public static int[][] multiplyMatrices(int[][] A, int[][] B) {
        int n = A.length;
        int[][] C = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int k = 0; k < n; k++) {
                for (int j = 0; j < n; j++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return C;
    }

    /**
     * Бинарное возведение квадратной матрицы A в степень k за O(N^3 * log k).
     */
    public static int[][] matrixPower(int[][] A, int k) {
        int n = A.length;
        int[][] result = getIdentityMatrix(n);
        int[][] base = A;

        while (k > 0) {
            if ((k & 1) == 1) {
                result = multiplyMatrices(result, base);
            }

            base = multiplyMatrices(base, base);
            k >>= 1;
        }
        return result;
    }

    /**
     * Строит матрицу смежности графа размером n x n.
     */
    private int[][] buildAdjacencyMatrix(Graph graph, Map<Integer, Integer> idToIndex) {
        int n = graph.getVertexList().size();
        int[][] A = new int[n][n];
        boolean isDirected = graph.isDirect();

        for (Edge edge : graph.getEdgeList()) {
            Integer u = idToIndex.get(edge.getSource());
            Integer v = idToIndex.get(edge.getTarget());
            if (u != null && v != null) {
                A[u][v] += 1;
                if (!isDirected && !u.equals(v)) {
                    A[v][u] += 1;
                }
            }
        }
        return A;
    }

    @Override
    public int run(Graph graph) {
        List<Vertex> vertices = graph.getVertexList();
        int n = vertices.size();
        if (n == 0) {
            return -1;
        }

        Map<Integer, Integer> idToIndex = new HashMap<>();
        int startIdx = -1;
        int endIdx = -1;
        int k = -1;

        for (int i = 0; i < n; i++) {
            Vertex vertex = vertices.get(i);
            idToIndex.put(vertex.getId(), i);

            if (vertex.getColor() == Color.GREEN) {
                startIdx = i;
                k = vertex.getWeight();
            } else if (vertex.getColor() == Color.RED) {
                endIdx = i;
            }
        }

        // Если не найдена стартовая или конечная вершина либо длина пути k отрицательная
        if (startIdx == -1 || endIdx == -1 || k < 0) {
            return -1;
        }

        int[][] A = buildAdjacencyMatrix(graph, idToIndex);
        int[][] Ak = matrixPower(A, k);

        return Ak[startIdx][endIdx];
    }
}
