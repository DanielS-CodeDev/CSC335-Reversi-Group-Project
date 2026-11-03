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
		BorderPane borderLayout = new BorderPane(); // layout with borderpane
		
		Scene scene = new Scene(borderLayout); // Will need to remove the hard coded values
		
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
		
		GridPane gameGrid = new GridPane();
		
		// Set the background color to green
		gameGrid.setStyle("-fx-background-color: green;");
		
		gameGrid.setPadding( new Insets(8));
		
		
		// Row
		for (int i = 0; i < 8; ++i) {
			
			// Column
			for (int j = 0; j < 8; ++j) {
				
				// Create the StackPane for Circle
				StackPane indivCell = new StackPane();
				
				// Set the stackpane boarder color to 1 px black
				indivCell.setStyle("-fx-border-color: black; -fx-border-width: 1px;");
				
				// Cell is 44 x 44 pixels
				indivCell.setPrefSize(44, 44);
				
				// column, row
				gameGrid.add(indivCell, j, i);
				
			}
		}
		return gameGrid;
	}
	

	
	// TODO
	private StackPane createCell() {
		return null;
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
