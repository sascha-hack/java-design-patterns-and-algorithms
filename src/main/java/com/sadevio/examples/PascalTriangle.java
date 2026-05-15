package com.sadevio.examples;

/**
 * Builds and prints rows from Pascal's triangle using a two-dimensional array.
 */
public class PascalTriangle {

	public static void main(String[] args) {


		int n = 7;
		
		int[][] array = new int[n+1][]; 
		
		array[0] = new int[2+1];
		array[0][0] = 1;
		
		for (int i = 1; i <= array.length - 1; i++) {
			array[i] = new int[i+2];
			for (int j = 1; j < array[i].length - 1; j++) {
				array[i][j] = array[i-1][j-1] + array[i-1][j];
			}
		}
		
		
		
		// print results
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j < array[i].length - 1; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
		
	}

}
