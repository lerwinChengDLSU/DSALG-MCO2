package application.maze;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BreadthFirstSearch {

	int numCols, numRows;
	boolean shortestOnly;
	boolean found = false;
	Tile[][] maze;
	Position active;
	List<Tile> path = new ArrayList<>();
	List<Tile> solution = new ArrayList<>();
	List<Path> allSolutions = new ArrayList<>();
	
	public BreadthFirstSearch (int numRows, int numCols) {
		this.numRows = numRows;
		this.numCols = numCols;
	}
	
	public void bfs(Tile start) {

		Queue<List<Tile>> queue = new LinkedList<>();

		List<Tile> startPath = new ArrayList<>();
		startPath.add(start);

		queue.add(startPath);

		while (!queue.isEmpty() && !found) {

		    List<Tile> currentPath = queue.remove();

		    Tile tile = currentPath.get(currentPath.size() - 1);
		    
		    path.add(tile);

		    if (tile.isCheese()) {
		    	if (shortestOnly) {
		    		found = true;
		    	}
		    	allSolutions.add(new Path(currentPath));
		    } else {
		    	visitNeighbor(tile.getRow() - 1, tile.getCol(), currentPath, queue);
			    visitNeighbor(tile.getRow() + 1, tile.getCol(), currentPath, queue);
			    visitNeighbor(tile.getRow(), tile.getCol() - 1, currentPath, queue);
			    visitNeighbor(tile.getRow(), tile.getCol() + 1, currentPath, queue);
		    }
		}

        clearVisited();
    }

	private void visitNeighbor(int row, int col, List<Tile> currentPath, Queue<List<Tile>> queue) {
		if (inBounds(row, col)) {
			Tile next = maze[row][col];
			
			if (next.isPassable()) {
				if (!contains(currentPath, next)) {
					List<Tile> newPath = new ArrayList<>(currentPath);
					newPath.add(next);
					
					queue.add(newPath);
				}
			}
		}
	}

    private boolean inBounds(int row, int col) {
        return row >= 0 && row < numRows && col >= 0 && col < numCols;
    }
    
    private boolean contains(List<Tile> path, Tile tile) {
    	boolean found = false;
    	
        for (int i = 0; i < path.size() && !found; i++) {

            if (path.get(i) == tile)
                found = true;
        }

        return found;
    }
    
    private void clearVisited() {

        for (int r = 0; r < numRows; r++) {
            for (int c = 0; c < numCols; c++) {
                maze[r][c].setVisited(false);
            }
        }
    }
    
    public List<Tile> getPath() {
		return path;
	}
	
	public List<Path> getAllSolutions() {
	    return allSolutions;
	}
	
	public void setMaze(Tile[][] maze) {
		this.maze = maze;
	}
	
	public void setShortestOnly(boolean bool) {
		shortestOnly = bool;
	}
}
