package com.example.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {
    @Test
    void addsOperands() {
        assertEquals(7, new Calculator().add(5, 2));
    }

    @Test
    void subtractsOperands() {
        assertEquals(3, new Calculator().subtract(5, 2));
    }
}
