package application.maze;

import java.util.ArrayList;
import java.util.List;

public class DepthFirstSearch {

	
	int numCols, numRows;
	int shortestLength = Integer.MAX_VALUE;
	boolean shortestOnly = false;
	Path shortestPath = null;
	Tile[][] maze;
	Position active;
	List<Tile> solution = new ArrayList<>();
	List<Path> allSolutions = new ArrayList<>();
	List<Tile> path = new ArrayList<>();
	
	public DepthFirstSearch (int numRows, int numCols) {
		this.numRows = numRows;
		this.numCols = numCols;
	}
	
	public void dFSHelper(Tile tile) {

	    if (tile.isPassable() && !tile.isVisited()) {
	    	if (solution.size() < shortestLength || !shortestOnly) {
	    		tile.setVisited(true);
		        solution.add(tile);
		        
		        path.add(tile);

		        if (tile.isCheese()) {
		        	if (shortestOnly) {
		        		shortestLength = solution.size();
		                shortestPath = new Path(solution);
		        	}
		        	else {
		        		allSolutions.add(new Path(solution));
		        	}
		        	path.add(tile);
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

		        path.add(tile);
		        
		        solution.remove(solution.size() - 1);
		        tile.setVisited(false);
	    	}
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
	
	public List<Tile>getPath() {
		return path;
	}
	
	public List<Path> getAllSolutions() {
	    return allSolutions;
	}
	
	public Path getShortestOnly() {
	    return shortestPath;
	}
	
	public void setMaze(Tile[][] maze) {
		this.maze = maze;
	}
	
	public void setShortestOnly(boolean bool) {
		shortestOnly = bool;
	}
}
