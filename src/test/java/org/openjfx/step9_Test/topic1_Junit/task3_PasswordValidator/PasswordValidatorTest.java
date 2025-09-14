package org.openjfx.step9_Test.topic1_Junit.task3_PasswordValidator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import static org.openjfx.step9_Test.topic1_Junit.task3_PasswordValidator.PasswordValidator.isValid;

public class PasswordValidatorTest {
    @Test
    void passwordBelow8(){
        Assertions.assertEquals(false, isValid("Passw0r"));
    }

    @Test
    void passwordWithoutDigits(){
        Assertions.assertEquals(false, isValid("Passwords"));
    }

    @Test
    void passwordIncorrect(){
        Assertions.assertEquals(false, isValid("   % *   1  "));
    }

    @Test
    void passwordEmpty(){
        Assertions.assertEquals(false, isValid(null));
    }
}
