package application;

public class mazetest {

    public static void main(String[] args) {

        // Random dimensions (15-29)
        // MazeGenerator mazeGenerator = new MazeGenerator();

        // Or use custom dimensions:
        MazeGenerator mazeGenerator = new MazeGenerator();

        char[][] maze = mazeGenerator.generateAnyMaze();

        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                System.out.print(maze[i][j]);
            }
            System.out.println();
        }
    }
}