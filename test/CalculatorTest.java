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

    // now wer'e gonna try those tests with multiple numbers in each operation

    // test for a spesific calculation of Addition
    @Test
    public void testSpecificAddition2() {
        Calculator calc = new Calculator();
        int result = calc.calculate("1+1+2");
        assertEquals(4, result);
    }

    // test for a spesific calculation of Subtraction
    @Test
    public void testSpecificSubtraction2() {
        Calculator calc = new Calculator();
        int result = calc.calculate("1-1-2");
        assertEquals(-2, result);
    }

    // test for a spesific calculation of Multiplication
    @Test
    public void testSpecificMultiplication2() {
        Calculator calc = new Calculator();
        int result = calc.calculate("1*1*2");
        assertEquals(2, result);
    }

    // test for a spesific calculation of Division
    @Test
    public void testSpecificDivision2() {
        Calculator calc = new Calculator();
        int result = calc.calculate("2/1/2");
        assertEquals(1, result);
    }

    //now wer'e gonna test devision with 0:
    @Test(expected = ArithmeticException.class)
    public void testDivisionByZeroThrowsException(){
        Calculator calc = new Calculator();
        calc.calculate("1/0");
    }

    //now wer'e gonna  test operator precedence: * before +:
    @Test
    public void testPrecedenceMultiplicationBeforeAddition(){
        Calculator calc = new Calculator();
        int result = calc.calculate("1+2*3");
        assertEquals(7,result);
    }
}
