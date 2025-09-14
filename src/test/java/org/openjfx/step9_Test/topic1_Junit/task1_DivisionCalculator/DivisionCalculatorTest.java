package org.openjfx.step9_Test.topic1_Junit.task1_DivisionCalculator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.openjfx.step9_Test.topic1_Junit.task1_DivisionCalculator.DivisionCalculator.divide;

public class DivisionCalculatorTest {
    @Test
    void dividing(){
        double div = divide(10, 5);
        Assertions.assertEquals(2, div);
    }
    @Test
    void dividingDouble(){
        double div = divide(10, 3);
        Assertions.assertEquals((double) 10 / 3, div);
    }
    @Test
    void dividingNeg(){
        double div = divide(-10, 2);
        Assertions.assertEquals(-5, div);
    }
    @Test
    void divideByZero(){
        double div = divide(10, 0);
        Assertions.assertThrows(ArithmeticException.class,() -> divide(10, 0));
    }
}
