package com.sadevio.examples;

/**
 * Demonstrates iterative and recursive binary search over a sorted integer array.
 */
public class BinarySearch {

	/**
	 * Runs the binary search examples.
	 *
	 * @param args unused command-line arguments
	 */
	public static void main(String[] args) {

		int[] array = new int[] { 4, 5, 6, 7, 8, 10, 14, 17, 18 };
		int numberToFind = 4;

		boolean found = binarySearch(array, numberToFind);
		System.out.println("Did we find the number : "+found);
		
		boolean found2 = binarySearch(array, 0, array.length-1, numberToFind);
		System.out.println("Did we find the number : "+found2);
		

	}
	
	/**
	 * Searches a sorted array using an iterative binary search.
	 *
	 * @param array sorted input array
	 * @param target value to find
	 * @return {@code true} when the target exists in the array
	 */
	public static boolean binarySearch(int[] array, int target) {
		int low = 0;
		int high = array.length - 1;
		
		while (high >= low) {
			
			int middle = (low + high) / 2;
			
			if (array[middle] == target) {
				return true;
			}else if (array[middle] < target) {
				low = middle + 1;
			}else if (array[middle] > target) {
				high = middle - 1;
			}
		}
		return false;

	}
	
	/**
	 * Searches a sorted array recursively between inclusive bounds.
	 *
	 * @param a sorted input array
	 * @param start inclusive start index
	 * @param end inclusive end index
	 * @param target value to find
	 * @return {@code true} when the target exists in the selected range
	 */
	public static boolean binarySearch(int[] a, int start, int end, int target) {
	    int middle = (start + end) / 2;
	    if(end < start) {
	        return false;
	    } 

	    if(target==a[middle]) {
	        return true;
	    } else if(target<a[middle]) {
	        return binarySearch(a, start, middle - 1, target);
	    } else {
	        return binarySearch(a, middle + 1, end, target);
	    }
	}

}
