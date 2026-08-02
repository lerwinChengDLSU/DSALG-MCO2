package application.maze;

public class Move {

    public enum Type {
        FORWARD,
        BACKTRACK,
        FOUND_CHEESE
    }

    private final Tile tile;
    private final Type type;

    public Move(Tile tile, Type type) {
        this.tile = tile;
        this.type = type;
    }

    public Tile getTile() {
        return tile;
    }

    public Type getType() {
        return type;
    }
}