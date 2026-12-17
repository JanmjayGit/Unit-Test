package com.unit.test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class CalculatorTest {

    @Test
    public void addTest(){
        Calculator calculator = new Calculator();
        int result = calculator.add(10, 30);

        assertEquals(40, result);
    }
}
