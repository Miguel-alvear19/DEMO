package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testAddPositiveNumbers() {
        int result = Main.add(5, 3);
        assertEquals(8, result, "5 + 3 debe ser 8");
    }

    @Test
    public void testAddNegativeNumbers() {
        int result = Main.add(-5, -3);
        assertEquals(-8, result, "-5 + (-3) debe ser -8");
    }

    @Test
    public void testAddMixedNumbers() {
        int result = Main.add(10, -4);
        assertEquals(6, result, "10 + (-4) debe ser 6");
    }

    @Test
    public void testSubtractPositiveNumbers() {
        int result = Main.subtract(10, 4);
        assertEquals(6, result, "10 - 4 debe ser 6");
    }

    @Test
    public void testSubtractResultNegative() {
        int result = Main.subtract(4, 10);
        assertEquals(-6, result, "4 - 10 debe ser -6");
    }

    @Test
    public void testSubtractSameNumbers() {
        int result = Main.subtract(5, 5);
        assertEquals(0, result, "5 - 5 debe ser 0");
    }

    @Test
    public void testIsEvenWithEvenNumber() {
        assertTrue(Main.isEven(8), "8 debe ser par");
    }

    @Test
    public void testIsEvenWithOddNumber() {
        assertFalse(Main.isEven(7), "7 no debe ser par");
    }

    @Test
    public void testIsEvenWithZero() {
        assertTrue(Main.isEven(0), "0 debe ser par");
    }

    @Test
    public void testIsEvenWithNegativeEvenNumber() {
        assertTrue(Main.isEven(-4), "-4 debe ser par");
    }

    @Test
    public void testIsEvenWithNegativeOddNumber() {
        assertFalse(Main.isEven(-3), "-3 no debe ser par");
    }
}
