package com.sadevio.game.battleship;

/**
 * Single cell on the Battleship board.
 */
public class Cell {  // save as Cell.java
	   // package access
	CellStatus content; // content of this cell of type Seed.
	                 // take a value of Seed.EMPTY, Seed.CROSS, or Seed.NOUGHT
	   int row, col; // row and column of this cell, not used in this program
	   
	   /**
	    * Creates an unpositioned cell with default content.
	    */
	   public Cell() {
		   clear();
	   }
	 
	   /** Constructor to initialize this cell */
	   public Cell(int row, int col) {
	      this.row = row;
	      this.col = col;
	      clear();  // clear content
	   }
	 
	   /** Clear the cell content to EMPTY */
	   public void clear() {
	      content = CellStatus.NOTSELECTED;
	   }
	 
//	   /** Paint itself */
//	   public void paint() {
//	      switch (content) {
//	         case CROSS:  System.out.print(" X "); break;
//	         case NOUGHT: System.out.print(" O "); break;
//	         case EMPTY:  System.out.print("   "); break;
//	      }
//	   }
	}
