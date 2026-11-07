/*
 * File: ReversiTests.java
 * Author: Kevin Arguelles, Daniel Shapiro
 */
package tests;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.fail;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import org.junit.Test;

import model.ReversiBoard;
import model.ReversiModel;
import model.ReversiModel.Piece;

/**
 * Provides 100% branch coverage for the ReversiBoard, ReversiModel, and
 * ReversiController.
 * 
 * @author Kevin Arguelles
 * @author Daniel Shapiro
 */
public class ReversiTests {
	/**
	 * Tests the normal cases for usage of the ReversiBoard.
	 * 
	 * @author Kevin Arguelles
	 */
	@Test
	public void test_ReversiBoard_normalCases() {
		ReversiBoard board = new ReversiBoard();
		// Test turn switching
		assertEquals(true, board.isHumanTurn());
		board.nextPlayer();
		assertEquals(false, board.isHumanTurn());
		board.nextPlayer();
		assertEquals(true, board.isHumanTurn());
		// Test boundary checks
		assertEquals(false, board.isOutOfBounds(0, 0));
		assertEquals(false, board.isOutOfBounds(3, 5));
		assertEquals(false, board.isOutOfBounds(7, 7));
		assertEquals(true, board.isOutOfBounds(8, 0));
		assertEquals(true, board.isOutOfBounds(-1, 0));
		assertEquals(true, board.isOutOfBounds(7, 8));
		assertEquals(true, board.isOutOfBounds(7, -2));
		// Test piece setting and getting
		board.setPiece('B', 0, 0);
		board.setPiece('W', 0, 0);
		board.setPiece('B', 0, 0); // Flipping a piece back
		board.setPiece('W', 5, 2);
		board.setPiece('B', 7, 7);
		board.setPiece('W', 3, 6);
		assertEquals('B', board.pieceAt(0, 0));
		assertEquals('B', board.pieceAt(7, 7));
		assertEquals('W', board.pieceAt(5, 2));
		assertEquals('W', board.pieceAt(3, 6));
		assertEquals(' ', board.pieceAt(1, 0));
		assertEquals(' ', board.pieceAt(1, 4));
		assertEquals(' ', board.pieceAt(4, 6));
	}
	/**
	 * Tests the load/save functionality of the ReversiBoard.
	 * 
	 * @author Kevin Arguelles
	 * @throws IOException should not be raised under normal conditions.
	 * Expected to be handled by program using the board.
	 * @throws ClassNotFoundException should not be raised under normal
	 * conditions. Expected to be handled by program using the board.
	 */
	@Test
	public void test_ReversiBoard_serializable()
			throws IOException, ClassNotFoundException {
		ReversiBoard board = new ReversiBoard();
		board.setPiece('W', 0, 0);
		board.setPiece('B', 2, 5);
		board.setPiece('W', 7, 2);
		board.setPiece('B', 6, 4);
		board.save();
		// Discard the board and attempt the load the previously saved state
		board = new ReversiBoard();
		boolean loaded = board.load();
		assertEquals(true, loaded);
		assertEquals('W', board.pieceAt(0, 0));
		assertEquals('W', board.pieceAt(7, 2));
		assertEquals('B', board.pieceAt(2, 5));
		assertEquals('B', board.pieceAt(6, 4));
		// Attempt to load file after deleted and check the return value
		File saveFile = new File("save_game.dat");
		if (saveFile.exists()) { // Should exist
			saveFile.delete();
		}
		loaded = board.load();
		assertEquals(false, loaded);
	}
	/**
	 * Tests the error cases of the ReversiBoard that raise unchecked
	 * exceptions.
	 * 
	 * @author Kevin Arguelles
	 */
	@Test
	public void test_ReversiBoard_errorCases() {
		ReversiBoard board = new ReversiBoard();
		// All setPiece exceptions
		assertThrows(IndexOutOfBoundsException.class, () -> {
			board.setPiece('W', 1, 8);
		});
		assertThrows(IllegalStateException.class, () -> {
			board.setPiece('q', 1, 1);
		});
		board.setPiece('W', 1, 7);
		assertThrows(IllegalStateException.class, () -> {
			board.setPiece(' ', 1, 7);
		});
		// pieceAt exception
		assertThrows(IndexOutOfBoundsException.class, () -> {
			board.pieceAt(5, -1);
		});
	}
	/**
	 * Tests all the piece placement and checking functionality for the 
	 * ReversiModel.
	 * 
	 * @author Kevin Arguelles
	 * @throws IOException should not be raised under normal cases.
	 * Expected to be handled by program using the board.
	 * @throws ClassNotFoundException should not be raised under normal
	 * conditions. Expected to be handled by program using the board.
	 */
	@Test
	public void tests_ReversiModel_normalCases1() throws
			ClassNotFoundException, IOException {
		File saveFile = new File("save_game.dat");
		if (saveFile.exists()) {
			saveFile.delete();
		}
		ReversiModel model = new ReversiModel();
		model.setUpBoard();
		// Check initial state of the model
		assertEquals(Piece.WHITE, model.pieceAt(3, 3));
		assertEquals(Piece.BLACK, model.pieceAt(3, 4));
		assertEquals(Piece.BLACK, model.pieceAt(4, 3));
		assertEquals(Piece.WHITE, model.pieceAt(4, 4));
		assertEquals(Piece.EMPTY, model.pieceAt(0, 0));
		assertEquals(Piece.EMPTY, model.pieceAt(7, 7));
		// The score should start off 2-2
		assertEquals(2, model.getPlayerScore());
		assertEquals(2, model.getComputerScore());
		// Look at the valid spots from the initial board
		ArrayList<int[]> expectedValidSpots = new ArrayList<>();
		expectedValidSpots.add(new int[]{2, 4});
		expectedValidSpots.add(new int[]{3, 5});
		expectedValidSpots.add(new int[]{4, 2});
		expectedValidSpots.add(new int[]{5, 3});
		ArrayList<int[]> validSpots = model.getValidSpots();
		if (validSpots.size() != 4) {
			fail("There should only be 4 valid starting moves in the Reversi "
					+ "game.");
		}
		for (int[] expected : expectedValidSpots) {
			boolean validSpotFound = false;
			for (int[] spot : validSpots) {
				if (expected[0] == spot[0] && expected[1] == spot[1]) {
					validSpotFound = true;
					break;
				}
			}
			if (!validSpotFound) {
				fail("Some of all of the spots from getValidSpots() are not "
						+ "valid.");
			}
		}
		// Run the same test for the opposite player as a sanity check
		model.nextPlayer();
		expectedValidSpots = new ArrayList<>();
		expectedValidSpots.add(new int[]{2, 3});
		expectedValidSpots.add(new int[]{4, 5});
		expectedValidSpots.add(new int[]{3, 2});
		expectedValidSpots.add(new int[]{5, 4});
		validSpots = model.getValidSpots();
		if (validSpots.size() != 4) {
			fail("There should only be 4 valid starting moves in the Reversi "
					+ "game.");
		}
		for (int[] expected : expectedValidSpots) {
			boolean validSpotFound = false;
			for (int[] spot : validSpots) {
				if (expected[0] == spot[0] && expected[1] == spot[1]) {
					validSpotFound = true;
					break;
				}
			}
			if (!validSpotFound) {
				fail("Some of all of the spots from getValidSpots() are not "
						+ "valid.");
			}
		}
		// Check the the placePiece logic for two moves
		model.nextPlayer();
		model.placePiece(2, 4);
		assertEquals(Piece.WHITE, model.pieceAt(2, 4));
		assertEquals(Piece.WHITE, model.pieceAt(3, 3));
		assertEquals(Piece.WHITE, model.pieceAt(3, 4));
		assertEquals(Piece.BLACK, model.pieceAt(4, 3));
		assertEquals(Piece.WHITE, model.pieceAt(4, 4));
		model.nextPlayer();
		model.placePiece(2, 3);
		assertEquals(Piece.BLACK, model.pieceAt(2, 3));
		assertEquals(Piece.BLACK, model.pieceAt(3, 3));
		assertEquals(Piece.BLACK, model.pieceAt(4, 3));
		assertEquals(Piece.WHITE, model.pieceAt(2, 4));
		assertEquals(Piece.WHITE, model.pieceAt(3, 4));
		assertEquals(Piece.WHITE, model.pieceAt(4, 4));
		model.nextPlayer();
		// Check that the updated score matches the first two moves made
		assertEquals(3, model.getPlayerScore());
		assertEquals(3, model.getComputerScore());
		// Test invalid placement for out of bounds to check for crash only
		model.placePiece(-1, 1);
		model.nextPlayer();
		// Tests if checking an index on the edge will crash getValidSpot
		model.setPiece(Piece.BLACK, 0, 0); 
		validSpots = model.getValidSpots();
	}
	/**
	 * Tests the game win and tie logic with normal cases using the
	 * ReversiModel.
	 * 
	 * @author Kevin Arguelles
	 * @throws IOException should not be raised under normal cases.
	 * Expected to be handled by program using the board.
	 * @throws ClassNotFoundException should not be raised under normal
	 * conditions. Expected to be handled by program using the board.
	 */
	@Test
	public void tests_ReversiModel_normalCases2() throws
			ClassNotFoundException, IOException {
		File saveFile = new File("save_game.dat");
		if (saveFile.exists()) {
			saveFile.delete();
		}
		ReversiModel model = new ReversiModel();
		model.setUpBoard();
		assertEquals(false, model.isGameOver());
		// Create a scenario where black (computer) has no more moves
		for (int i = 1; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				if (model.pieceAt(i, j) == Piece.EMPTY)
					model.setPiece(Piece.WHITE, i, j);
			}
		}
		for (int j = 2; j < 8; j++) {
			model.setPiece(Piece.WHITE, 0, j);
		}
		assertEquals(false, model.isGameOver());
		model.setPiece(Piece.BLACK, 0, 1);
		model.placePiece(0, 0);
		assertEquals(true, model.isGameOver());
		assertEquals(false, model.isTie());
		
		model = new ReversiModel();
		model.setUpBoard();
		assertEquals(false, model.isGameOver());
		// Create a scenario where white (player) has no more moves
		for (int i = 1; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				if (model.pieceAt(i, j) == Piece.EMPTY)
					model.setPiece(Piece.BLACK, i, j);
			}
		}
		for (int j = 2; j < 8; j++) {
			model.setPiece(Piece.BLACK, 0, j);
		}
		assertEquals(false, model.isGameOver());
		model.setPiece(Piece.WHITE, 0, 1);
		model.nextPlayer();
		model.placePiece(0, 0);
		assertEquals(true, model.isGameOver());
		assertEquals(false, model.isTie());
		// Create a scenario where the pieces are equal (tie game)
		model = new ReversiModel();
		model.setUpBoard();
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 8; j++) {
				model.setPiece(Piece.WHITE, i, j);
			}
		}
		for (int j = 0; j < 2; j++) {
			model.setPiece(Piece.WHITE, 3, j);
			model.setPiece(Piece.WHITE, 4, j);
		}
		for (int i = 5; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				model.setPiece(Piece.BLACK, i, j);
			}
		}
		for (int j = 5; j < 7; j++) {
			model.setPiece(Piece.BLACK, 3, j);
			model.setPiece(Piece.BLACK, 4, j);
		}
		assertEquals(true, model.isTie());
	}
	
	/**
	 * Tests the logic for finding the best computer move on given (computer)
	 * turns.
	 * 
	 * @throws IOException should not be raised under normal cases.
	 * Expected to be handled by program using the board.
	 * @throws ClassNotFoundException should not be raised under normal
	 * conditions. Expected to be handled by program using the board.
	 */
	@Test
	public void tests_ReversiModel_getBestComputerMove()
			throws ClassNotFoundException, IOException {
		File saveFile = new File("save_game.dat");
		if (saveFile.exists()) {
			saveFile.delete();
		}
		ReversiModel model = new ReversiModel();
		model.setUpBoard();
		// Ensure you can't call getBestComputerMove() at the wrong time
		assertThrows(IllegalStateException.class, () -> {
			model.getBestComputerMove();
		});
		// Have the player make a move
		model.placePiece(2, 4);
		model.nextPlayer();
		Random random = new Random();
		random.setSeed(3);
		// Test for coverage (no seed)
		int[] computerMove = model.getBestComputerMove();
		assertNotEquals(null, computerMove);
		// Test with seed (first computer move)
		computerMove = model.getBestComputerMove(random);
		assertEquals(4, computerMove[0]);
		assertEquals(5, computerMove[1]);
		model.placePiece(computerMove[0], computerMove[1]);
		model.nextPlayer();
		// Have the player make a move
		model.placePiece(5, 4);
		model.nextPlayer();
		// Second computer move
		computerMove = model.getBestComputerMove(random);
		assertEquals(2, computerMove[0]);
		assertEquals(3, computerMove[1]);
		model.placePiece(computerMove[0], computerMove[1]);
		model.nextPlayer();
		// Have the player make a move
		model.placePiece(4, 6);
		model.nextPlayer();
		// Third computer move
		computerMove = model.getBestComputerMove(random);
		model.placePiece(computerMove[0], computerMove[1]);
		assertEquals(4, computerMove[0]);
		assertEquals(7, computerMove[1]);
		model.nextPlayer();
	}
	
	/**
	 * Tests save/load functionality of the ReversiModel
	 * 
	 * @author Kevin Arguelles
	 * @throws IOException should not be raised under normal cases.
	 * Expected to be handled by program using the board.
	 * @throws ClassNotFoundException should not be raised under normal
	 * conditions. Expected to be handled by program using the board.
	 */
	@Test
	public void tests_ReversiModel_savingAndLoading()
			throws ClassNotFoundException, IOException {
		File saveFile = new File("save_game.dat");
		if (saveFile.exists()) {
			saveFile.delete();
		}
		// Simulate a full turn for each player
		ReversiModel model = new ReversiModel();
		model.setUpBoard();
		model.deleteSaveIfExists(); // Test if deleting nothing crashes
		ArrayList<int[]> validMoves = model.getValidSpots();
		model.placePiece(validMoves.get(0)[0], validMoves.get(0)[1]);
		model.nextPlayer();
		validMoves = model.getValidSpots();
		model.placePiece(validMoves.get(0)[0], validMoves.get(0)[1]);
		// Attempt a save and a load
		model.save();
		model = new ReversiModel();
		model.setUpBoard();
		/*
		 *  Check that the board at least restored one piece the board
		 *  restoration was already tested more extensively
		 */
		assertEquals(Piece.WHITE, model.pieceAt(2, 4));
		
		// Delete the save data is load a new model to test if it worked
		model.deleteSaveIfExists(); 
		model = new ReversiModel();
		assertEquals(Piece.EMPTY, model.pieceAt(2, 4));
	}

	/**
	 * Tests the {@link model.ReversiModel#isSpotValid(row, col)} method.
	 * 
	 * <p>Tests when spots are valid or not for both the computer and the
	 * human user. The coordinates are 0 indexed.</p>
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException should not be raised under normal cases.
	 * Expected to be handled by program using the board.
	 * @throws ClassNotFoundException should not be raised under normal
	 * conditions. Expected to be handled by program using the board.
	 */
	@Test
	public void tests_ReversiModel_isSpotValid()
								throws ClassNotFoundException, IOException {
		
		File saveFile = new File("save_game.dat");
		if (saveFile.exists()) {
			saveFile.delete();
		}
		
		ReversiModel model = new ReversiModel();
		model.setUpBoard();
		
		// -- Test human spot if valid or not --
		
		// Test when the spot itself is valid
		assertEquals(true, model.isSpotValid(3, 5));
		
		// Test when the spot is not valid for a human
		assertEquals(false, model.isSpotValid(3, 4));
		
		// Perform human player move AND place piece at (2, 4)
		ArrayList<int[]> validMoves = model.getValidSpots();
		model.placePiece(validMoves.get(0)[0], validMoves.get(0)[1]);
		model.nextPlayer();
		
		//  -- Check that the computer is valid or not -- 
		
		// Test when the computer's spot is a valid next move
		assertEquals(true, model.isSpotValid(2, 3));
		
		// Test when the computer's spot is on top of human's turn
		assertEquals(false, model.isSpotValid(2, 4));
		
		// Test when the computer's spot is empty space and not valid move
		assertEquals(false, model.isSpotValid(2, 2));
		
		// Place piece for the computer at (2, 3)
		validMoves = model.getValidSpots();		
		model.placePiece(validMoves.get(0)[0], validMoves.get(0)[1]);
		model.nextPlayer();
		
		// -- Back to human turn -- 
		
		// Test when the spot itself is valid
		assertEquals(true, model.isSpotValid(2, 2));
		
		// Test when the spot itself is valid
		assertEquals(true, model.isSpotValid(4, 2));
				
		// Test when the spot is not valid for a human, place at computer spot
		assertEquals(false, model.isSpotValid(2, 3));
	}
	
	/**
	 * Tests the {@link model.ReversiModel#didHumanWin()} method.
	 * 
	 * <p>Tests when the human and computer have the same number of pieces,
	 * human has one more than computer and the computer has one more than the
	 * human.</p>
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException should not be raised under normal cases.
	 * Expected to be handled by program using the board.
	 * @throws ClassNotFoundException should not be raised under normal
	 * conditions. Expected to be handled by program using the board.
	 */
	@Test
	public void test_ReverseModel_didHumanWin()
								throws ClassNotFoundException, IOException {
		
		File saveFile = new File("save_game.dat");
		if (saveFile.exists()) {
			saveFile.delete();
		}
		
		ReversiModel model = new ReversiModel();
		model.setUpBoard();
		
		// Check the players pieces counts are the same
		assertEquals(false, model.didHumanWin());
		
		// Perform human player move AND place piece at (2, 4)
		ArrayList<int[]> validMoves = model.getValidSpots();
		model.placePiece(validMoves.get(0)[0], validMoves.get(0)[1]);
		model.nextPlayer();
		
		// Check the when human player how one more piece than the computer
		assertEquals(true, model.didHumanWin());
		
		// Have the computer place two more pieces so it has one more than human
		validMoves = model.getValidSpots();		
		model.placePiece(validMoves.get(0)[0], validMoves.get(0)[1]);
		
		validMoves = model.getValidSpots();		
		model.placePiece(validMoves.get(0)[0], validMoves.get(0)[1]);
		
		// Check when the computer has one more piece than the human
		assertEquals(false, model.didHumanWin());
	}
	
	/**
	 * Tests the {@link model.ReversiModel#getComputerTurn()} method by checking
	 * to make sure the score is 3 after a human and computer turn.
	 * 
	 * <p>The score is 3 since there is one piece left after the beginning of
	 * the game for the computer and one human flipped piece and the new piece
	 * added.</p>
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException should not be raised under normal cases.
	 * Expected to be handled by program using the board.
	 * @throws ClassNotFoundException should not be raised under normal
	 * conditions. Expected to be handled by program using the board.
	 */
	
	@Test
	public void test_ReverseModel_runComputerTurn() 
							throws ClassNotFoundException, IOException {
		
		File saveFile = new File("save_game.dat");
		if (saveFile.exists()) {
			saveFile.delete();
		}
		
		ReversiModel model = new ReversiModel();
		model.setUpBoard();
		
		// Perform human player move AND place piece at (2, 4)
		ArrayList<int[]> validMoves = model.getValidSpots();
		model.placePiece(validMoves.get(0)[0], validMoves.get(0)[1]);
		model.nextPlayer();
		
		model.runComputerTurn(); // Run computer turn
		
		assertEquals(3, model.getComputerScore());
		
	}
}