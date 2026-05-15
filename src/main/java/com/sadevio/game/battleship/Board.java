package com.sadevio.game.battleship;

import java.util.Random;
import java.util.Scanner;

/**
 * Represents the state and rules of a small five-by-five Battleship board.
 */
public class Board {  // save as Board.java
	   // Named-constants for the dimensions
	   final int ROWS = 5;
	   final int COLS = 5;
	 
	   // package access
	   Cell[][] board;  // a board composes of ROWS-by-COLS Cell instances
	   int currentRow, currentCol;  // the current seed's row and column
	   int[][] ships = new int[3][2];
	   
	   int attempts=0, shotHit=0;
	 
	   /** Constructor to initialize the game board */
	   public Board() {
		   board = new Cell[ROWS][COLS];  // allocate the array
	      for (int row = 0; row < ROWS; ++row) {
	         for (int col = 0; col < COLS; ++col) {
	        	 board[row][col] = new Cell(row, col); // allocate element of the array
	         }
	      }
	      
	      initShips();
	   }
	 
	   /** Initialize (or re-initialize) the contents of the game board */
	   private void initShips(){
	        Random random = new Random();
	        
	        for(int ship=0 ; ship < 3 ; ship++){
	            ships[ship][0]=random.nextInt(5);
	            ships[ship][1]=random.nextInt(5);
	            
	            //let's check if that shot was already tried 
	            //if it was, just finish the do...while when a new pair was randomly selected
	            for(int last=0 ; last < ship ; last++){
	                if( (ships[ship][0] == ships[last][0])&&(ships[ship][1] == ships[last][1]) )
	                    do{
	                        ships[ship][0]=random.nextInt(5);
	                        ships[ship][1]=random.nextInt(5);
	                    }while( (ships[ship][0] == ships[last][0])&&(ships[ship][1] == ships[last][1]) );
	            }
	            
	        }
	    }
	 
	   /**
	    * Prints the current board state to standard output.
	    */
	   public void showBoard(){
	        System.out.println("\t1 \t2 \t3 \t4 \t5");
	        System.out.println();
	        
	        for(int row=0 ; row < 5 ; row++ ){
	            System.out.print((row+1)+"");
	            for(int column=0 ; column < 5 ; column++ ){
	                if(board[row][column].content==CellStatus.NOTSELECTED){
	                    System.out.print("\t"+"~");
	                }else if(board[row][column].content==CellStatus.MISS){
	                    System.out.print("\t"+"*");
	                }else if(board[row][column].content==CellStatus.SHIPHIT){
	                    System.out.print("\t"+"X");
	                }
	                
	            }
	            System.out.println();
	        }

	    }
	   
	   /**
	    * Reads a shot from standard input and updates the board state.
	    */
	   public void shoot(){
	        Scanner input = new Scanner(System.in);
	        
	        Cell currentAttemp = new Cell();
	        
	        System.out.print("Row: ");
	        currentAttemp.row = input.nextInt();
	        currentAttemp.row--;
	        
	        System.out.print("Column: ");
	        currentAttemp.col = input.nextInt();
	        currentAttemp.col--;
	        input.close();
	        attempts++;
	        
          if(hit(currentAttemp)){
	          hint(currentAttemp);
	          shotHit++;
	          board[currentAttemp.row][currentAttemp.col].content=CellStatus.SHIPHIT;
	      }                
	      else{
	          hint(currentAttemp);
	          board[currentAttemp.row][currentAttemp.col].content=CellStatus.MISS;
	      }
          
	        
	    }
	   
	   private boolean hit(Cell shoot){
	        
	        for(int ship=0 ; ship<ships.length ; ship++){
	            if( shoot.row==ships[ship][0] && shoot.col==ships[ship][1]){
	                System.out.printf("You hit a ship located in (%d,%d)\n",shoot.row+1,shoot.col+1);
	                return true;
	            }
	        }
	        return false;
	    }
	   
	   private void hint(Cell shoot){
	        int row=0,
	            column=0;
	        
	        for(int line=0 ; line < ships.length ; line++){
	            if(ships[line][0]==shoot.row)
	                row++;
	            if(ships[line][1]==shoot.col)
	                column++;
	        }
	        
	        System.out.printf("\nHint %d: \nRow %d -> %d ships\n" +
	        		"Column %d -> %d ships\n",this.getAttempts(),shoot.row+1,row,shoot.col+1,column);
	    }
	    
	   /**
	    * @return number of shot attempts made by the player
	    */
	   public int getAttempts(){
		   return attempts;
	   }
	   
	   
	   /**
	    * @return {@code true} while there are still ships to find
	    */
	   public boolean gameFinished(){
		   if(shotHit!=3){
			   return true;
		   }else{
			   return false;
		   }
	   }
	 
	}
