/**
 * 
 *  @author Daniel Shapiro
 *  @version 1.0
 */
package controller;
import java.io.IOException;
import java.util.ArrayList;

import model.ReversiModel;

public class ReversiController {
	
	/**
	 * Holds an instance of the ReversiModel.
	 */
	private ReversiModel modelObj;
	
	/**
	 * Constructor of the class and constructs a {@link model.ReversiModel}
	 * instance.
	 * 
	 * @throws IOException raised if a file doesn't exist after the model
	 * constructor determines it exists or some other unknown IO issue.
	 * @throws ClassNotFoundException should not be raised under normal
	 * circumstances within in the model
	 */
	public ReversiController() throws IOException, ClassNotFoundException {
		this.modelObj = new ReversiModel();
	}
	
	/**
	 * Returns a boolean to know if the current player is human or the computer.
	 * @author Daniel Shapiro
	 * @return A boolean, true when it is the humans turn, false when it is not.
	 */
	public boolean isHumanTurn() {
		return this.modelObj.isHumanTurn();
	}
	
	/**
	 * Places the piece for the human player when the row and column are valid
	 * places to set the piece.
	 * 
	 * <p>Method first checks that the row and column are valid using the
	 * {@link model.ReversiModel#isSpotValid(row, col)} method. If the spot is
	 * valid then a piece is placed at the coordinate using the
	 * {@link model.ReversiModel#placePiece(row, col)} method. Switching to the
	 * next player always occurs no matter what by using the
	 * {@link model.ReversiModel#nextPlayer()}. Method assumes that the list
	 * of valid spots is not empty.</p>
	 * 
	 * @author Daniel Shapiro
	 * @param row An integer that represents the row
	 * @param col An integer that represents the column
	 * @return A boolean, true that the piece was placed at the coordinate.
	 * False that the piece was not placed at the coordinate due to it not being
	 * a valid coordinate. 
	 */
	public boolean humanTurn(int row, int col) {
		
		// Check to see if the coordinate is valid to place
		boolean isCoordValid = this.modelObj.isSpotValid(row, col);
		
		// If the spot is valid place the piece
		if (isCoordValid) {
			this.modelObj.placePiece(row, col);
		}
		
		this.modelObj.nextPlayer(); // Always Switch to next player
		return isCoordValid; // If the piece could be placed or not.
	}
	
	/**
	 * Performs the computer's turn.
	 * 
	 * <p>Calls the {@link model.ReversiModel#runComputerTurn()} method to find
	 * and place a piece on the board then calls the
	 * {@link model.ReversiModel#nextPlayer()} to switch to the next player.
	 * Switching to the next player happens no matter if the computer could
	 * place a piece or not.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A boolean, which is captured from the return of the
	 * {@link model.ReversiModel#runComputerTurn()} method. True if a piece was
	 * place and false if a piece was not placed.
	 */
	public boolean computerTurn() {
		
		// Determines if the list of valid spots for computer is empty or not
		boolean isListEmpty = this.isValidSpotsListEmpty();
		
		// If the list is not empty
		if (!isListEmpty) {
			this.modelObj.runComputerTurn();
		}
		
		this.modelObj.nextPlayer(); // Switch to next player
		return isListEmpty;
	}
	
	/**
	 * Returns a boolean to see if weather the list of valid spots for the
	 * current player is empty or not.
	 * 
	 * <p>Calls the {@link model.ReversiModel#getValidSpots()} method to get the
	 * list of valid spots.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A boolean, true if the list of valid spots for the current player
	 * is empty. False if the list is not empty.
	 */
	public boolean isValidSpotsListEmpty() {
		// Retrieve the list of valid spots
		ArrayList<int[]> validSpotList = this.modelObj.getValidSpots();
		
		// If the valid spot list is empty means player has no options
		return (validSpotList.size() == 0);
	}
	
	/**
	 * Switched to the next player using the
	 * {@link model.ReversiModel#nextPlayer()} method.
	 * @author Daniel Shapiro
	 */
	public void nextPlayer() {
		this.modelObj.nextPlayer(); // Switch to next player
	}
	
	/**
	 * Returns a boolean to know if the game is over or not using the
	 * {@link model.ReversiModel#isGameOver()} method.
	 * 
	 * @author Daniel Shapiro
	 * @return A boolean, true the game is over, false the game is not over.
	 */
	public boolean isGameOver() {
		return this.modelObj.isGameOver();
	}
	
	/**
	 * Returns a boolean to know if the game is a tie.
	 * 
	 * <p>First the game must be over so {@link #isGameOver()} is checked. If
	 * the game is over then the {@link model.ReversiModel#isTie()} is
	 * called.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A boolean, true that the game resulted in a tie, false that the
	 * game is not over yet/ the game was not a tie.
	 */
	public boolean isTie() {
		
		// If the game is over check for the tie
		if (this.isGameOver()) {
			return this.modelObj.isTie();
		}
		return false; // When the game is not over yet
	}
	
	/**
	 * Returns a boolean to know if the human player won the game or not.
	 * 
	 * <p>First the game must be over so {@link #isGameOver()} is checked. If
	 * the game is over then the {@link model.ReversiModel#didHumanWin()} is
	 * called.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A boolean, true that the human player won the game, false that
	 * thegame is not over yet/ the human player did not win.
	 */
	public boolean didHumanWin() {
		
		// If the game is over check if the human won or not
		if (this.isGameOver()) {
			return this.modelObj.didHumanWin();
		}
		return false; // When the game is not over yet
	}
	
	/**
	 * Retrieves the current human player's score.
	 * 
	 * @author Daniel Shapiro
	 * @return An integer, of the current player's score in the game which is
	 * the count of the number of the human player's colored pieces that are on
	 * the board.
	 */
	public int getHumanScore() {
		return this.modelObj.getPlayerScore();
	}
	
	/**
	 * Retrieves the current computer score.
	 * 
	 * @author Daniel Shapiro
	 * @return An integer, of the current computer score in the game which is
	 * the count of the number of the computer player's colored pieces that are
	 * on the board.
	 */
	public int getComputerScore() {
		return this.modelObj.getComputerScore();
	}	
}