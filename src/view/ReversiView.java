package view;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.MenuBar;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;


public class ReversiView extends Application implements Observer {
	// TODO
	
	public void start(Stage programStage) {
		
		
		programStage.setTitle("Reversi"); // Set the window title
		programStage.setResizable(false); // Can't resize window
		BorderPane borderLayout = new BorderPane(); // layout with borderpane
		
		Scene scene = new Scene(borderLayout);
		
		// Call createBoard to create board
		GridPane gameGrid = createBoard();
		
		// Add margins to the gameGrid 8 pxs all around
		//BorderPane.setMargin(gameGrid, new Insets(8, 8, 8, 8));
		
		// Add the board to the center of boarder pane
		borderLayout.setCenter(gameGrid);
		
		programStage.setScene(scene); // Set scene to stage
		programStage.show(); // Show stage
		
	}
	
	// TODO
	public void update(Observable o, Object arg) {
		
	}
	
	
	
	
	// TODO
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
				
				// Create the Circle with 20 px radius, default transparent
				Circle piece = new Circle(0.0 ,0.0, 20.0, Color.TRANSPARENT);
				indivCell.getChildren().add(piece);
				
				gameGrid.add(indivCell, j, i); // Add cell: column, row
			}
		}
		return gameGrid;
	}
	
	/**
	 * Creates the individual cell square for {@link #createBoard()} method.
	 * 
	 * <p>The cell has a black 1 pixel boarder and is 44 by 44 pixels.</p>
	 * 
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
	
	// TODO
	private MenuBar createMenu() {
		
		return null; // stub
	}
	
	// TODO
	private TilePane createScoreboard() {
		
		return null;
	}
	
	// TODO
	private void clickEvent() {
		
	}
	
	// TODO
	private void createPopup(AlertType alertType, String message) {
		
	}
	
	// TODO
	private void onWindowClose() {
		
	}
	
	
}
