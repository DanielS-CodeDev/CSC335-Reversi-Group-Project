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
	 * @throws IOException Exception from Model that View needs to handle
	 * @throws ClassNotFoundException Exception from Model that View needs to
	 * handle
	 */
	@Test
	void test1() throws IOException, ClassNotFoundException {
		
		ReversiController controller = new ReversiController();
		assertEquals(true, controller.isHumanTurn());
	}
	
	// Still need to test when its false
	
	
	@Test
	void test2() throws IOException, ClassNotFoundException {
		
		ReversiController controller = new ReversiController();
		assertEquals(true, controller.humanTurn(3, 5));
	}

}
