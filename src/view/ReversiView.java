package view;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.stage.Stage;
import model.ReversiBoard;
import model.ReversiModel;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Label;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

import java.io.IOException;
import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;

import controller.ReversiController;

/**
 * This program is the GUI of the Reversi game. Contains a 8x8 game grid, a drop
 * down menu to have the option to save the game and also a score display. There
 * are pop up menus for when errors occur or if the user won, lost or tied the
 * game.
 * 
 *  @author Daniel Shapiro
 *  @version 2.0
 */
@SuppressWarnings("deprecation") // Suppresses Observer/ Observable warning
public class ReversiView extends Application implements Observer {
	
	/**
	 * HashMap: Key: String "Row Col", Value: Circle obj.
	 */
	private HashMap<String, Circle> coordCircle = new HashMap<>();
	
	/**
	 * Label for the score of the game: "White: # - Black: #"
	 */
	private Label scoreLabel;
	
	/**
	 * ReversiController, holds an instance of the controller class.
	 */
	private ReversiController controllerObj;
	
	/**
	 * Holds the board that the Reversi Game is played on
	 */
	GridPane gameGrid;
	
	/**
	 * Is the program's Stage. Used when we want a new game
	 */
	private Stage programStage;
	
	
	/**
	 * Creates, setsup and shows the programStage (Reversi GUI).
	 * 
	 * <p>Method creates the Window for the GUI and the main container is a
	 * BorderPane. Method calls the {@code #createBoard()} method to create the
	 * grid that is set to the center of the BorderPane. Calls the
	 * {@link #createMenu()} method to create the menu bar and drop down which
	 * is then set to the top of the BorderPane. Next a label is created and
	 * sets the {@link #scoreLabel} field. Lastly, the event of closing the
	 * window is defined and the {@link onWindowClose()} method is called.
	 * 
	 * @author Daniel Shapiro
	 * @param programStage A Stage object that is being added to.
	 */
	@Override
	public void start(Stage programStage) {
		
		this.programStage = programStage;
		programStage.setTitle("Reversi"); // Set the window title
		programStage.setResizable(false); // Can't resize window
		Scene scene = this.createScene(); // Create the scene
		programStage.setScene(scene); // Set scene to stage
		
		// Set what happends when the window is closed
		programStage.setOnCloseRequest( (event) -> {
			event.consume(); // Consume event so closing does not occur
			onWindowClose(); // Method to handle saving board
			programStage.close(); // Finally close the window
		});
		
		programStage.show(); // Show stage
	}
	
	/**
	 * Create's the Scene object that has the game board, new game dropdown and
	 * the score display.
	 * 
	 * <p>Calls {@link #createController()} to create the controller class.
	 * Creates a {@link BorderPane} to be the main Pane. Next a {@link Scene}
	 * is created. The game 8x8 grid is created by calling the
	 * {@link #createBoard()} method which is set to the center of the
	 * {@link BorderPane}. Next the {@link #setGameBoard()} method is called.
	 * If true is returned then an error occurred loading the board so the 
	 * program exits. If false is returned nothing happens. Next the save menu
	 * is created by calling the {@link #createMenu()} method which is set to
	 * the top of the {@link BorderPane}. Lastly, a Label is created to display
	 * the current scores. The Label is set to the bottom of the
	 * {@link BorderPane}. The {@link #updateScoreLabel} is called to load in
	 * the score. 
	 * 
	 * @author Daniel Shapiro
	 * @return A Scene object that holds the game board, score display and the
	 * new game drop down.
	 */
	private Scene createScene() {
		
		// Create the controller
		this.createController();
		
		// layout with borderpane
		BorderPane borderLayout = new BorderPane();
		
		// Create the scene
		Scene scene = new Scene(borderLayout);
		
		// Call createBoard to create board
		this.gameGrid = this.createBoard();
		
		// Add the board to the center of boarder pane
		borderLayout.setCenter(gameGrid);
		
		// Set up the game board, either fresh or from a save
		if (!this.setGameBoard()) {
			System.exit(1); // If an error occured do not open the game
		}
		
		// Create the menu bar and add to boardlayout
		MenuBar menuBar = this.createMenu();
		borderLayout.setTop(menuBar);
		
		// Create the label for the score and set the field value
		this.scoreLabel = new Label("");
		this.updateScoreLabel();
		borderLayout.setBottom(this.scoreLabel);
		
		return scene;
	}
	
	/**
	 * Instantiates the {@link ReversiModel} class and the
	 * {@link ReversiController} class and sets it as the {@link #controllerObj}
	 * field.
	 * 
	 * <p>Creates the classes and added the current instance of ReversiView
	 * to the observers list for the {@link ReversiModel}.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A boolean, true is no errors occured while setting up the
	 * {@link ReversiController} class. False that an error occured.
	 */
	private void createController() {
		ReversiModel modelObj = new ReversiModel();
		modelObj.addObserver(this); // Add the GUI view as an observer
		this.controllerObj = new ReversiController(modelObj);
	}
	
	/**
	 * Set's up the game board by adding the pieces by calling the
	 * {@link controller.ReversiController#setUpBoard()} method.
	 * 
	 * <p>If an exception occurs while creating the board then the exception is
	 * handled and a pop up is created using the
	 * {@link createPopUp(AlertType, String, String)} method.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A boolean, true is no errors occurred while setting up the the
	 * board. False that an error occurred.
	 */
	private boolean setGameBoard() {
		
		try {
			this.controllerObj.setUpBoard(); // Set up the board/ load it
		}
		
		catch (IOException e1) {
			createPopUp(AlertType.ERROR, "ERROR HAS OCCURED", 
				"I/O Error with the contrsuction of the model.");
			return false;
		}
		
		catch (ClassNotFoundException e2) {
			createPopUp(AlertType.ERROR, "ERROR HAS OCCURED", 
			"Class Not Found Error with the contrsuction of the model.");
			return false;
		}
		return true;
	}
	
	
	
	// -- Update Board --
	
	/**
	 * Update's the pieces on the board.
	 * 
	 * <p>Is called from a class that extends Observable which is the
	 * {@link ReversiModel} class. If arg is not a ReversiBoard then a
	 * {@link #createPopUp(AlertType, String, String)} is created. If the data
	 * that is passed is correct then arg is casted to an ReversiBoard and then 
	 * {@link #updateBoard(ReversiBoard)} is called. Assumes that the arg
	 * ReversiBoard has a valid state of the Reversi game.
	 * 
	 * @author Daniel Shapiro
	 * @auhtor Kevin Arguelles
	 */
	public void update(Observable o, Object arg) {
		
		// Check to see if arg is a List of Characters
		if (arg == null || !(arg instanceof ReversiBoard)) {
			// Create the pop up message
			this.createPopUp(AlertType.ERROR,
					"RECEIVED INCORRECT INPUT FROM OBSERVABLE", 
					"Received improper data for replacement. " +
					"GUI can not update. Restart Game.");
			return;
		}
		
		// Cast arg to Reversiboard, allowed to due to the check above
		ReversiBoard board = (ReversiBoard) arg;
		updateBoard(board);
	}
	
	/**
	 * Changes the colors of the circles on the game board.
	 * 
	 * <p>Uses the board representing the state of the Reversi game to update 
	 * the pieces on the board to the correct color.</p>
	 * 
	 * @author Daniel Shapiro
	 * @author Kevin Arguelles
	 * @param board represents the board for the Reversi game.
	 */
	private void updateBoard(ReversiBoard board) {
		
		// Put the coordinate into a String for the HashMap key
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				String coordStr = i + " " + j;
				
				Circle currPiece = this.coordCircle.get(coordStr);
				char pieceChar = board.pieceAt(i, j);
				
				// Only draw in cells that aren't empty
				if (pieceChar == 'W') {
					currPiece.setFill(Color.WHITE);
				} else if (pieceChar == 'B') {
					currPiece.setFill(Color.BLACK);
				}

			}
		}
	}

	
	// -- Create Game Board -- 
	
	/**
	 * Creates an 8 x 8 GridPane and each cell is 44 x 44 pixels that contains
	 * a StackPane in each cell that holds a transparent Circle object.
	 * 
	 * <p>Method is called in the {@link #start(Stage)} method. Method calls the
	 * {@link #createCell()} method to create a single cell. Calls the
	 * {@link #createPiece(int row, int col)} method to create the circle that
	 * is added to the cell. The background color of the GridPane is set to
	 * green. Also the event a mouse is clicked on the board is defined by
	 * calling the {@link #clickEvent(double x, double y)}.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A GridPane object that holds a 8 x 8 grid that holds
	 * 44 x 44 pixel cells with transparent Circle objects.
	 */
	private GridPane createBoard() {
		
		// Create, add background color and add 8 px inset around whole grid
		GridPane gameGrid = new GridPane();
		gameGrid.setStyle("-fx-background-color: green;");
		gameGrid.setPadding(new Insets(8)); 
		
		// Row of the board
		for (int i = 0; i < 8; ++i) {
			
			// Column of the board
			for (int j = 0; j < 8; ++j) {
				StackPane indivCell = createCell(); // Create the indiv cell
				
				// Create the circle and add it to the coordCircle field HMap
				Circle piece = createPiece(i, j);
				
				// Add piece to the cell
				indivCell.getChildren().add(piece);
				
				gameGrid.add(indivCell, j, i); // Add cell: column, row
			}
		}
		
		// Defines when the human user clicks the mouse
		gameGrid.setOnMouseClicked((MouseEvent event) -> {
			clickEvent(event.getX(), event.getY());
		});
		
		return gameGrid;
	}
	
	/**
	 * Creates the individual cell square for {@link #createBoard()} method.
	 * 
	 * <p>The cell has a black 1 pixel boarder and is 44 by 44 pixels.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A StackPane object of the created cell.
	 */
	private StackPane createCell() {
		
		// Create the StackPane for Circle
		StackPane cell = new StackPane();
		
		// Set the stackpane boarder color to 1 px black
		cell.setStyle("-fx-border-color: black; -fx-border-width: 1px;");
		
		// Cell is 44 x 44 pixels
		cell.setPrefSize(44, 44);
		
		return cell;
	}
	
	/**
	 * Creates an single 20 pixel radius Circle object that is default to
	 * transparent and adds it to the {@link #coordCircle} field.
	 * 
	 * <p>Method is called within the {@link #createBoard()} method.</p>
	 * 
	 * @author Daniel Shapiro
	 * @param row An integer that represents the row the circle will be
	 * @param col An integer that represents the column the circle will be
	 * @return A Circle object that has a 20 pixel radius with a transparent
	 * color.
	 */
	private Circle createPiece(int row, int col) {
		
		// Create the Circle with 20 px radius, default transparent
		Circle piece = new Circle(0.0 ,0.0, 20.0, Color.TRANSPARENT);
		
		// Create coord with String, not mutable
		String coord = row + " " + col;
		
		// Put the coordinate and piece into the hashmap field
		this.coordCircle.put(coord, piece);
		
		return piece;
	}
	
	/**
	 * Creates the menu bar that holds a drop down menu for creating a new
	 * game.
	 * 
	 * <p>Method is called in the {@link start(Stage)} method. The MenuBar
	 * holds a Menu object titled 'File' and it holds a MenuItem object that
	 * is titled 'New Game' that has a {@code .setOnAction()} handler to create
	 * a new game. Within the handler it first deletes any saves with the
	 * {@link controller.ReversiController#deleteSavedBoard()} method. Next it 
	 * creates a new Scene object by calling the {@link #createScene} method and
	 * set's the new scene to the {@link programStage} field.</p>
	 * 
	 * @author Daniel Shapiro
	 * @return A MenuBar object that holds a Menu object with 'File' as the
	 * title and the Menu holds a MenuItem with the 'New Game' title.
	 */
	private MenuBar createMenu() {
		
		// Create the menu bar
		MenuBar menuBar = new MenuBar();
		
		// Create the 'file' menu
		Menu fileMenu = new Menu("File");
		
		// Create the file menu options
		MenuItem newGameOption = new MenuItem("New Game");
		
		// Create the handler for newGameOption
		newGameOption.setOnAction( (event) -> {
			
			// Delete the last save
			this.controllerObj.deleteSavedBoard();
			
			// Create a new scene and set it
			this.programStage.setScene(this.createScene());
		});
		
		// Add the menu option to the fileMenu
		fileMenu.getItems().add(newGameOption);
		
		// Add the file menu to the menu bar
		menuBar.getMenus().add(fileMenu);
		
		return menuBar;
	}
	
	/**
	 * Updates the text label {@link #scoreLabel} field.
	 * 
	 * <p> Calls {@link controller.ReversiController#getHumanScore()} to get the
	 * current human score. Calls 
	 * {@link controller.ReversiController#getComputerScore()} to update the
	 * current computer score. Lastly, the {@link #scoreLabel} text field is
	 * updated.</p>
	 * @author Daniel Shapiro
	 */
	private void updateScoreLabel() {
		
		// Get the Human (White) score
		int humanScore = this.controllerObj.getHumanScore();
		
		// Get the Computer (Blank) score
		int computerScore = this.controllerObj.getComputerScore();
		
		// Update the score label
		this.scoreLabel.setText(
				"White: " + humanScore + " - Black: " + computerScore);
	}
	
	
	
	// -- Game -- 
	
	/**
	 * Defines what happens when a human user clicks the game board.
	 * 
	 * <p>First checks that the user's click was within the game board region.
	 * If not then the click is ignored. If the user clicked within the valid
	 * region then the click is converted into integers of row and column that
	 * is passed into the {@link gameLoop(int row, int col)} method. At the end
	 * {@link endOfTurn()} method is called.</p>
	 * 
	 * @author Daniel Shapiro
	 * @param x A double which is the x coordinate of a mouse click.
	 * @param y A double which is the y coordinate of a mouse click.
	 */
	private void clickEvent(double x, double y) {
		
		// [0, 8) px and (359, 368], out of bounds checking
		if ( (x < 8) || (y < 8) || (x > 359) || (y > 359) ) {
			return;
		}
		
		// Get int of row (y axis), col (x axis)
		int row = (int) (y - 8) / 44;
		int col = (int) (x - 8) / 44;
		
		gameLoop(row, col); // Call the game loop
		endOfTurn(); // At end of game loop, update score, check if won
	}
	
	/**
	 * Game Loop of the Reversi Game.
	 * 
	 * <p>This is a recursive method that can call itself. First the method
	 * checks to see if the current turn is the human. If so then it tries to
	 * place the piece using the
	 * {@link controller.ReversiController#humanTurn(int row, int col)}
	 * method. If true was returned from that method then the piece was placed.
	 * If false was returned then the user clicked in a invalid spot. If the
	 * piece was placed from the human then the turn is advanced to the
	 * computer by calling the {controller.ReversiController#nextPlayer()}
	 * method. After that the gameLoop is called again but with dummy values
	 * for the computer to run. Dummy values are passed in because when the
	 * computer runs the computer decides where to place a piece.</p>
	 * 
	 * <p>If it is the computer's turn then it first checks to make sure it
	 * has valid spots to place a piece by calling the
	 * {controller.ReversiController#isValidSpotsListEmpty()} method. If the
	 * computer has no valid spots to place a piece then a switch is made to
	 * the human by calling the {controller.ReversiController#nextPlayer()}
	 * method. If the computer does have valid spots then the computer runs
	 * its turn by calling the {controller.ReversiController#computerTurn()}
	 * method then switching to the human again. After switching to the human
	 * the loop checks to see if the human would have any valid spots to place
	 * a piece by using the 
	 * {controller.ReversiController#isValidSpotsListEmpty()} method. If not
	 * then the player is switched back to the computer and the game loop is
	 * called again for the computer.</p>
	 * 
	 * <p>At the end of every call for gameLoop. {@link endOfTurn()} is called
	 * within this method to update the score and check if the game is over.
	 * Any calling methods should do the same. Method assumes that the
	 * coordinates that are passed in are valid.</p>
	 * 
	 * @author Daniel Shapiro
	 * @param row An integer that is the current row.
	 * @param col An integer that is the current column.
	 */
	private void gameLoop(int row, int col) {
		
		// Make sure that it is the human's turn
		if (controllerObj.isHumanTurn()) {	
			boolean wasPiecePlaced = controllerObj.humanTurn(row, col);
			
			// Ensure piece was placed if not placed then it was an invalid move
			if (wasPiecePlaced) {
				this.controllerObj.nextPlayer(); // Move to computer turn
				gameLoop(-1, -1); // Perform computer move
			}
		}
		
		// Computer's turn 
		else {
			
			// If the number of valid spots is empty go to the human
			if (this.controllerObj.isValidSpotsListEmpty()) {
				this.controllerObj.nextPlayer(); // Move to human turn
				return;
			}
			
			this.controllerObj.computerTurn(); // Perform computer turn
			this.controllerObj.nextPlayer(); // Move to human turn
			
			//If the number of valid spits is empty for the human: computer goes
			if (this.controllerObj.isValidSpotsListEmpty()) {
				this.controllerObj.nextPlayer(); // Move back to computer
				gameLoop(-1, -1); // Perform computer move
				endOfTurn();
			}
		}
	}
	
	/**
	 * Update's the score of the game and checks to see if it is over or not and
	 * if so then a proper message is displayed.
	 * 
	 * <p>First updates the score of the game by calling the
	 * {@link #updateScoreLabel()} method. Next the game is checked to see if it
	 * is over through {@link controller.ReversiController#isGameOver()} method.
	 * If the game is over then the {@link #gameGrid} is turned off through the
	 * field and a saved file is deleted if there was one by calling the
	 * {@link controller.ReversiController#deleteSavedBoard()} method. Next the
	 * game is checked to see if you tied through the
	 * {@link controller.ReversiController#isTie()} method, if you won the game
	 * or lost through the {@link controller.ReversiController#didHumanWin()} 
	 * method. Depending on the result of the game a pop up is sent with a
	 * message by calling the
	 * {@link #createPopUp(AlertType alertType, String title, String msg)}
	 * method. 
	 * 
	 * @author Daniel Shapiro
	 */
	private void endOfTurn() {

		updateScoreLabel(); // Update the score
		
		// Check to see if the game is over
		if (this.controllerObj.isGameOver()) {
			
			// If the board is already disabled do not send message again
			if (this.gameGrid.isDisabled()) {
				return;
			}
			
			this.gameGrid.setDisable(true); // Disable the board
			
			// delete a save if there is one
			this.controllerObj.deleteSavedBoard();
			
			// Check to see if human and computer tied
			if (this.controllerObj.isTie()) {
				createPopUp(AlertType.INFORMATION, "Message", "You tied!");
				return;
			}
			
			// If the human won the game
			if (this.controllerObj.didHumanWin()) {
				createPopUp(AlertType.INFORMATION, "Message", "You won!");
				return;
			}
			
			// When the computer wins the game
			createPopUp(AlertType.INFORMATION, "Message", "You lost!");
			return;	
		}
	}
	
	/**
	 * Creates and displays an Alert object setting the type, title and message.
	 * 
	 * @author Daniel Shapiro
	 * @param alertType A AlertType enum for the type of Alert object.
	 * @param title A String, title of the Alert object.
	 * @param msg A String, the content message of the Alert object.
	 * @return An Alert object with all 3 parameters setting in place.
	 */
	private void createPopUp(AlertType alertType, String title, String msg) {
		
		Alert popUp = new Alert(alertType);
		popUp.setTitle(title); // Set the title top of window
		popUp.setContentText(msg); // Set message
		popUp.showAndWait(); // Show the pop up
	}
	
	/**
	 * Saves the board if the game is not over when window is closed.
	 * 
	 * <p>Checks to see if the game is over by calling the
	 * {@link controller.ReversiController#isGameOver()} method. If the game is
	 * over then the board is saved by calling the 
	 * {@link controller.ReversiController#saveBoard()} method. If an exception
	 * occurs it is caught and a pop up is created by calling the
	 * {@link #createPopUp} method to display the error message.</p>
	 * 
	 * @author Daniel Shapiro
	 */
	private void onWindowClose() {
		
		// If the game is not over save the game
		if (!this.controllerObj.isGameOver()) {
			
			try {
				// Try and save the board
				this.controllerObj.saveBoard();
			}
			
			catch (IOException e) {
				createPopUp(AlertType.ERROR, "ERROR",
					"Encountered and error while saving. Can not save game.");
			}
		}
	}
}