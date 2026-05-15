package com.sadevio.patterns.facade;

/**
 * Facade that coordinates account, security-code, and funds checks for a bank account.
 */
public class BankAccountFacade {
	
	private int accountNumber;
	
	private int securityCode;
	
	AccountNumberCheck acctChecker;
	SecurityCodeCheck codeChecker;
	FundsCheck fundChecker;
	
	WelcomeToBank bankWelcome;
	
	/**
	 * Creates a facade for the supplied account credentials.
	 *
	 * @param newAcctNum account number to access
	 * @param newSecOde security code to verify
	 */
	public BankAccountFacade(int newAcctNum, int newSecOde) {
		
		this.accountNumber = newAcctNum;
		this.securityCode = newSecOde;
		
		bankWelcome = new WelcomeToBank();
		acctChecker = new AccountNumberCheck();
		codeChecker = new SecurityCodeCheck();
		fundChecker = new FundsCheck();
		
		
	}
	
	/**
	 * @return account number configured for this facade
	 */
	public int getAccountNumber() {return accountNumber;}

	/**
	 * @return security code configured for this facade
	 */
	public int getSecurityCode() {return securityCode;}
	
	/**
	 * Attempts to withdraw cash after validating account number, security code, and balance.
	 *
	 * @param cashToGet amount to withdraw
	 */
	public void withdrawCash(double cashToGet) {
		
		if(acctChecker.accountActive(getAccountNumber()) && codeChecker.isCodeCorrect(getSecurityCode()) && fundChecker.haveEnoughMoney(cashToGet)){
			System.out.println("Transaction complete \n");
		}else {
			System.out.println("Transaction fail \n");
		}
		
	}
	
	/**
	 * Deposits cash after validating account number and security code.
	 *
	 * @param cashToDeposit amount to deposit
	 */
	public void depositCash(double cashToDeposit) {
		
		if(acctChecker.accountActive(getAccountNumber()) && codeChecker.isCodeCorrect(getSecurityCode())){
			
			fundChecker.makeDeposit(cashToDeposit);
			System.out.println("New balance is "+fundChecker.getCashInAccount()+"\n");
			System.out.println("Transaction complete \n");
		}else {
			System.out.println("Transaction fail \n");
		}
		
	}

	/**
	 * Legacy misspelled alias kept for compatibility with older tests and examples.
	 *
	 * @param cashToDeposite amount to deposit
	 * @deprecated use {@link #depositCash(double)}
	 */
	@Deprecated
	public void depositeCash(double cashToDeposite) {
		depositCash(cashToDeposite);
	}

}
