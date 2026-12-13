
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class StudentMarksTest {

    StudentMarks student = new StudentMarks();

    @Test
    public void testTotal() {
        assertEquals(240,
            student.calculateTotal(80, 70, 90));
    }

    @Test
    public void testAverage() {
        assertEquals(80.0,
            student.calculateAverage(240));
    }

    @Test
    public void testPass() {
        assertEquals("PASS",
            student.checkResult(80));
    }

    @Test
    public void testFail() {
        assertEquals("FAIL",
            student.checkResult(30));
    }
}
