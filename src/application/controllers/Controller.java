package application.controllers;

import java.util.List;
import java.util.ResourceBundle;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Comparator;

import application.maze.BreadthFirstSearch;
import application.maze.DepthFirstSearch;
import application.maze.MazeGenerator;
import application.maze.Path;
import application.maze.Tile;
import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Tab;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.util.Duration;

public class Controller implements Initializable {

	@FXML
    private ToggleGroup algorithmGroup;

	@FXML
	private VBox configPane;
	
	@FXML
	private CheckBox checkBox;
	
    @FXML
    private RadioButton bfsBtn;

    @FXML
    private RadioButton dfsBtn;

    @FXML
    private Button generateBtn;

    @FXML
    private GridPane gridPane;

    @FXML
    private RadioButton impossibleBtn;

    @FXML
    private Button loadMazeBtn;
    
    @FXML
    private TableColumn<Path, Integer> lengthColumn;

    @FXML
    private ToggleGroup mazeTypeGroup;

    @FXML
    private RadioButton multipleBtn;

    @FXML
    private TextField columnInput;

    @FXML
    private TextField rowInput;

    @FXML
    private Text orLabel;

    @FXML
    private RadioButton perfectBtn;

    @FXML
    private RadioButton randomBtn;
    
    @FXML
    private Label resultsLabel;

    @FXML
    private TableView<Path> solutionTable;
    
    @FXML
    private Button solveBtn;
    
    @FXML
	private VBox statsPane;

    @FXML
    private Tab tab1;

    @FXML
    private Tab tab2;
    
    @FXML
    private Label timeTakenLabel;

    @FXML
    private Text title;
    
    int numCols, numRows, pathIndex;
    boolean skipToggle = false;
    
    Tile startTile;
    Tile goalTile;
    Tile[][] tileMaze;
    Rectangle[][] cells;
    List<Tile> path = new ArrayList<>();
    List<Tile> highlightedTiles = new ArrayList<>();
    List<List<Tile>> solutions;
    
    ImageView tomView;
    
    @Override
	public void initialize(URL arg0, ResourceBundle arg1) {
    	lengthColumn.setCellValueFactory(new PropertyValueFactory<>("length"));
    	
    	solutionTable.getSelectionModel().selectedItemProperty().addListener((obs, oldPath, newPath) -> {
    		if (newPath != null) {
    			displayPath(newPath.getTiles());
    		}
    	});
	}
    
    @FXML
    void handleRender(ActionEvent event) {    	
    	int choice;
    	numCols = Integer.parseInt(columnInput.getText().trim());
    	numRows = Integer.parseInt(rowInput.getText().trim());
    	
    	gridPane.getChildren().clear();
    	gridPane.getRowConstraints().clear();
    	gridPane.getColumnConstraints().clear();
    	
    	gridPane.setGridLinesVisible(false);
    	
    	double viewportWidth = 879.2;
    	double viewportHeight = 731.2;

    	double tileSize = Math.min(viewportWidth / numCols, viewportHeight / numRows);
    	
    	for (int i = 0; i < numCols; i++) {
    		ColumnConstraints colConst = new ColumnConstraints();
    		colConst.setPrefWidth(tileSize);
            colConst.setMinWidth(tileSize);
            colConst.setMaxWidth(tileSize);
    		gridPane.getColumnConstraints().add(colConst);
    	}
    	
    	for (int i = 0; i < numRows; i++) {
    		RowConstraints rowConst = new RowConstraints();
    		rowConst.setPrefHeight(tileSize);
            rowConst.setMinHeight(tileSize);
            rowConst.setMaxHeight(tileSize);
    		gridPane.getRowConstraints().add(rowConst);
    	}
    	
    	if (randomBtn.isSelected()) {
    		choice = 0;
    	}
    	else if (perfectBtn.isSelected()) {
    		choice = 1;
    	}
    	else if (multipleBtn.isSelected()) {
    		choice = 2;
    	}
    	else {
    		choice = 3;
    	}
    	
    	 MazeGenerator mazeGenerator = new MazeGenerator(numRows, numCols);

    	 char[][] maze = mazeGenerator.generateChosenMazeType(choice);
    	 
    	 renderMaze(maze);
    }
    
    @FXML
    private void handleImportMaze(ActionEvent event) {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Maze File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));

        File file = fileChooser.showOpenDialog(gridPane.getScene().getWindow());

        if (file != null) {
        	try {
                List<String> lines = Files.readAllLines(file.toPath());

                numRows = lines.size();
                numCols = lines.get(0).length();

                char[][] maze = new char[numRows][numCols];

                for (int row = 0; row < numRows; row++) {

                    if (lines.get(row).length() != numCols) {
                        System.out.println("Maze rows must all have the same length.");
                    }

                    maze[row] = lines.get(row).toCharArray();
                }

                renderMaze(maze);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    void renderMaze(char[][] maze) {
    	cells = new Rectangle[numRows][numCols];
    	
    	Image wallImg = new Image(getClass().getResourceAsStream("/resources/images/wall.jpg"));
    	Image tomImg = new Image(getClass().getResourceAsStream("/resources/images/tom.png"));
    	Image jerryImg = new Image(getClass().getResourceAsStream("/resources/images/jerry.png"));
    	
    	int numCols = maze[0].length;
    	int numRows = maze.length;
    	
    	tileMaze = new Tile[numRows][numCols];
    	
    	double cellWidth = gridPane.getWidth() / numCols;
        double cellHeight = gridPane.getHeight() / numRows;
        double tileSize = Math.min(cellWidth, cellHeight);
        
        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numCols; col++) {

                Tile tile = new Tile(row, col);
                
                Rectangle cell = new Rectangle(tileSize, tileSize);
            	cell.setFill(Color.WHITE);

            	cells[row][col] = cell;
            	gridPane.add(cell, col, row);

                switch (maze[row][col]) {

                    case '#':
                        tile.setPassable(false);

                        ImageView wallView = new ImageView(wallImg);
                        wallView.setFitWidth(tileSize);
                        wallView.setFitHeight(tileSize);
                        wallView.setPreserveRatio(false);
                        wallView.setSmooth(true);
                        gridPane.add(wallView, col, row);
                        break;

                    case 'S':
                        tile.setPassable(true);

                        tomView = new ImageView(tomImg);
                        tomView.setFitWidth(tileSize);
                        tomView.setFitHeight(tileSize);
                        tomView.setPreserveRatio(true);
                        tomView.setSmooth(true);
                        
                        cell.setFill(Color.web("#5469e9"));
                        gridPane.add(tomView, col, row);
                        
                        startTile = tile;
                        break;

                    case 'G':
                        tile.setPassable(true);
                        tile.setCheese(true);

                        ImageView jerryView = new ImageView(jerryImg);
                        jerryView.setFitWidth(tileSize);
                        jerryView.setFitHeight(tileSize);
                        jerryView.setPreserveRatio(true);
                        jerryView.setSmooth(true);

                        cell.setFill(Color.web("#d95441"));
                        gridPane.add(jerryView, col, row);
                        
                        goalTile = tile;
                        break;

                    default:
                        tile.setPassable(true);
                        break;
                }

                tileMaze[row][col] = tile;
            }
        }
    }

    @FXML
    void solveMaze(ActionEvent event) {
    	
    	configPane.setVisible(false);
    	statsPane.setVisible(true);
    	
    	if (dfsBtn.isSelected()) {

    		DepthFirstSearch dfs = new DepthFirstSearch(numRows, numCols);
    		dfs.setMaze(tileMaze);
    		dfs.setShortestOnly(checkBox.isSelected());
    		long start = System.nanoTime();
    		dfs.dFSHelper(startTile);
    		long end = System.nanoTime();

    		timeTakenLabel.setText(String.format("Time Taken: %.3f ms", (end-start) / 1_000_000.0));
    		
            path = dfs.getPath();

            pathIndex = 0;

            animateDFS();
            
            ObservableList<Path> data = FXCollections.observableArrayList();
            
            if (checkBox.isSelected()) {
            	data.add(dfs.getShortestOnly());
            } else {
            	for (Path solution : dfs.getAllSolutions()) {
            		data.add(solution);
                }
            }
            
            data.sort(Comparator.comparingInt(Path::getLength));

    		solutionTable.setItems(data);

        } else if (bfsBtn.isSelected()) {
        	
            BreadthFirstSearch bfs = new BreadthFirstSearch(numRows, numCols);
            bfs.setMaze(tileMaze);
            bfs.setShortestOnly(checkBox.isSelected());
            long start = System.nanoTime();
    		bfs.bfs(startTile);
    		long end = System.nanoTime();
    		
    		timeTakenLabel.setText(String.format("Time Taken: %.3f ms", (end-start) / 1_000_000.0));

            path = bfs.getPath();

            pathIndex = 0;

            animateBFS();
            
            ObservableList<Path> data = FXCollections.observableArrayList(bfs.getAllSolutions());

            data.sort(Comparator.comparingInt(Path::getLength));

            solutionTable.setItems(data);
        }
    }
    
    @FXML
    private void handleBack() {
    	configPane.setVisible(true);
    	statsPane.setVisible(false);
    	skipToggle = false;
    	clearHighlightedTiles();
    }
    
    @FXML
    private void toggleSkip() {
    	skipToggle = !skipToggle;
    	clearHighlightedTiles();
    }
    
    private void animateDFS() {

    	if (!skipToggle) {
	        if (pathIndex < path.size()) {
	        	Tile tile = path.get(pathIndex++);
	        	
	            GridPane.setRowIndex(tomView, tile.getRow());
	            GridPane.setColumnIndex(tomView, tile.getCol());
	            tomView.toFront();
	
	            PauseTransition pause = new PauseTransition(Duration.millis(100));
	
	            pause.setOnFinished(e -> animateDFS());
	
	            pause.play();
	        }
    	}
    	else {
    		GridPane.setRowIndex(tomView, startTile.getRow());
            GridPane.setColumnIndex(tomView, startTile.getCol());
    		clearHighlightedTiles();
    	}	
    }
    
    private void animateBFS() {
    	if (!skipToggle) {
    		if (pathIndex < path.size()) {
                Tile tile = path.get(pathIndex++);
                
                if (!(tile.equals(startTile) || tile.equals(goalTile)))
                	cells[tile.getRow()][tile.getCol()].setFill(Color.RED);
                
                highlightedTiles.add(tile);
                ScaleTransition pop = new ScaleTransition(Duration.millis(1), cells[tile.getRow()][tile.getCol()]);
                pop.setFromX(1.0);
                pop.setFromY(1.0);
                pop.setToX(1.4);
                pop.setToY(1.4);
                pop.setCycleCount(2);
                pop.setAutoReverse(true);
                pop.play();

                PauseTransition pause = new PauseTransition(Duration.millis(1));
                pause.setOnFinished(e -> animateBFS());
                pause.play();
        	}  
    	}
    	else {
    		clearHighlightedTiles();
    	}
    }
    
    private void clearHighlightedTiles() {

        for (Tile tile : highlightedTiles) {
        	if (!(tile.equals(startTile) || tile.equals(goalTile)))
        		cells[tile.getRow()][tile.getCol()].setFill(Color.WHITE);
        }

        highlightedTiles.clear();
    }
    
    private void displayPath(List<Tile> tiles) {
    	clearHighlightedTiles();
    	
    	for (Tile tile : tiles) {
    		if (!(tile.equals(startTile) || tile.equals(goalTile))) {
    			cells[tile.getRow()][tile.getCol()].setFill(Color.web("#328ccb"));
            	highlightedTiles.add(tile);
    		}
        }
    }
}