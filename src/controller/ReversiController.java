/**
 * Class is the Controller for the Reversi game. This class allows a View class
 * to talk to the model through methods that it provides. This class has methods
 * for human piece placement, computer piece placement, is the game over or is
 * it a time, moving to the next player and many more.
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
	 * @author Daniel Shapiro
	 * @params modelObj A ReversiModel object that is passed into the controller
	 * to be used.
	 */
	public ReversiController(ReversiModel modelObj)  {
		this.modelObj = modelObj;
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
	 * {@link model.ReversiModel#placePiece(row, col)} method. Method assumes
	 * that the list of valid spots is not empty.</p>
	 * 
	 * @author Daniel Shapiro
	 * @param row An integer that represents the row
	 * @param col An integer that represents the column
	 * @return A boolean, true that the piece was placed at the coordinate.
	 * False that the piece was not placed at the coordinate due to it not being
	 * a valid coordinate. 
	 */
	public boolean humanTurn(int row, int col) {
		
		// If the spot is valid place the piece
		if (this.modelObj.isSpotValid(row, col)) {
			this.modelObj.placePiece(row, col);
			return true;
		}
		return false; // If the piece could be placed or not.
	}
	
	/**
	 * Performs the computer's turn.
	 * 
	 * <p>Calls the {@link model.ReversiModel#runComputerTurn()} method to find
	 * and place a piece on the board.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A boolean, which is captured from the return of the
	 * {@link model.ReversiModel#runComputerTurn()} method. True if a piece was
	 * place and false if a piece was not placed.
	 */
	public boolean computerTurn() {
		
		// If the list is not empty
		if (!this.isValidSpotsListEmpty()) {
			this.modelObj.runComputerTurn();
			return true; // piece was placed
		}
		return false; // piece was not placed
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
	 * Returns a boolean to know if the game is a tie using the
	 * {@link model.ReversiModel#isTie()} method.
	 * 
	 * <p>Assumes that the game is over.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A boolean, true that the game resulted in a tie, false that the
	 * game was not a tie.
	 */
	public boolean isTie() {
		return this.modelObj.isTie();
	}
	
	/**
	 * Returns a boolean to know if the human player won the game or not using
	 * the {@link model.ReversiModel#didHumanWin()} method.
	 * 
	 * <p>Assumes that the game is over.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A boolean, true that the human player won the game, false that
	 * the human player did not win.
	 */
	public boolean didHumanWin() {
		return this.modelObj.didHumanWin();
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
	
	/**
	 * Save's the game board by calling the {@link model.ReversiModel#save()}
	 * method.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException if there is an issue saving the game state
	 */
	public void saveBoard() throws IOException {
		this.modelObj.save();
	}
	
	/**
	 * Delete's the existing saved board if a saved one exists by calling the
	 * {@link model.ReversiModel#deleteSaveIfExists()} method.
	 * 
	 * @author Daniel Shapiro
	 */
	public void deleteSavedBoard() {
		this.modelObj.deleteSaveIfExists();
	}
	
	/**
	 * Puts the pieces on the board either from a load or a new game by calling
	 * the {@link model.ReversiModel#setUpBoard()} method.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException raised if a file doesn't exist after the constructor
	 * determines it exists or some other unknown IO issue.
	 * @throws ClassNotFoundException should not be raised under normal
	 * circumstances
	 */
	public void setUpBoard() throws IOException, ClassNotFoundException {
		this.modelObj.setUpBoard();
	}
}