import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {

    // test for a spesific calculation of Addition
    @Test
    public void testSpecificAddition() {
        Calculator calc = new Calculator();
        int result = calc.calculate("1+1");
        assertEquals(2, result);
    }

    // test for a spesific calculation of Subtraction
    @Test
    public void testSpecificSubtraction() {
        Calculator calc = new Calculator();
        int result = calc.calculate("1-1");
        assertEquals(0, result);
    }

    // test for a spesific calculation of Multiplication
    @Test
    public void testSpecificMultiplication() {
        Calculator calc = new Calculator();
        int result = calc.calculate("1*1");
        assertEquals(1, result);
    }

    // test for a spesific calculation of Division
    @Test
    public void testSpecificDivision() {
        Calculator calc = new Calculator();
        int result = calc.calculate("1/1");
        assertEquals(1, result);
    }
}
