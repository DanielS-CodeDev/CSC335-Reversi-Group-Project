package controller;

import java.io.IOException;
import java.util.ArrayList;

import model.ReversiModel;

public class ReversiController {
	
	/**
	 * Holds an instance of the ReversiModel
	 */
	private ReversiModel modelObj;
	
	/**
	 * TODO not yet implemented
	 */
	public ReversiController() throws IOException, ClassNotFoundException {
		this.modelObj = new ReversiModel();
	}
	
	/**
	 * Retrieves a boolean weather it is the humans turn or not.
	 * @return A boolean, true when it is the humans turn, false when it is not.
	 */
	public boolean isHumanTurn() {
		return this.modelObj.isHumanTurn();
	}
	
	/**
	 * TODO not yet implemented
	 */
	public boolean humanTurn(int row, int col) {
		
		ArrayList<int[]> validSpotList = this.modelObj.getValidSpots();
		
		System.out.println(validSpotList.toString());
		
		int[] coordPair = new int[2];
		coordPair[0] = row;
		coordPair[1] = col;
		
		if (!validSpotList.contains(coordPair)) {
			System.out.println("NO IT DOES NOT");
			return false;
		}
		System.out.println("YES IT DOES");
		
		// First need to check if the row, col is valid spot
			// If not return false
		
		// If valid place piece
		this.modelObj.placePiece(row, col);
		return true;
	}
	
	/**
	 * TODO not yet implemented
	 */
	public void computerTurn() {
		
	}
	
	/**
	 * TODO not yet implemented
	 */
	public boolean isGameOver() {
		return false;
	}
	
	/**
	 * TODO not yet implemented
	 */
	public boolean isTie() {
		return false;
	}
	
	/**
	 * TODO not yet implemented
	 */
	public boolean didHumanWin() {
		return false;
	}
	
	/**
	 * TODO
	 * @return
	 */
	public int getHumanScore() {
		return 0; // stub
	}
	
	/**
	 * TODO
	 * @return
	 */
	public int getComputerScore() {
		return 0; // stub
	}
	
	/**
	 * TODO not yet implemented
	 */
	private ArrayList<Integer[]> getValidSpots() {
		return null;
	}
	
	/**
	 * TODO not yet implemented
	 */
	private ArrayList<Integer[]> getBorderingSpots() {
		return null;
	}
}
