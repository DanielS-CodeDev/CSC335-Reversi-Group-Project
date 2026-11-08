package tests;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import org.junit.jupiter.api.Test;
import controller.ReversiController;
import model.ReversiModel;

/**
 * Class is the test suite for testing the {@link ReversiController} class.
 * It tests for both cases when methods have true and false values. Test
 * suite has 100% code coverage for the {@link ReversiController} class.
 * 
 * <p>Each test case starts with
 * {@link controller.ReversiController#deleteSavedBoard()} to ensure the board
 * is fresh with no saved data. Then the
 * {@link controller.ReversiController#setUpBoard()} is called to set up the
 * board.</p>
 * 
 *  @author Daniel Shapiro
 *  @version 2.0
 */
public class ReversiControllerTests {
	
	/**
	 * Test Case 1: Tests the {@link controller.ReversiController#isHumanTurn()}
	 * method when it is actually the humans turn.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test1() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		assertEquals(true, controller.isHumanTurn());
	}
	
	/**
	 * Test Case 1.1: Tests the
	 * {@link controller.ReversiController#isHumanTurn()} method when it is not
	 * the human's turn.
	 * 
	 * <p>This method also uses the
	 * {@link controller.ReversiController#nextPlayer()} method so this test
	 * case also covers the testing of that method when switching from human to
	 * computer.</p>
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test1_1() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		
		// Ensures that it is the human turn
		assertEquals(true, controller.isHumanTurn());
		
		// Switch to next player (computer)
		controller.nextPlayer();
		
		// Check to make sure that it is not the human's turn
		assertEquals(false, controller.isHumanTurn());
	}
	
	/**
	 * Test Case 2: Tests when the 
	 * {@link controller.ReversiController#humanTurn(row, col)} method using
	 * a valid spot (2,4) which is 0 indexed.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test2() throws IOException, ClassNotFoundException {
		
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		assertEquals(true, controller.humanTurn(2, 4));
	}
	
	/**
	 * Test Case 2.1: Tests when the 
	 * {@link controller.ReversiController#humanTurn(row, col)} method using
	 * an invalid spot (3,5) which is 0 indexed.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test2_1() throws IOException, ClassNotFoundException {
		
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		assertEquals(false, controller.humanTurn(3, 2));
	}
	
	/**
	 * Test Case 3: Tests the {@link controller.ReversiController#isGameOver()}
	 * method when the game is not over yet.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test3() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		assertEquals(false, controller.isGameOver());
	}
	
	/**
	 * Test Case 3.1: Tests the
	 * {@link controller.ReversiController#isGameOver()} method when the game is
	 * over yet.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test3_1() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		
		// Perform the human turn twice in a row to flip all black pieces
		controller.humanTurn(2, 4);
		controller.humanTurn(4, 2);

		controller.nextPlayer(); // switch to computer turn
		
		assertEquals(true, controller.isGameOver());
	}

	/**
	 * Test Case 4: Tests the {@link controller.ReversiController#isTie()}
	 * method when the game is a tie.
	 * 
	 * <p>Is a tie since the beginning of the game both players have the same
	 * number of pieces.</p>
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test4() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		assertEquals(true, controller.isTie());
	}
	
	/**
	 * Test Case 4.1: Tests the {@link controller.ReversiController#isTie()}
	 * method when the game is not a tie.
	 * 
	 * <p>Is not a tie since the human places a piece making the initial tie
	 * count of pieces not the same.</p>
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test4_1() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		
		// Place a human piece
		controller.humanTurn(2, 4);
		assertEquals(false, controller.isTie());
	}

	/**
	 * Test Case 5: Tests the
	 * {@link controller.ReversiController#didHumanWin()} method when the
	 * human did not win the game due to the game not being over.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test5() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		assertEquals(false, controller.didHumanWin());
	}
	
	/**
	 * Test Case 5: Tests the
	 * {@link controller.ReversiController#didHumanWin()} method when the
	 * when the human does win the game by removing all of the computer's
	 * pieces.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test5_1() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		
		// Perform the human turn twice in a row to flip all black pieces
		controller.humanTurn(2, 4);
		controller.humanTurn(4, 2);

		controller.nextPlayer(); // switch to computer turn
		
		assertEquals(true, controller.didHumanWin());
	}
	
	/**
	 * Test Case 6: Tests the
	 * {@link controller.ReversiController#getHumanScore()} method when the
	 * current human score is 2 when no pieces have been placed.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test6() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		assertEquals(2, controller.getHumanScore());
	}
	
	/**
	 * Test Case 6.1: Tests the
	 * {@link controller.ReversiController#getHumanScore()} method when the
	 * current human score is 4 when one piece has been placed.
	 * 
	 * <p>The score is 4 since the first 2 pieces at the start of the game, one
	 * flipped computer piece and the new piece added by the human player.</p>
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test6_1() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		
		controller.humanTurn(2, 4); // place piece at (2,4) 0 indexed
		assertEquals(4, controller.getHumanScore());
	}
	
	/**
	 * Test Case 7: Tests the
	 * {@link controller.ReversiController#getComputerScore()} method when the
	 * current computer score is 2 when no pieces have been placed.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test7() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		assertEquals(2, controller.getComputerScore());
	}
	
	/**
	 * Test Case 7.1: Tests the
	 * {@link controller.ReversiController#getComputerScore()} method when the
	 * current computer score is 3 when one piece has been placed.
	 * 
	 * <p>The score is 3 since there is one piece left after the beginning of
	 * the game for the computer and one human flipped piece and the new piece
	 * added.</p>
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test7_1() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		
		// Perform the human turn
		controller.humanTurn(2, 4); // place piece at (2,4) 0 indexed
		controller.nextPlayer();
		
		controller.computerTurn(); // perform the computer's turn
		assertEquals(3, controller.getComputerScore());
	}
	
	/**
	 * Test Case 8: Tests the
	 * {@link controller.ReversiController#computerTurn()} method when the
	 * computer does not have any options to place a piece.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test8() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		
		// Perform the human turn twice in a row to flip all black pieces
		controller.humanTurn(2, 4);
		controller.humanTurn(4, 2);

		controller.nextPlayer(); // switch to computer turn
		
		assertEquals(false, controller.computerTurn());
	}
	
	/**
	 * Test Case 8.1: Tests the
	 * {@link controller.ReversiController#computerTurn()} method when the
	 * computer does have an options to place a piece.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test8_1() throws IOException, ClassNotFoundException {
		ReversiModel model = new ReversiModel();
		ReversiController controller = new ReversiController(model);
		controller.deleteSavedBoard(); // delete last save if there is one
		controller.setUpBoard(); // Add the pieces to the board
		
		controller.humanTurn(2, 4);
		controller.nextPlayer(); // switch to computer turn
		
		assertEquals(true, controller.computerTurn());
	}
	
	/**
	 * Test Case 9: Tests the {@link controller.ReversiController#saveBoard()}
	 * method.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	public void test9() throws IOException, ClassNotFoundException {
		ReversiModel model1 = new ReversiModel();
		ReversiController controller1 = new ReversiController(model1);
		controller1.deleteSavedBoard(); // delete last save if there is one
		controller1.setUpBoard(); // Add the pieces to the board
		
		// Perform a turn
		controller1.humanTurn(2, 4);
		controller1.nextPlayer(); // switch to computer turn
		
		controller1.saveBoard(); // Save the board
		
		// Create a new instance
		ReversiModel model2 = new ReversiModel();
		ReversiController controller2 = new ReversiController(model2);
		controller2.setUpBoard(); // Add the pieces to the board
		
		assertEquals(4, controller2.getHumanScore());
		controller2.deleteSavedBoard(); // delete last save if there is one
	}
}