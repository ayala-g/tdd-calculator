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

    // now wer'e gonna test that whitespace is ignored
    @Test
    public void testWhitespaceIsIgnored() {
        Calculator calc = new Calculator();
        int result = calc.calculate(" 1  - 2  + 3 ");
        assertEquals(2, result);
    }

    // now wer'e gonna test mixed operations with precedence (* and / before + and -)
    @Test
    public void testMixedOperationsWithPrecedence() {
        Calculator calc = new Calculator();
        int result = calc.calculate("10-2*3+4/2");
        assertEquals(6, result);
    }

}
