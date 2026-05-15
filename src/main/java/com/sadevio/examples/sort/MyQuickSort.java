package com.sadevio.examples.sort;

// http://www.java2novice.com/java-sorting-algorithms/quick-sort/

/**
 * Demonstrates in-place quicksort for integer arrays.
 */
public class MyQuickSort {
    
    private int array[];
    
    public static void main(String a[]){
        
        MyQuickSort sorter = new MyQuickSort();
        int[] input = {24,2,45,20,56,75,2,56,99,53,12};
        sorter.sort(input);
        for(int i:input){
            System.out.print(i);
            System.out.print(" ");
        }
    }
 
    /**
     * Sorts the supplied array in ascending order using quicksort.
     *
     * @param inputArr array to sort in place
     */
    public void sort(int[] inputArr) {
         
        if (inputArr == null || inputArr.length == 0) {
            return;
        }
        this.array = inputArr;
        quickSort(0, inputArr.length - 1);
    }
 
    private void quickSort(int lowerIndex, int higherIndex) {
         
        int low = lowerIndex;
        int high = higherIndex;
        // calculate pivot number, I am taking pivot as middle index number
        int pivot = array[lowerIndex+(higherIndex-lowerIndex)/2];
        // Divide into two arrays
        while (low <= high) {
            /**
             * In each iteration, we will identify a number from left side which
             * is greater then the pivot value, and also we will identify a number
             * from right side which is less then the pivot value. Once the search
             * is done, then we exchange both numbers.
             */
            while (array[low] < pivot) {
            	low++;
            }
            while (array[high] > pivot) {
            	high--;
            }
            if (low <= high) {
                exchangeNumbers(low, high);
                //move index to next position on both sides
                low++;
                high--;
            }
        }
        // call quickSort() method recursively
        if (lowerIndex < high)
            quickSort(lowerIndex, high);
        if (low < higherIndex)
            quickSort(low, higherIndex);
    }
 
    private void exchangeNumbers(int low, int high) {
        int temp = array[low];
        array[low] = array[high];
        array[high] = temp;
    }
}
