package application.maze;

import java.util.ArrayList;
import java.util.List;

public class Path {

    private List<Tile> tiles = new ArrayList<>();

    public Path(List<Tile> tiles) {
        this.tiles = new ArrayList<>(tiles);
    }

    public List<Tile> getTiles() {
        return tiles;
    }

    public int getLength() {
        return tiles.size() - 1;
    }
}
