package com.sadevio.examples;

/**
 * Prints coordinates that move outward from an origin in a square spiral.
 */
public class Spiral2 {

	/**
	 * Runs a bounded coordinate spiral demo.
	 *
	 * @param args unused command-line arguments
	 */
	public static void main(String[] args) {
		printSpiral(25);
	}

	/**
	 * Prints the requested number of coordinates in spiral order.
	 *
	 * @param pointsToPrint number of coordinates to print
	 */
	public static void printSpiral(int pointsToPrint) {
	int currDir = 0;
	int stepsPerSide = 1;
	int currSteps = 0;
	int startX = 0;
	int startY = 0;
	int x =startX;
	int y = startY;
	 
	for (int printed = 0; printed < pointsToPrint; printed++)
	{
	    System.out.println(x+" "+ y);
	   
	    switch(currDir)
	    {
	        case 0:
	            x += 1;
	            break;
	        case 1:
	            y += 1;
	            break;
	        case 2:
	            x -= 1;
	            break;
	        case 3:
	            y -= 1;
	            break;
	    }
	   
	    currSteps++;
	    if (currSteps >= stepsPerSide)
	    {
	        currDir = (currDir + 1) % 4;
	        if (currDir == 0 || currDir == 2)
	        {
	            ++stepsPerSide;
	        }
	        currSteps = 0;
	    }
	}
	}
	
}
