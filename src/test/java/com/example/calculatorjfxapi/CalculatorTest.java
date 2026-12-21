package com.example.calculatorjfxapi;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    private final Calculator calc = new Calculator();
    private static final double DELTA = 1e-9;   // allowed rounding error for doubles

    @Test void basicOps()        { assertEquals(5, calc.evaluate("2+3"), DELTA); }
    @Test void precedence()      { assertEquals(14, calc.evaluate("2+3*4"), DELTA); }
    @Test void leftToRight()     { assertEquals(3, calc.evaluate("5-3+1"), DELTA); }
    @Test void powerRightAssoc() { assertEquals(512, calc.evaluate("2^3^2"), DELTA); }
    @Test void parentheses()     { assertEquals(20, calc.evaluate("(2+3)*4"), DELTA); }
    @Test void negatives()       { assertEquals(15, calc.evaluate("-5*-3"), DELTA); }
    @Test void squareRoot()      { assertEquals(8, calc.evaluate("5+√9"), DELTA); }
    @Test void percent()         { assertEquals(1.5, calc.evaluate("50%+1"), DELTA); }
    @Test void pi()              { assertEquals(Math.PI * 2, calc.evaluate("2*π"), DELTA); }

    @Test void divideByZero() {
        assertThrows(ArithmeticException.class, () -> calc.evaluate("5/0"));
    }
    @Test void danglingOperator() {
        assertThrows(IllegalArgumentException.class, () -> calc.evaluate("5+"));
    }
    @Test void mismatchedParens() {
        assertThrows(IllegalArgumentException.class, () -> calc.evaluate("(2+3"));
        assertThrows(IllegalArgumentException.class, () -> calc.evaluate("2+3)"));
    }
}