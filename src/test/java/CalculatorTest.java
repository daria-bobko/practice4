import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test
    void TestDivideCorrect() {
        Calculator calculator = new Calculator();
        assertEquals(20, calculator.divide(140, 7));
    }

    @Test
    void TestDividedByZero() {
        Calculator calculator = new Calculator();
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
}}
