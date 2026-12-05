import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdditionTest {

    @Test
    void addition() {
        int result = Addition.add(2, 2);
        assertEquals(4, result);
    }
}