/**
 * This is the main class that launches the GUI for the Reversi Game. The
 * Reversi game is a 2 player game. The goal of the game is to have your pieces
 * colors be the most on the board. You will play against a computer. To
 * capture opponent pieces you need to have two of your pieces at each end of a
 * line and in the middle is only opponent pieces that will then be flipped to 
 * your color. If you exit the game early that game will be saved. You can
 * create a new game as well at any time.
 * 
 *  @author Daniel Shapiro
 *  @author Kevin Arguelles
 *  @version 1.0
 */

import javafx.application.Application;
import view.ReversiView;

public class Reversi {
	
	/**
	 * Executes the program launching the Reversi GUI. 
	 * 
	 * @param args A {@code String[]} takes in input from the command line
	 * arguments.
	 */
	public static void main(String[] args) {
		Application.launch(ReversiView.class);
	}
}