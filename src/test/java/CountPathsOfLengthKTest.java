
import org.junit.jupiter.api.Test;
import ru.leti.wise.task.graph.util.FileLoader;

import java.io.FileNotFoundException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class CountPathsOfLengthKTest {

    private final CountPathsOfLengthK counter = new CountPathsOfLengthK();

    /**
     * Загрузка графа и проверка результата.
     */
    private void checkGraph(String fileName, int expected)
            throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson(
                "src/test/resources/" + fileName);
        assertThat(counter.run(graph)).isEqualTo(expected);
    }

    /**
     * Исходный граф из примера.
     */
    @Test
    public void example() throws FileNotFoundException {
        checkGraph("example.json", 1);
    }

    /**
     * Проверка маршрута нулевой длины.
     */
    @Test
    public void zeroLength() throws FileNotFoundException {
        checkGraph("01_zero_length.json", 0);
    }

    /**
     * Граф без рёбер.
     */
    @Test
    public void noEdges() throws FileNotFoundException {
        checkGraph("02_no_edges.json", 0);
    }

    /**
     * Ориентированный граф с петлёй.
     * Проверка большого значения k.
     */
    @Test
    public void directedLoop() throws FileNotFoundException {
        checkGraph("03_directed_loop.json", 1);
    }

    /**
     * Проверка невозможности движения
     * против направления рёбер.
     */
    @Test
    public void reverseDirection() throws FileNotFoundException {
        checkGraph("04_reverse_direction.json", 0);
    }

    /**
     * Ориентированный ромб.
     * Два различных маршрута длины 2.
     */
    @Test
    public void diamond() throws FileNotFoundException {
        checkGraph("05_diamond.json", 2);
    }

    /**
     * Неориентированная цепочка.
     * Повторное прохождение рёбер.
     */
    @Test
    public void undirectedPath() throws FileNotFoundException {
        checkGraph("06_undirected_path.json", 3);
    }

    /**
     * Ориентированный цикл.
     * Проверка большого значения k.
     */
    @Test
    public void directedCycle() throws FileNotFoundException {
        checkGraph("07_directed_cycle.json", 1);
    }

    /**
     * Граф-звезда K(1,5).
     */
    @Test
    public void star() throws FileNotFoundException {
        checkGraph("08_star.json", 25);
    }

    /**
     * Несвязный граф.
     * Начало и конец в разных компонентах.
     */
    @Test
    public void disconnected() throws FileNotFoundException {
        checkGraph("09_disconnected.json", 0);
    }

    /**
     * Неориентированная петля.
     * Проверка отсутствия двойного учёта петли.
     */
    @Test
    public void undirectedLoop() throws FileNotFoundException {
        checkGraph("10_undirected_loop.json", 3);
    }

    /**
     * Полный граф K4.
     * Проверка плотной матрицы смежности.
     */
    @Test
    public void completeGraph() throws FileNotFoundException {
        checkGraph("11_complete_graph.json", 1640);
    }

    /**
     * Полный двудольный граф K(2,3).
     */
    @Test
    public void bipartiteGraph() throws FileNotFoundException {
        checkGraph("12_bipartite_graph.json", 36);
    }

    /**
     * Граф Петерсена.
     * 10 вершин и 15 рёбер.
     */
    @Test
    public void petersen() throws FileNotFoundException {
        checkGraph("13_petersen.json", 253);
    }

    /**
     * Граф куба Q3.
     * Маршруты между противоположными вершинами.
     */
    @Test
    public void cube() throws FileNotFoundException {
        checkGraph("14_cube.json", 60);
    }
}
