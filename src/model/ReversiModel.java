/*
 * File: ReversiModel.java
 * Author: Kevin Arguelles
 */
package model;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Observable;
import java.util.Random;

/**
 * Represents the model of the Reversi game using the MVC architecture. Provides
 * a board that can track the game state, simulate captures, and the ability to
 * save and load the state of the game. Loading happens automatically when a
 * model is created if the file save_game.dat exists, otherwise a new game of
 * Reversi is created.
 * 
 * @author Kevin Arguelles
 */
@SuppressWarnings("deprecation")
public class ReversiModel extends Observable {
	/**
	 * Represents a piece on the Reversi board. BLACK and WHITE are the players
	 * respective pieces and EMPTY represents the absence of a piece at a
	 * position on the board.
	 * 
	 * @author Kevin Arguelles
	 */
	public enum Piece {
		WHITE('W'), BLACK('B'), EMPTY(' ');
		private char value;
		
		/**
		 * Instantiates a Piece enum with a character value.
		 * 
		 * @author Kevin Arguelles
		 * @param value the character value that represents a piece
		 */
		private Piece(char value) {
			this.value = value;
		}
		
		/**
		 * Gets the character value of a piece
		 * 
		 * @author Kevin Arguelles
		 * @return the character value that represents a Piece
		 */
		private char getValue() {
			return value;
		}
	}
	
	private ReversiBoard board;
	private static final int[][] GRID_DIRECTIONS = new int[][] {{-1, 1}, 
		{0, 1}, {1, 1}, {1, 0}, {1, -1}, {0, -1}, {-1, -1}, {-1, 0}};
	
	/**
	 * Initializes the model by setting up the ReversiBoard.
	 * 
	 * @author Kevin Arguelles
	 */
	public ReversiModel() {
		board = new ReversiBoard();
		
	}	
	
	/**
	 * Sets up the internal board for the model. This method will attempt to
	 * load a previous state from save_game.dat and if there isn't save data
	 * the a board for a new game is created.
	 *
	 * @author Kevin Arguelles
	 * @throws IOException raised if a file doesn't exist after the constructor
	 * determines it exists or some other unknown IO issue.
	 * @throws ClassNotFoundException should not be raised under normal
	 * circumstances
	 */
	public void setUpBoard() throws IOException, ClassNotFoundException {
		boolean noPreviousSave = !board.load();
		if (noPreviousSave) {
			setPiece(Piece.WHITE, 3, 3);
			setPiece(Piece.BLACK, 3, 4);
			setPiece(Piece.BLACK, 4, 3);
			setPiece(Piece.WHITE, 4, 4);
		} else {
			// Notify the view of the loaded board state
			for (int i = 0; i < 8; i++) {
				for (int j = 0; j < 8; j++) {
					Piece curPiece = pieceAt(i, j);
					if (curPiece != Piece.EMPTY)
						notifyChange(curPiece, i, j);
				}
			}
		}
	}
	
	
	
	
	/**
	 * Notifies the observers of ReversiModel that a piece changed at position
	 * (i, j) on the board to the piece color. The pieceType element passed to
	 * the observers is either 0 for white or 1 for black. It is assumed the
	 * updating piece is not Piece.EMPTY since that is not a legal operation on
	 * the board.
	 * 
	 * @author Kevin Arguelles
	 * @param piece the type of piece (Piece.BLACK or Piece.WHITE)
	 * @param i the row index
	 * @param j the column index
	 */
	private void notifyChange(Piece piece, int i, int j) {
		int pieceType = piece == Piece.WHITE ? 0 : 1;
		setChanged();
		notifyObservers(new int[]{pieceType, i, j}); 
	}
	
	/**
	 * Saves the current state of the board to a file called save_game.dat to
	 * the relative directory the program is running 
	 * 
	 * @author Kevin Arguelles
	 * @throws IOException if there is an issue saving the game state
	 */
	public void save() throws IOException {
		board.save();
	}
	
	/**
	 * Deletes existing save data of the Reversi board if it exists.
	 * 
	 * @author Kevin Arguelles
	 */
	public void deleteSaveIfExists() {
		File saveFile = new File("save_game.dat");
		if (saveFile.exists()) {
			saveFile.delete();
		}
	}
	
	/**
	 * Sets the piece at i, j to the character piece on the board. Also notifies
	 * any added Observers that the board had a piece placed / flipped at the
	 * coordinates (i, j). The color of the piece can be deciphered with
	 * isHumanTurn().
	 * 
	 * @author Kevin Arguelles
	 * @param piece the piece to set position (i, j) to
	 * @param i the row index
	 * @param j the column index
	 */
	public void setPiece(Piece piece, int i, int j) {
		board.setPiece(piece.getValue(), i, j);
		// Observers should know the coordinates of the change
		notifyChange(piece, i, j);
	}
	
	/**
	 * Returns the piece on the board at position (i, j).
	 * 
	 * @author Kevin Arguelles
	 * @param i the row index
	 * @param j the column index
	 * @return the piece at position (i, j) on the board
	 */
	public Piece pieceAt(int i, int j) {
		char pieceChar = board.pieceAt(i, j);
		if (pieceChar == Piece.EMPTY.getValue()) {
			return Piece.EMPTY;
		} else if (pieceChar == Piece.WHITE.getValue()) {
			return Piece.WHITE;
		} else {
			return Piece.BLACK;
		}
	}
	
	/**
	 * Moves the game to the next player.
	 * 
	 * @author Kevin Arguelles
	 */
	public void nextPlayer() {
		board.nextPlayer();
	}
	
	/**
	 * Returns true if the game is currently on the human turn and false
	 * otherwise.
	 * 
	 * @author Kevin Arguelles
	 * @return true if the game is on the human turn
	 */
	public boolean isHumanTurn() {
		return board.isHumanTurn();
	}
	
	/**
	 * Returns the number of white pieces captured on the board representing the
	 * player score.
	 * 
	 * @author Kevin Arguelles
	 * @return the number of white pieces captured on the board
	 */
	public int getPlayerScore() {
		int score = 0;
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				if (pieceAt(i, j) == Piece.WHITE) {
					score++;
				}
			}
		}
		return score;
	}
	
	/**
	 * Returns the number of black pieces captured on the board representing the
	 * computer score.
	 * 
	 * @author Kevin Arguelles
	 * @return the number of black pieces captured on the board
	 */
	public int getComputerScore() {
		int score = 0;
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				if (pieceAt(i, j) == Piece.BLACK) {
					score++;
				}
			}
		}
		return score;
	}
	
	/**
	 * Returns true if position (i, j) is a next to a piece placed
	 * on the board and false otherwise. Any position on the board that is
	 * not empty is not considered a bordering spot and this method will return
	 * false. Used as a helper method for getBorderingSpots().
	 * 
	 * @author Kevin Arguelles
	 * @param i the row index
	 * @param j the column index
	 * @return true if position (i, j) is a next to a piece placed
	 * on the board and false otherwise
	 */
	private boolean isBorderingSpot(int i, int j) {
		if (pieceAt(i, j) != Piece.EMPTY)
			return false;
		
		for (int d = 0; d < 8; d++) {
			int[] dir = GRID_DIRECTIONS[d];
			int x = j + dir[1], y = i + dir[0];
			
			if (!board.isOutOfBounds(y, x) && pieceAt(y, x) != Piece.EMPTY)
				return true;
		}
		return false;
	}
	/**
	 * Returns a list of positions bordering pieces on the board.
	 * 
	 * @author Kevin Arguelles
	 * @return an ArrayList<int[]> of positions bordering pieces placed on the
	 * board
	 */
	private ArrayList<int[]> getBorderingSpots() {
		ArrayList<int[]> borderingSpots = new ArrayList<>();
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				if (isBorderingSpot(i, j))
					borderingSpots.add(new int[] {i, j});
			}
		}
		return borderingSpots;
	}
	
	/**
	 * Returns a list of valid spots on the board for the current player to
	 * place a piece.
	 * 
	 * @author Kevin Arguelles
	 * @return an ArrayList<int[]> of valid spots on the board for the current
	 * player to place a piece
	 */
	public ArrayList<int[]> getValidSpots() {
		Piece enemyPiece = isHumanTurn() ? Piece.BLACK : Piece.WHITE;
		ArrayList<int[]> borderingSpots = getBorderingSpots();
		ArrayList<int[]> validSpots = new ArrayList<int[]>();
		// For each borderingSpot search for a valid move in every direction
		for (int[] borderingSpot : borderingSpots) {
			// Look for a valid move in each of the 8 directions
			for (int[] dir : GRID_DIRECTIONS) {
				int i = borderingSpot[0] + dir[0];
				int j = borderingSpot[1] + dir[1];
				int piecesCaptured = 0;
				boolean validSpot = false;
				
				while (!board.isOutOfBounds(i, j)) {
					// Instantly stop the search if an empty spot is found
					if (pieceAt(i, j) == Piece.EMPTY) {
						break;
					}
					
					if (pieceAt(i, j) == enemyPiece) {
						piecesCaptured++;
					} else {
						// Only count a valid spot if enemy pieces are taken
						if (piecesCaptured > 0)
							validSpot = true;
						break;
					}
					i += dir[0];
					j += dir[1];
				}
				if (validSpot) {
					validSpots.add(borderingSpot);
					break;
				}
			}
		}
		return validSpots;
	}
	
	/**
	 * Places a piece for the current player at the specified row and column and
	 * makes all the captures resulting from the move. The move at the
	 * coordinates (row, col) is assumed to be valid for placement to work
	 * correctly.
	 * 
	 * @author Kevin Arguelles
	 * @param row the row index
	 * @param col the column index
	 */
	public void placePiece(int row, int col) {
		Piece playerPiece = isHumanTurn() ? Piece.WHITE : Piece.BLACK;
		Piece enemyPiece = isHumanTurn() ? Piece.BLACK : Piece.WHITE;
		if (!board.isOutOfBounds(row, col))
			setPiece(playerPiece, row, col);
		for (int[] dir : GRID_DIRECTIONS) {
			int i = row + dir[0];
			int j = col + dir[1];
			int piecesCaptured = 0;
			boolean validCapture = false;
			
			while (!board.isOutOfBounds(i, j)) {
				if (pieceAt(i, j) == Piece.EMPTY) {
					break;
				}
				
				if (pieceAt(i, j) == enemyPiece) {
					piecesCaptured++;
				} else {
					// Only count a valid spot if enemy pieces are taken
					if (piecesCaptured > 0)
						validCapture = true;
					break;
				}
				i += dir[0];
				j += dir[1];
			}
			if (validCapture) {
				// Move back to the start of the line but one position forward
				i = row + dir[0];
				j = col + dir[1];
				// Flip pieces now that we know the move is valid
				for (int n = 0; n < piecesCaptured; n++) {
					setPiece(playerPiece, i, j);
					i += dir[0];
					j += dir[1];
				}
			}
		}
	}
	
	/**
	 * Returns true if the game is over, false otherwise.
	 * 
	 * @author Kevin Arguelles
	 * @return true if the game is over
	 */
	public boolean isGameOver() {
		ArrayList<int[]> player1Spots = getValidSpots();
		nextPlayer();
		ArrayList<int[]> player2Spots = getValidSpots();
		nextPlayer();
		if (player1Spots.isEmpty() && player2Spots.isEmpty()) {
			return true;
		}
		return false;
	}
	
	/**
	 * Returns true if the game resulted in a tie, false otherwise. Assumes the
	 * game is over.
	 * 
	 * @author Kevin Arguelles
	 * @return true if the game resulted in a tie
	 */
	public boolean isTie() {
		int player1Pieces = 0;
		int player2Pieces = 0;
		for (int i = 0; i < 8; i ++) {
			for (int j = 0; j < 8; j++) {
				if (pieceAt(i, j) == Piece.WHITE) {
					player1Pieces++;
				} else if (pieceAt(i, j) == Piece.BLACK) {
					player2Pieces++;
				}
			}
		}
		if (player1Pieces == player2Pieces)
			return true;
		return false;
	}
	
	/**
	 * Gets the number of pieces captured for the computer if a move is made
	 * at position (i, j).
	 * 
	 * @author Kevin Arguelles
	 * @param row the row index
	 * @param col the col index
	 * @return the number of pieces captured for the computer making a move at
	 * position (i, j)
	 */
	private int numPiecesCaptured(int row, int col) {
		Piece enemyPiece = Piece.WHITE;
		int totalPiecesCaptured = 0;
		for (int[] dir : GRID_DIRECTIONS) {
			int i = row + dir[0];
			int j = col + dir[1];
			int piecesCaptured = 0;
			boolean validCapture = false;
			
			while (!board.isOutOfBounds(i, j)) {
				if (pieceAt(i, j) == Piece.EMPTY) {
					break;
				}
				
				if (pieceAt(i, j) == enemyPiece) {
					piecesCaptured++;
				} else {
					// Only count a valid spot if enemy pieces are taken
					if (piecesCaptured > 0)
						validCapture = true;
					break;
				}
				i += dir[0];
				j += dir[1];
			}
			if (validCapture) {
				totalPiecesCaptured += piecesCaptured;
			}
		}
		return totalPiecesCaptured;
	}
	
	/**
	 * Performs the computer's move.
	 * 
	 * <p>Gets a coordinate from {@link #getBestComputerMove()} to place the
	 * piece. Then the method calls the {@link placePiece(row, col)} to place
	 * the piece on the board at that given coordinate. Method assumes that the
	 * list of valid spots is not empty.</p>
	 * 
	 * @author Daniel Shapiro
	 */
	public void runComputerTurn() {
		
		int[] coord = getBestComputerMove(); // Get the coordinate
		this.placePiece(coord[0], coord[1]); // Place the coordinate
	}
	
	/**
	 * Gets the best computer move by randomly selecting one of the available
	 * moves that will capture the most pieces.
	 * 
	 * @author Kevin Arguelles
	 * @throws IllegalStateException if this method is called and it is not the
	 * computer turn
	 * @return the best computer move randomly selected from moves that will
	 * make the most captures
	 */
	public int[] getBestComputerMove() {
		return getBestComputerMove(null);
	}
	
	/**
	 * Gets the best computer move by randomly selecting one of the available
	 * moves that will capture the most pieces. This version of the method takes
	 * a Random object which allows for the use of a set seed for testing.
	 * 
	 * @author Kevin Arguelles
	 * @param random a Random object which allows for the use of a set seed for
	 * testing
	 * @throws IllegalStateException if this method is called and it is not the
	 * computer turn
	 * @return the best computer move randomly selected from moves that will
	 * make the most captures
	 */
	public int[] getBestComputerMove(Random random) {
		if (isHumanTurn()) {
			throw new IllegalStateException("All computer logic should only be "
					+ "ran when it is the computer turn.");
		}
		ArrayList<int[]> validSpots = getValidSpots();
		ArrayList<int[]> bestSpots = new ArrayList<>();
		int highestPiecesCaptured = 0;
		for (int[] validSpot : validSpots) {
			int piecesForSpot = numPiecesCaptured(validSpot[0], validSpot[1]);
			
			// Clear the bestSpots if there is a high value move found
			if (piecesForSpot > highestPiecesCaptured) {
				bestSpots.clear();
				bestSpots.add(validSpot);
				highestPiecesCaptured = piecesForSpot;
			// Update the list of bestSpots if there is a tie
			} else if (piecesForSpot == highestPiecesCaptured) {
				bestSpots.add(validSpot);
			}
		}
		if (random == null) {
			random = new Random();
		}
		return bestSpots.get(random.nextInt(bestSpots.size()));
	}
	
	/**
	 * Returns a boolean do signal if the human player won or not.
	 * 
	 * <p>Method does not check if the game is over or not just checks if the
	 * current player score is greater than the computer's.</p> 
	 * 
	 * @author Daniel Shapiro
	 * @return A boolean, true that the human player won the game, false that
	 * the human player lost the game so the computer won the game.
	 */
	public boolean didHumanWin() {
		return this.getPlayerScore() > getComputerScore();
	}
	
	/**
	 * Checks to see if the row and column coordinate pair is within the list of
	 * valid spots.
	 * 
	 * <p>Method retrieves the list of valid spots from {@link #getValidSpots()}
	 * and loops over the list to determine if the user inputed coordinate is
	 * within the list of valid spots. Method also works to notify when the
	 * user has not available spots to place a piece.</p>
	 * 
	 * @author Daniel Shapiro
	 * @param row An integer that represents the row of the board
	 * @param col An integer that represents the column of the board
	 * @return A boolean, true if the user inputed coordinate is within the list
	 * of valid spots and false if it is not.
	 */
	public boolean isSpotValid(int row, int col) {
		
		// Retrieve the list of valid spots
		ArrayList<int[]> validSpotList = this.getValidSpots();
		
		// Put spots into coordinate pairs
		int[] coordPair = new int[2];
		coordPair[0] = row; coordPair[1] = col;
		
		// Loop over the list of valid spots
		for (int i = 0; i < validSpotList.size(); ++i) {
			
			int[] currCoor = validSpotList.get(i);
			
			// If the current pair is the same as user's 
			if ((currCoor[0] == coordPair[0]) && (currCoor[1] == coordPair[1])){
				return true;
			}
		}
		return false;
	}
}