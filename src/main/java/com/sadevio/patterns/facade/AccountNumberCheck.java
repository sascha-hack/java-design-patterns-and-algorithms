package com.sadevio.patterns.facade;

/**
 * Subsystem check that validates account numbers for the Facade pattern example.
 */
public class AccountNumberCheck {
	
	private int accountNumber = 12345678;
	
	/**
	 * @return expected account number for the demo
	 */
	public int getAccountNumber() { return accountNumber;}
	
	/**
	 * Checks whether the provided account number is active.
	 *
	 * @param accountNumberToCHeck account number to validate
	 * @return {@code true} when the account number matches
	 */
	public boolean accountActive(int accountNumberToCHeck) {
		
		if(accountNumber == accountNumberToCHeck) {
			return true;
		}else {
			return false;
		}
	}

}
