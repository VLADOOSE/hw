package org.openjfx.step9_Test.topic1_Junit.task6_DigitSumCalculator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.openjfx.step9_Test.topic1_Junit.task6_DigitSumCalculator.DigitSumCalculator.sumDigits;

public class DigitSumCalculatorTest {
    @Test
    void singleNum(){
        Assertions.assertEquals(5, sumDigits(5));
    }
    @Test
    void manyNum(){
        Assertions.assertEquals(7, sumDigits(52));
    }
    @Test
    void negNum(){
        Assertions.assertEquals(7, sumDigits(-52));//тут думал как лучше,
        // оставить минус чтоб считало с ним, но решил просто от него избавляться

    }
    @Test
    void zeroNum(){
        Assertions.assertEquals(0, sumDigits(0));
    }
}
