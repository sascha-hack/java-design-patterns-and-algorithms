package com.sadevio.examples;

/**
 * Demonstrates prime-number detection with trial division.
 */
public class PrimeSieve {
	
    /**
     * Prints prime numbers below twenty.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) { 
        int n = 20;

        for(int i = 1; i < n ; i++){
        	
        	if(isPrime(i)){
        		System.out.println("yes "+i);
        	}
        }
    }
    
    
    /**
     * Checks whether a number is prime.
     *
     * @param n number to check
     * @return {@code true} when {@code n} is prime
     */
    public static boolean isPrime(int n) {
       
    	if (n < 2) return false;
    	if (n == 2) return true;
    	 //check if n is a multiple of 2
        if (n%2==0) return false;
        //if not, then just check the odds
        for(int i=3;i*i<=n;i+=2) {
            if(n%i==0)
                return false;
        }
        return true;
    }
}
