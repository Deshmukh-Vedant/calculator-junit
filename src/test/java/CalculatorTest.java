import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    // ---------- add ----------
    @Test
    void testAdd() {
        assertEquals(8, calc.add(5, 3));
    }

    @Test
    void testAddNegativeNumbers() {
        assertEquals(-7, calc.add(-3, -4));
    }

    @Test
    void testAddWithZero() {
        assertEquals(5, calc.add(5, 0));
    }

    @Test
    void testAddDecimals() {
        assertEquals(3.5, calc.add(1.2, 2.3), 0.0001);
    }

    // ---------- subtract ----------
    @Test
    void testSubtract() {
        assertEquals(2, calc.subtract(5, 3));
    }

    @Test
    void testSubtractGivesNegative() {
        assertEquals(-2, calc.subtract(3, 5));
    }

    @Test
    void testSubtractWithZero() {
        assertEquals(5, calc.subtract(5, 0));
    }

    // ---------- multiply ----------
    @Test
    void testMultiply() {
        assertEquals(15, calc.multiply(5, 3));
    }

    @Test
    void testMultiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    void testMultiplyNegative() {
        assertEquals(-15, calc.multiply(-5, 3));
    }

    // ---------- divide ----------
    @Test
    void testDivide() {
        assertEquals(2, calc.divide(6, 3));
    }

    @Test
    void testDivideDecimalResult() {
        assertEquals(2.5, calc.divide(5, 2), 0.0001);
    }

    @Test
    void testDivideZeroByNumber() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    void testDivideByZeroThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(5, 0));
    }

    @Test
    void testDivideByZeroMessage() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> calc.divide(1, 0));
        assertEquals("Cannot divide by zero", e.getMessage());
    }
}
