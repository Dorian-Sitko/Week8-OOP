import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    Calculator calc;

    @BeforeEach
    public void setUp() {
        calc = new Calculator();
    }

    @Test
    public void testAdd_Success() {
        assertEquals(20, calc.add(16, 4));

    }

    @Test
    public void testAdd_Fail() {
        Exception ex = assertThrows(ArithmeticException.class, () -> calc.add(Integer.MAX_VALUE, 1));
        assertEquals("Number cannot be greater than or equal to Integer.MAX_VALUE", ex.getMessage());
    }

    @Test
    public void testSub_Success() {
        assertEquals(19, calc.sub(23, 4));
    }

    @Test
    public void testSub_Fail() {
        Exception ex = assertThrows(ArithmeticException.class, () -> calc.sub(Integer.MIN_VALUE, 1));
        assertEquals("Number cannot be less than or equal to Integer.MIN_VALUE", ex.getMessage());
    }

    @Test
    public void testMultiply_Success() {
        assertEquals(25, calc.mult(5, 5));
    }
    @Test
    public void testMultiply_Fail() {
        Exception ex = assertThrows(ArithmeticException.class, () -> calc.mult(Integer.MAX_VALUE, 1));
        assertEquals("Number cannot be greater than or equal to Integer.MAX_VALUE", ex.getMessage());
    }
    @Test
    public void testDivide_Success() {
        assertEquals(5,calc.div(10,2));
    }
    @Test
    public void testDivide_Fail() {
        Exception ex = assertThrows(ArithmeticException.class, () -> calc.div(1, 0));
        assertEquals("Number cannot be divided by 0", ex.getMessage());
    }
}
