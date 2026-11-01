/*
 * File: ReversiModel.java
 * Author Kevin Arguelles
 */
package model;

import java.io.File;
import java.util.ArrayList;

/**
 * Represents the model of the Reversi game using the MVC architecture. Provides
 * a board that can track the game state, simulate captures, and the ability to
 * save and load the state of the game. Loading happens automatically when a
 * model is created if the file save_game.dat exists, otherwise a new game of
 * Reversi is created
 */
public class ReversiModel {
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
	public static final int[][] GRID_DIRECTIONS = new int[][] {{-1, 1}, 
		{0, 1}, {1, 1}, {1, 0}, {1, -1}, {0, -1}, {-1, -1}, {-1, 0}};
		
	/**
	 * Initializes the model by setting up the ReversiBoard.
	 * 
	 * @author Kevin Arguelles
	 */
	public ReversiModel() {
		board = new ReversiBoard();
		boolean noPreviousSave = !board.load();
		if (noPreviousSave) {
			setPiece(Piece.WHITE, 3, 3);
			setPiece(Piece.BLACK, 3, 4);
			setPiece(Piece.BLACK, 4, 3);
			setPiece(Piece.WHITE, 4, 4);
		}
	}
	
	/**
	 * Saves the current state of the board to a file called save_game.dat to
	 * the relative directory the program is running 
	 * 
	 * @author Kevin Arguelles
	 */
	public void save() {
		board.save();
	}
	
	/**
	 * Deletes existing save data of the Reversi board if it exists.
	 * 
	 * @author Kevin Arguelles
	 */
	public void deleteSaveDataIfExists() {
		File saveFile = new File("save_game.dat");
		if (saveFile.exists()) {
			saveFile.delete();
		}
	}
	
	/**
	 * Sets the piece at i, j to the character piece on the board.
	 * 
	 * @author Kevin Arguelles
	 * @param piece the piece to set position (i, j) to
	 * @param i the row index
	 * @param j the column index
	 * 
	 */
	public void setPiece(Piece piece, int i, int j) {
		board.setPiece(piece.getValue(), i, j);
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
	 * Returns true if position (i, j) is a next to a piece placed
	 * on the board and false otherwise. Any position on the board that is
	 * not empty is not considered a bordering spot and this method will return
	 * false.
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
	 * Places a piece at the specified row and column and makes all the captures
	 * resulting from the move. Assumes the move is valid by checking the valid
	 * moves from getValidSpots().
	 * 
	 * @author Kevin Arguelles
	 * @param row the row index
	 * @param col the column index
	 */
	public void placePiece(int row, int col) {
		Piece playerPiece = isHumanTurn() ? Piece.WHITE : Piece.BLACK;
		Piece enemyPiece = isHumanTurn() ? Piece.BLACK : Piece.WHITE;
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
				System.out.println(i+ " "+j);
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
	 * Returning the winning player Piece color.
	 * 
	 * @return the winning player
	 */
	public Piece winner() {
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
		if (player1Pieces > player2Pieces) {
			return Piece.WHITE;
		} else if (player2Pieces > player1Pieces) {
			return Piece.BLACK;
		} else {
			throw new IllegalStateException("Expected seperate check for tie. "
					+ "Please handle ties with isTie().");
		}
	}
	public static void main() {
		ReversiModel rm = new ReversiModel();
		for (int i = 0; i < 4; i++) {
			for (int j = 0; j < 8; j++) {
				rm.setPiece(Piece.BLACK,i,j);
				rm.setPiece(Piece.WHITE,i+4,j);
			}
		}
		
		rm.setPiece(Piece.BLACK, 6, 6);
		rm.printGrid();
		if (rm.isTie()) {
			
		} else {
			System.out.println(rm.winner().name());
		}
	}
	/**
	 * Prints the text version of the Reversi board
	 * 
	 * @author Kevin Arguelles
	 */
	public void printGrid() {
		ArrayList<int[]> spots = getValidSpots();
		System.out.println("  0 1 2 3 4 5 6 7");
		for (int i = 0; i < 8; i++) {
			System.out.print(i + " ");
			for (int j = 0; j < 8; j++) {
				boolean validSpot = false;
				
				for (int[] spot : spots) {
					if (spot[0] == i && spot[1] == j) {
						validSpot = true;
					}
				}
				
				if (validSpot)
					System.out.print("*");
				else
					System.out.print(board.pieceAt(i, j));
				if (j != 7)
					System.out.print(" ");
				else
					System.out.print("\n");
			}
		}
	}
}