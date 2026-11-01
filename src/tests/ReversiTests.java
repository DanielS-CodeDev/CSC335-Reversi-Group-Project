package tests;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.io.IOException;

import org.junit.Test;

import model.ReversiBoard;

public class ReversiTests {
	@Test
	public void test_ReversiBoard_normalCase() {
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
}
