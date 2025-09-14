package org.openjfx.step9_Test.topic2_Mockito.task3_AccountService.forTest;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class AccountServiceTest {
    @Test
    void successfulWithdraw(){
        AccountRepository accountRepository = Mockito.mock(AccountRepository.class);
        AccountService accountService = new AccountService(accountRepository);
        Account account = new Account("13242", 2530.0);
        Mockito.when(accountRepository.findAccountById("13242")).thenReturn(new Account("13242", 2530.0));
        boolean result = accountService.withdraw("13242", 250.0);
        Assertions.assertTrue(result);
        Mockito.verify(accountRepository, Mockito.times(1))
                .findAccountById("13242");
        Mockito.verify(accountRepository, Mockito.times(1))
                .updateAccount(Mockito.any(Account.class));
    }
    @Test
    void failedWithdraw(){
        AccountRepository accountRepository = Mockito.mock(AccountRepository.class);
        AccountService accountService = new AccountService(accountRepository);
        Account account = new Account("13242", 2530.0);
        Mockito.when(accountRepository.findAccountById("13242")).thenReturn(new Account("13242", 2530.0));
        boolean result = accountService.withdraw("13242", 2550.0);
        Assertions.assertFalse(result);
        Mockito.verify(accountRepository, Mockito.times(1))
                .findAccountById("13242");
        Mockito.verify(accountRepository, Mockito.never())
                .updateAccount(Mockito.any(Account.class));
    }
    @Test
    void userNotFound(){
        AccountRepository accountRepository = Mockito.mock(AccountRepository.class);
        AccountService accountService = new AccountService(accountRepository);
        Account account = new Account("13242", 2530.0);
        Mockito.when(accountRepository.findAccountById("13242")).thenReturn(null);
        boolean result = accountService.withdraw("13242", 2550.0);
        Assertions.assertFalse(result);
        Mockito.verify(accountRepository, Mockito.times(1))
                .findAccountById("13242");
    }
}
