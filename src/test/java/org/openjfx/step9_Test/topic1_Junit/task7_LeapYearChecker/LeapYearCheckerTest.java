package org.openjfx.step9_Test.topic1_Junit.task7_LeapYearChecker;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.openjfx.step9_Test.topic1_Junit.task7_LeapYearChecker.LeapYearChecker.isLeapYear;

public class LeapYearCheckerTest {
    @Test
    void yearBy4(){
        Assertions.assertTrue(isLeapYear(2004));
    }
    @Test
    void yearBy100or400(){
        Assertions.assertFalse(isLeapYear(2200));
    }
    @Test
    void yearBy400(){
        Assertions.assertTrue(isLeapYear(2400));
    }
    @Test
    void yearCommon(){
        Assertions.assertFalse(isLeapYear(2015));
    }
}
