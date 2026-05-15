package com.sadevio.patterns.facade;

/**
 * Subsystem check that validates a security code for the Facade pattern example.
 */
public class SecurityCodeCheck {
	
	private int securtyCode = 1234;
	
	/**
	 * @return expected security code for the demo
	 */
	public int getSecurityCode() { return securtyCode;}
	
	/**
	 * Checks whether the provided security code is correct.
	 *
	 * @param secCodeToCheck security code to validate
	 * @return {@code true} when the code matches
	 */
	public boolean isCodeCorrect(int secCodeToCheck) {
		
		if(securtyCode == secCodeToCheck) {
			return true;
		}else {
			return false;
		}
	}

}
