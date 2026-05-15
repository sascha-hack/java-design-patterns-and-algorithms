package com.sadevio.examples.sort;

/**
 * Demonstrates merge sort for integer arrays.
 */
public class MyMergeSort {
        
    //- See more at: http://www.java2novice.com/java-sorting-algorithms/merge-sort/#sthash.b7aqnH6z.dpuf

 
    public static void main(String a[]){
         
        int[] inputArr = {45,23,11,89,77,98,4,28,65,43};
        
        mergeSort(inputArr);
        for(int i:inputArr){
            System.out.print(i);
            System.out.print(" ");
        }
    }
     
 
    /**
     * Sorts the supplied array in ascending order using merge sort.
     *
     * @param a array to sort in place
     */
    public static void mergeSort(int [] a)
	{
    	int[] tmp = new int[a.length];
		mergeSort(a, tmp,  0,  a.length - 1);
	}


	private static void mergeSort(int [ ] a, int [ ] tmp, int left, int right)
	{
		if( left < right )
		{
			int center = (left + right) / 2;
			mergeSort(a, tmp, left, center);
			mergeSort(a, tmp, center + 1, right);
			merge(a, tmp, left, center + 1, right);
		}
	}


    private static void merge(int[ ] array, int[ ] tmp, int left, int mid, int rightEnd )
    {
        int leftEnd = mid - 1;
        int k = left;
        int length = rightEnd - left + 1;

        while(left <= leftEnd && mid <= rightEnd)
            if(array[left] <= (array[mid]))
                tmp[k++] = array[left++];
            else
                tmp[k++] = array[mid++];

        while(left <= leftEnd)    // Copy rest of first half
            tmp[k++] = array[left++];

        while(mid <= rightEnd)  // Copy rest of right half
            tmp[k++] = array[mid++];

        // Copy tmp back
        for(int i = 0; i < length; i++, rightEnd--)
        	array[rightEnd] = tmp[rightEnd];
    }
}
