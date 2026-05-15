package com.sadevio.examples;

/**
 * Demonstrates recursive and iterative Fibonacci-number calculation.
 */
public class Fibonacci {

	/**
	 * Prints the first ten Fibonacci values with both implementations.
	 *
	 * @param args unused command-line arguments
	 */
	public static void main(String args[]) {
		 
        //input to print Fibonacci series upto how many numbers
        System.out.print("Enter number upto which Fibonacci series to print: ");
        int number = 10;
 
        System.out.println("\n\nFibonacci series upto " + number +" numbers : ");
        //printing Fibonacci series upto number
        for(int i=1; i<=number; i++){
            System.out.print(fibonacciRecursion(i) +" ");
        }
        System.out.println();
        for(int i=1; i<=number; i++){
            System.out.print(fibonacciLoop(i) +" ");
        }
        
    } 
 
    /**
     * Calculates the Fibonacci number at the supplied one-based position recursively.
     *
     * @param number one-based sequence position
     * @return Fibonacci value at the position
     */
    public static int fibonacciRecursion(int number){
        if(number == 1 || number == 2){
            return 1;
        }
 
        return fibonacciRecursion(number-1) + fibonacciRecursion(number-2);
    }

    /**
     * Legacy misspelled alias kept for compatibility with older examples.
     *
     * @param number one-based sequence position
     * @return Fibonacci value at the position
     * @deprecated use {@link #fibonacciRecursion(int)}
     */
    @Deprecated
    public static int fibonacciRecusion(int number){
        return fibonacciRecursion(number);
    }
 
    /**
     * Calculates the Fibonacci number at the supplied one-based position iteratively.
     *
     * @param number one-based sequence position
     * @return Fibonacci value at the position
     */
    public static int fibonacciLoop(int number){
        if(number == 1 || number == 2){
            return 1;
        }
        int fibo1=1, fibo2=1, fibonacci=0;
        for(int i= 3; i<= number; i++){
            fibonacci = fibo1 + fibo2; //Fibonacci number is sum of previous two Fibonacci number
            fibo1 = fibo2;
            fibo2 = fibonacci;
 
        }
        return fibonacci; //Fibonacci number
    }

}
