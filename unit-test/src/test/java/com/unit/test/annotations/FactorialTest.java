package com.unit.test.annotations;

import com.unit.test.Factorial;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactorialTest {

    @Test
    public void factorialTest(){
        Factorial factorial = new Factorial();
        int actualresult = factorial.factorial(2);
        assertEquals(2, actualresult);
    }

}