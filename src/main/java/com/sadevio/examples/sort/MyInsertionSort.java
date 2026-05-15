package com.sadevio.examples.sort;

/**
 * Demonstrates insertion sort for integer arrays.
 */
public class MyInsertionSort {
	
//	- See more at: http://www.java2novice.com/java-sorting-algorithms/insertion-sort/#sthash.egeBqq0o.dpuf

	 
    public static void main(String a[]){
        int[] arr1 = {10,34,2,56,7,67,88,42};
        int[] arr2 = doInsertionSort(arr1);
        for(int i:arr2){
            System.out.print(i);
            System.out.print(", ");
        }
    }
     
    /**
     * Sorts the supplied array in ascending order using insertion sort.
     *
     * @param input array to sort in place
     * @return the same array instance after sorting
     */
    public static int[] doInsertionSort(int[] input){
         
        int temp;
        for (int i = 1; i < input.length; i++) {
            for(int j = i ; j > 0 ; j--){
                if(input[j] < input[j-1]){
                    temp = input[j];
                    input[j] = input[j-1];
                    input[j-1] = temp;
                }
            }
        }
        return input;
    }
}
