package com.unit.test.annotations;

import com.unit.test.Calculator;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator operations test")
class CalculatorTest {

    @Disabled("do not test")
    @DisplayName("addition of two numbers 😂")
    @Test
    public void addTest() {
        Calculator calculator = new Calculator();
        int actualResult = calculator.add(10, 20);

        assertEquals(30, actualResult);
    }

    @DisplayName("Subtraction of two numbers 😒")
    @Test
    public void subtractTest(){
        Calculator calculator = new Calculator();
        int actualResult = calculator.subtract(20, 10);

        assertEquals(10, actualResult);
    }

    @DisplayName("Multiplication of two number 😭")
    @Test
    public void multiplyTest(){
        Calculator calculator = new Calculator();
        int actualResult = calculator.multiply(10, 20);

        assertEquals(200, actualResult);
    }

    @DisplayName("Division of two numbers 🥲")
    @Test
    public void divideTest(){
        Calculator calculator = new Calculator();
        int actualResult = calculator.divide(10, 5);
        assertEquals(2, actualResult);
    }

}