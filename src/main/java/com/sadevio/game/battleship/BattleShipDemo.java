package com.sadevio.game.battleship;

import com.sadevio.game.battleship.Board;

/**
 * Console entry point for the Battleship game example.
 */
public class BattleShipDemo {

    /**
     * Starts a small Battleship game on a five-by-five board.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        
        
        Board battleBoard = new Board();
        
        System.out.println();
        
        do{
        	battleBoard.showBoard();
        	battleBoard.shoot();

        }while(battleBoard.gameFinished());
        
        System.out.println("\n\n\nBattleship Java game finished! You hit 3 ships in "+battleBoard.getAttempts()+" attempts");
        battleBoard.showBoard();
    }
    
}
