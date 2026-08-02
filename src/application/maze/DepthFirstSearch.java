package application.maze;

import java.util.ArrayList;
import java.util.List;

public class DepthFirstSearch {

	Tile[][] maze;
	Position active;
	List<Tile> solution = new ArrayList<>();
	List<List<Tile>> allSolutions = new ArrayList<>();
	int numCols, numRows;
	
	public DepthFirstSearch (int numRows, int numCols) {
		this.numRows = numRows;
		this.numCols = numCols;
	}
	
	public void dFSHelper(Tile tile) {

	    if (tile.isPassable() && !tile.isVisited()) {

	        tile.setVisited(true);
	        solution.add(tile);

	        if (tile.isCheese()) {
	            allSolutions.add(new ArrayList<>(solution));
	        } else {

	            if (inBounds(tile.getRow() - 1, tile.getCol())) {
	            	dFSHelper(maze[tile.getRow() - 1][tile.getCol()]);
	            }    
	            
	            if (inBounds(tile.getRow() + 1, tile.getCol())) {
	            	dFSHelper(maze[tile.getRow() + 1][tile.getCol()]);
	            }   
	            
	            if (inBounds(tile.getRow(), tile.getCol() - 1)) {
	            	dFSHelper(maze[tile.getRow()][tile.getCol() - 1]);
	            }
	                
	            if (inBounds(tile.getRow(), tile.getCol() + 1)) {
	            	dFSHelper(maze[tile.getRow()][tile.getCol() + 1]);
	            }       
	        }

	        solution.remove(solution.size() - 1);
	        tile.setVisited(false);
	    }
	}
	
	private boolean inBounds(int row, int col) {
		if (row < numRows && row >= 0 && col < numCols && col >= 0) {
			return true;
		}
		else {
			return false;
		}
	}
}
