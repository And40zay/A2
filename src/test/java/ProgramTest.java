import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProgramTest {
    @Test
    void classifyDtReturnsList() {
        Program program = new Program();
        assertNotNull(program.classify_dt("heart.csv", "heart.csv"));
    }
}
