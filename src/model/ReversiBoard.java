/*
 * File: ReversiBoard.java
 * Author: Kevin Arguelles
 */
package model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 * Represents the game state of a Reversi board. The pieces on the board and
 * the current player turn are stored in the board. Also provides functionality
 * to load and save from a file save_game.dat.
 * 
 * @author Kevin Arguelles
 */
public class ReversiBoard implements Serializable {	
	private static final long serialVersionUID = 1L;
	private char[][] grid;
	private boolean isHumanTurn;
		
	/**
	 * Initializes the the 8x8 board.
	 * 
	 * @author Kevin Arguelles
	 */
	public ReversiBoard() {
		grid = new char[8][8];
		for (int i = 0; i < 8; i++) {
			grid[i] = new char[8];
			for (int j = 0; j < 8; j++) {
				grid[i][j] = ' ';
			}
 		}
		isHumanTurn = true;
	}
	
	/**
	 * Moves the game to the next player.
	 * 
	 * @author Kevin Arguelles
	 */
	public void nextPlayer() {
		isHumanTurn = !isHumanTurn;
	}
	
	/**
	 * Returns true if the game is currently on the human turn and false
	 * otherwise.
	 * 
	 * @author Kevin Arguelles
	 * @return true if the game is on the human turn
	 */
	public boolean isHumanTurn() {
		return isHumanTurn;
	}
	
	/**
	 * Returns true if the position (i, j) on the board is out of bounds and
	 * false otherwise.
	 * 
	 * @author Kevin Arguelles
	 * @param i the row index
	 * @param j the column index
	 * @return true if the position (i, j) on the board is out of bounds 
	 */
	public boolean isOutOfBounds(int i, int j) {
		return i > 7 || i < 0 || j > 7 || j < 0;
	}
	
	/**
	 * Sets the piece at i, j to the character piece on the board.
	 * 
	 * @author Kevin Arguelles
	 * @param i the row index
	 * @param j the column index
	 * @throws IndexOutOfBoundsException if the index (i, j) is out of the
	 * bounds of 8x8 ReversiBoard.
	 * @throws IllegalStateException if attempting to remove a piece from the
	 * board by overriding it with a ' ' character.
	 */
	public void setPiece(char piece, int i, int j) {
		if (piece != ' ' && piece != 'W' && piece != 'B') {
			throw new IllegalStateException("The piece at any position on the"
					+ " grid can only be the characters W, B, or a ' ' "
					+ "(space).");
		}
		if (isOutOfBounds(i, j))
			throw new IndexOutOfBoundsException("Invalid board position at: (" +
					i + ", " + j + ")");
		if (grid[i][j] != ' ' && piece == ' ')
			throw new IllegalStateException("Removing a piece from the "
					+ "ReversiBoard is not allowed by the game.");
		grid[i][j] = piece;
	}
	
	/**
	 * Returns the character representing the piece on the board at  position (
	 * i, j).
	 * 
	 * @author Kevin Arguelles
	 * @param i the row index
	 * @param j the column index
	 * @return the character representing the piece
	 * @throws IndexOutOfBoundsException if the index (i, j) is out of the
	 * bounds of 8x8 ReversiBoard.
	 */
	public char pieceAt(int i, int j) {
		if (isOutOfBounds(i, j))
			throw new IndexOutOfBoundsException("Invalid board position at: (" +
					i + ", " + j + ")");
		return grid[i][j];
	}
	
	/**
	 * Loads the board from the file save_game.dat and returns true if the load
	 * succeeds. If the file doesn't exist, false is returned. If the load
	 * fails, a stack trace will be printed and false is returned.
	 * 
	 * @author Kevin Arguelles
	 * @throws IOException raised if a file doesn't exist after the constructor
	 * determines it exists or some other unknown IO issue.
	 * @throws ClassNotFoundException should not be raised under normal
	 * circumstances
	 */
	public boolean load() throws ClassNotFoundException, IOException {
		File file = new File("save_game.dat");
		if (!file.exists())
			return false;
		
		FileInputStream loadFile = new FileInputStream(file);
		ObjectInputStream in = new ObjectInputStream(loadFile);
		ReversiBoard board = (ReversiBoard) in.readObject();
		in.close();
		grid = board.grid;
		isHumanTurn = board.isHumanTurn;
		return true;
	}
	
	/**
	 * Saves the board from the file save_game.dat. If the save fails a stack
	 * trace will be printed and nothing will happen.
	 * 
	 * @author Kevin Arguelles
	 * @throws IOException if there is an issue saving the game state
	 */
	public void save() throws IOException{
		FileOutputStream file = new FileOutputStream("save_game.dat");
		ObjectOutputStream out = new ObjectOutputStream(file);
		out.writeObject(this);
		out.close();
	}
}