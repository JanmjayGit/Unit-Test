package com.unit.test.annotations;

import com.unit.test.Calculator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BeforeAllDemoTest {

    private static Calculator calculator;

    @BeforeAll
    static void setUpBeforeClass(){
        calculator = new Calculator();
        System.out.println("setUpBeforeAll method calling...this method will be called only once");
    }

//    @BeforeEach
//    void setUp(){
//        calculator = new Calculator();
//        System.out.println("set up method calling");
//    }

    @Test
    public void addTest() {
        int actualResult = calculator.add(10, 20);
        assertEquals(30, actualResult);
        System.out.println("add method calling");
    }

    @Test
    public void subtractTest(){
        int actualResult = calculator.subtract(20, 10);
        assertEquals(10, actualResult);
        System.out.println("substract method calling");
    }

    @Test
    public void multiplyTest(){
        int actualResult = calculator.multiply(10, 20);
        assertEquals(200, actualResult);
        System.out.println("multiply method calling");
    }

    @Test
    public void divideTest(){
        int actualResult = calculator.divide(10, 5);
        assertEquals(2, actualResult);
        System.out.println("divide method calling");
    }

}
