package org.drozdov;

import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.*;

class SimpleCalculatorTest {

    @org.junit.jupiter.api.Test
    void multiplyTest() {
        double a = 4;
        double b = 3.5;

        double result = SimpleCalculator.multiply(a,b);

        Assertions.assertEquals(14,result);
    }

    @org.junit.jupiter.api.Test
    void subtractTest() {
        double a = 15;
        double b = 3.5;

        double result = SimpleCalculator.subtract(a,b);

        Assertions.assertEquals(11.5,result);
    }

    @org.junit.jupiter.api.Test
    void addTest() {
        double a = 5;
        double b = 7.2;

        double result = SimpleCalculator.add(a,b);

        Assertions.assertEquals(12.2,result);
    }

    @org.junit.jupiter.api.Test
    void divideTest() {
        double a = 28;
        double b = 14;

        double result = SimpleCalculator.divide(a,b);

        Assertions.assertEquals(2,result);
    }
}