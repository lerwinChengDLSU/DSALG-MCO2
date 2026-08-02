package application.maze;

public class Tile {
    private boolean isVisited;
    private boolean isPassable;
    private boolean isCheese;
    private boolean isStart;
    private Position position;

    // Default constructor
    // passable tile
    public Tile() {
        this.isVisited = false;
        this.isPassable = true;
        this.isCheese = false;
        this.isStart = false;
    }
    
    public Tile(int row, int col) {
    	this.position = new Position(row, col);
    }

    public Tile(boolean isPassable) {
        this.isVisited = false;
        this.isPassable = isPassable;
        this.isCheese = false;
        this.isStart = false;
    }
    
    // Parameterized constructor
    public Tile(boolean isStart, boolean isCheese) {
        this.isVisited = false;
        this.isPassable = true;
        this.isCheese = isCheese;
        this.isStart = isStart;
    }

    public char getChar() {
            if (isStart) return 'S';
            else if (isCheese) return 'G';
            else if (isPassable) return ' ';
            else
                return '#';
            
        }
    
    public boolean isVisited() {
        return isVisited;
    }

    public boolean isPassable() {
        return isPassable;
    }

    public boolean isCheese() {
        return isCheese;
    }
    
    public int getCol() {
    	return position.getCol();
    }
    
    public int getRow() {
    	return position.getRow();
    }

    public void setVisited(boolean visited) {
        isVisited = visited;
    }

    public void setPassable(boolean passable) {
        isPassable = passable;
    }

    public void setCheese(boolean cheese) {
        isCheese = cheese;
    }
    
    public void setPosition(Position p) {
    	position = p;
    }
}