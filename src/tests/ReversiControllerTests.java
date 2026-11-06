package tests;

import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import controller.ReversiController;

class ReversiControllerTests {
	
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
	void test1() throws IOException, ClassNotFoundException {
		
		ReversiController controller = new ReversiController();
		assertEquals(true, controller.isHumanTurn());
	}
	
	// TODO: Still need to test when its false
	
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
	void test2() throws IOException, ClassNotFoundException {
		
		ReversiController controller = new ReversiController();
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
	void test2_1() throws IOException, ClassNotFoundException {
		
		ReversiController controller = new ReversiController();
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
	void test3() throws IOException, ClassNotFoundException {
		ReversiController controller = new ReversiController();
		assertEquals(false, controller.isGameOver());
	}
	
	// TODO: Add a test case when the game is over
	
	
	/**
	 * Test Case 4: Tests the {@link controller.ReversiController#isTie()}
	 * method when the game is not at a tie.
	 * 
	 * @author Daniel Shapiro
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	void test4() throws IOException, ClassNotFoundException {
		ReversiController controller = new ReversiController();
		assertEquals(false, controller.isTie());							// Fixing the logic of model
	}
	
	// TODO: Test when the game is at a tie

}
