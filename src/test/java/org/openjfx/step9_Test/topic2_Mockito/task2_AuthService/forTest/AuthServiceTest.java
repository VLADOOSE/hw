package org.openjfx.step9_Test.topic2_Mockito.task2_AuthService.forTest;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

public class AuthServiceTest {
    @Test
    void successfulAuth(){
        UserRepository userRepository = Mockito.mock(UserRepository.class);
        User user = new User("Vasya", "1234");
        AuthService authService = new AuthService(userRepository);
        Mockito.when(userRepository.findUserByUsername("Vasya")).thenReturn(new User("Vasya", "1234"));
        boolean result = authService.authenticateUser("Vasya", "1234");
        Assertions.assertTrue(result);
        Mockito.verify(userRepository, Mockito.times(1))
                .findUserByUsername("Vasya");

    }
    @Test
    void incorrectPassword(){
        UserRepository userRepository = Mockito.mock(UserRepository.class);
        User user = new User("Vasya", "1234");
        AuthService authService = new AuthService(userRepository);
        Mockito.when(userRepository.findUserByUsername("Vasya")).thenReturn(new User("Vasya", "1234"));
        boolean result = authService.authenticateUser("Vasya", "1233");
        Assertions.assertFalse(result);
        Mockito.verify(userRepository, Mockito.times(1))
                .findUserByUsername("Vasya");
    }
    @Test
    void userNotFound(){
        UserRepository userRepository = Mockito.mock(UserRepository.class);
        AuthService authService = new AuthService(userRepository);

        Mockito.when(userRepository.findUserByUsername("Vasya"))
                .thenReturn(null);
        boolean result = authService.authenticateUser("Vasya", "1234");
        Assertions.assertFalse(result);
        Mockito.verify(userRepository, Mockito.times(1))
                .findUserByUsername("Vasya");

    }
}
