package application.controllers;

import application.maze.MazeGenerator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Tab;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.text.Text;

public class Controller {

	@FXML
    private ToggleGroup algorithmGroup;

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
    private Button solveBtn;

    @FXML
    private Tab tab1;

    @FXML
    private Tab tab2;

    @FXML
    private Text title;
    
    @FXML
    void handleRender(ActionEvent event) {    	
    	int choice;
    	int numCols = Integer.parseInt(columnInput.getText().trim());
    	int numRows = Integer.parseInt(rowInput.getText().trim());
    	
    	gridPane.getChildren().clear();
    	gridPane.getRowConstraints().clear();
    	gridPane.getColumnConstraints().clear();
    	
    	gridPane.setGridLinesVisible(false);
    	gridPane.setGridLinesVisible(true);
    	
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
    
    void renderMaze(char[][] maze) {
    	
    	Image wallImg = new Image(getClass().getResourceAsStream("/resources/images/wall.png"));
    	Image ratImg = new Image(getClass().getResourceAsStream("/resources/images/rat.png"));
    	Image cheeseImg = new Image(getClass().getResourceAsStream("/resources/images/cheese.png"));
    	
    	int numCols = maze[0].length;
    	int numRows = maze.length;
    	
    	
    	double cellWidth = gridPane.getWidth() / numCols;
        double cellHeight = gridPane.getHeight() / numRows;
        double tileSize = Math.min(cellWidth, cellHeight);
        
    	for (int i = 0; i < maze.length; i++) {
    		for (int j = 0; j < maze[i].length; j++) {
    			switch(maze[i][j]) {
    				case '#':
    					ImageView wallView = new ImageView(wallImg);
    					wallView.setFitWidth(tileSize);
    					wallView.setFitHeight(tileSize);
    					wallView.setPreserveRatio(false);
    					wallView.setSmooth(true);
    					gridPane.add(wallView, j, i);
    					break;
    				case 'S':
    					ImageView ratView = new ImageView(ratImg);
    					ratView.setFitWidth(tileSize);
    					ratView.setFitHeight(tileSize);
    					ratView.setPreserveRatio(false);
    					ratView.setSmooth(true);
    					gridPane.add(ratView, j, i);
    					break;
    				case 'G':
    					ImageView cheeseView = new ImageView(cheeseImg);
    					cheeseView.setFitWidth(tileSize);
    					cheeseView.setFitHeight(tileSize);
    					cheeseView.setPreserveRatio(false);
    					cheeseView.setSmooth(true);
    					gridPane.add(cheeseView, j, i);
    					break;
    			}
    		}
    	}
    }

    @FXML
    void solveMaze(ActionEvent event) {

    }
}