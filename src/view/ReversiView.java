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
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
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
		
		Scene scene = new Scene(borderLayout, 900, 400); // Will need to remove the hard coded values
		
		// Call createBoard to create board
		
		// Add the board to the center of boarder pane
		
		programStage.setScene(scene); // Set scene to stage
		programStage.show(); // Show stage
		
	}
	
	public void update(Observable o, Object arg) {
		
	}
	
	private GridPane createBoard() {
		
		GridPane gameGrid = new GridPane();
		
		// Constrain the board to be 8x8
	//	gameGrid.
		
		return null; // stub
	}
	
	private StackPane createCell() {
		return null;
	}
	
	private MenuBar createMenu() {
		
		return null; // stub
	}
	
	private TilePane createScoreboard() {
		
		return null;
	}
	
	private void clickEvent() {
		
	}
	
	private void createPopup(AlertType alertType, String message) {
		
	}
	
	private void onWindowClose() {
		
	}
	
	
}
