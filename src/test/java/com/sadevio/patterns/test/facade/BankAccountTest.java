package com.sadevio.patterns.test.facade;


import com.sadevio.patterns.facade.BankAccountFacade;
import org.junit.jupiter.api.Test;

public class BankAccountTest {


    @Test
    void executeMyTest() {

        BankAccountFacade accessingBank = new BankAccountFacade(12345678, 1234);

        accessingBank.withdrawCash(50.00);

        accessingBank.withdrawCash(900.00);

        accessingBank.depositCash(200.00);

    }

}
