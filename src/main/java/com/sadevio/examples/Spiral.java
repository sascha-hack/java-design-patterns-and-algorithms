package com.sadevio.examples;

/**
 * Demonstrates clockwise spiral traversal of a rectangular matrix.
 */
public class Spiral {

	public static void main(String[] args) {
		
		int a[][] = { 
				{1,  2,  3,  4,  5,  6},
		        {7,  8,  9,  10, 11, 12},
		        {13, 14, 15, 16, 17, 18}
		    };
		 
	    /*  x - starting row index
	        maxX - ending row index
	        y - starting column index
	        maxY - ending column index
	        i - iterator
	    */
		
		int i, x = 0, y = 0;
		int maxX = a.length;
		int maxY = a[0].length;
	 
	    while (x < maxX && y < maxY)
	    {
	        /* Print the first row from the remaining rows */
	        for (i = y; i < maxY; ++i)
	        {
	            System.out.println(a[x][i]);
	        }
	        x++;
	 
	        /* Print the last column from the remaining columns */
	        for (i = x; i < maxX; ++i)
	        {
	        	System.out.println( a[i][maxY-1]);
	        }
	        maxY--;
	 
	        /* Print the last row from the remaining rows */
	        if ( x < maxX)
	        {
	            for (i = maxY-1; i >= y; --i)
	            {
	            	System.out.println(a[maxX-1][i]);
	            }
	            maxX--;
	        }
	 
	        /* Print the first column from the remaining columns */
	        if (y < maxY)
	        {
	            for (i = maxX-1; i >= x; --i)
	            {
	            	System.out.println( a[i][y]);
	            }
	            y++;    
	        }        
	    }
	}
}
