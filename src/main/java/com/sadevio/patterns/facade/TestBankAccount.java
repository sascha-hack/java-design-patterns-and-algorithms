package com.sadevio.patterns.facade;

/**
 * Console demo for the Facade pattern bank-account example.
 */
public class TestBankAccount {
	
	public static void main(String[] args) {
		
		
		BankAccountFacade accessingBank = new BankAccountFacade(12345678, 1234);
		
		accessingBank.withdrawCash(50.00);
		
		accessingBank.withdrawCash(900.00);
		
		accessingBank.depositCash(200.00);
		
	}

}
