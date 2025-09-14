package org.openjfx.step9_Test.topic1_Junit.task5_PalindromeChecker;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.openjfx.step9_Test.topic1_Junit.task5_PalindromeChecker.PalindromeChecker.isPalindrome;

public class PalindromeCheckerTest {
    @Test
    void commonP(){
        Assertions.assertEquals(true, isPalindrome("madam"));
    }
    @Test
    void regSens(){
        Assertions.assertEquals(true, isPalindrome("Madam"));
    }
    @Test
    void withSpace(){
        Assertions.assertEquals(true, isPalindrome("ma da m"));
    }
    @Test
    void nullString(){
        Assertions.assertThrows(IllegalArgumentException.class,() -> isPalindrome(""));
    }
}
