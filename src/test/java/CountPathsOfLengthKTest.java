import org.junit.jupiter.api.Test;
import ru.leti.wise.task.graph.util.FileLoader;

import java.io.FileNotFoundException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class CountPathsOfLengthKTest {

    private final CountPathsOfLengthK counter = new CountPathsOfLengthK();

    /**
     * Граф из примера.
     * START = 1, END = 3, k = 3.
     */
    @Test
    public void example() throws FileNotFoundException {
        var graph = FileLoader.loadGraphFromJson("src/test/resources/example.json");
        assertThat(counter.run(graph)).isEqualTo(1);
    }
}
