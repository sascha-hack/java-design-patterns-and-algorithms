package com.sadevio.patterns.facade;

/**
 * Tracks and validates the balance used by the Facade pattern bank-account example.
 */
public class FundsCheck {
	
	private double cashInAccount = 1000;
	
	/**
	 * @return current account balance
	 */
	public double getCashInAccount() {return cashInAccount;}
	
	/**
	 * Decreases the account balance.
	 *
	 * @param cashWithdrawn amount to subtract
	 */
	public void decreaseCashInAccount(double cashWithdrawn) {
		cashInAccount -= cashWithdrawn;
	}
	
	/**
	 * Increases the account balance.
	 *
	 * @param cashToDeposit amount to add
	 */
	public void increaseCashInAccount(double cashToDeposit) {
		cashInAccount += cashToDeposit;
	}

	/**
	 * Checks whether the account can cover a withdrawal and subtracts the money when it can.
	 *
	 * @param cashToWithdrawal requested withdrawal amount
	 * @return {@code true} when the account had enough funds
	 */
	public boolean haveEnoughMoney(double cashToWithdrawal) {
		
		if(cashToWithdrawal > getCashInAccount()) {
			System.out.println("not enough money");
			return false;
		}else {
			decreaseCashInAccount(cashToWithdrawal);
			System.out.println("Withdrawl Complete: Current Balance is "+getCashInAccount());
			return true;
		}
		
	}

	/**
	 * Legacy misspelled alias kept for compatibility with older examples.
	 *
	 * @param cashToWithdrawal requested withdrawal amount
	 * @return {@code true} when the account had enough funds
	 * @deprecated use {@link #haveEnoughMoney(double)}
	 */
	@Deprecated
	public boolean haveEnoughtMoney(double cashToWithdrawal) {
		return haveEnoughMoney(cashToWithdrawal);
	}
	
	/**
	 * Deposits money into the account.
	 *
	 * @param cashToDeposit amount to deposit
	 */
	public void makeDeposit(double cashToDeposit) {
		increaseCashInAccount(cashToDeposit);
		System.out.println("deposit money");	
		
	}

	/**
	 * Legacy misspelled alias kept for compatibility with older examples.
	 *
	 * @param cashToDeposite amount to deposit
	 * @deprecated use {@link #makeDeposit(double)}
	 */
	@Deprecated
	public void makeDeposite(double cashToDeposite) {
		makeDeposit(cashToDeposite);
	}

}
