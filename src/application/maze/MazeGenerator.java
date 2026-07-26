package application.maze;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MazeGenerator {
	
	private Random random = new Random();
	private int height, width, newHeight, newWidth, ratY, ratX, cheeseY, cheeseX, numRows, numCols;
	private char[][] maze = null, newMaze = null, copyMaze = null;
	private boolean[][] visitedCells = null;
	private boolean firstPathFinished = false;
	
	public MazeGenerator() {
		Random random = new Random();
		
		height = random.nextInt(15);
		height += 15;
		
		width = random.nextInt(15);
		width += 15;
		
		maze = new char[height][width];
		
		if(height % 2 != 1)
			newHeight = height - 1;
		else
			newHeight = height;
		
		if(width % 2 != 1)
			newWidth = width - 1;
		else
			newWidth = width;
		
		newMaze = new char[newHeight][newWidth];
		copyMaze = new char[newHeight][newWidth];
		
		ratY = random.nextInt((newHeight - 3) / 2);
		ratY = 2*ratY + 1;
		ratX = random.nextInt((newWidth - 3) / 2);
		ratX = 2*ratX + 1;
		
		while((cheeseY == 0 || cheeseY == ratY) && (cheeseX == 0 || cheeseX == ratX))
		{
			cheeseY = random.nextInt((newHeight - 3) / 2);
			cheeseY = 2*cheeseY + 1;
			
			cheeseX = random.nextInt((newWidth - 3) / 2);
			cheeseX = 2*cheeseX + 1;
		}
		
		numRows = (newHeight-1)/2;
		numCols = (newWidth-1)/2;
		
		visitedCells = new boolean[(newHeight-1)/2][(newWidth-1)/2];
	}
	
	public MazeGenerator(int height, int width) {
		this.height = height;
		this.width = width;
		
		maze = new char[height][width];
		
		if(height % 2 != 1)
			newHeight = height - 1;
		else
			newHeight = height;
		
		if(width % 2 != 1)
			newWidth = width - 1;
		else
			newWidth = width;
		
		newMaze = new char[newHeight][newWidth];
		copyMaze = new char[newHeight][newWidth];
		
		ratY = random.nextInt((newHeight - 3) / 2);
		ratY = 2*ratY + 1;
		ratX = random.nextInt((newWidth - 3) / 2);
		ratX = 2*ratX + 1;
		
		while((cheeseY == 0 || cheeseY == ratY) && (cheeseX == 0 || cheeseX == ratX))
		{
			cheeseY = random.nextInt((newHeight - 3) / 2);
			cheeseY = 2*cheeseY + 1;
			
			cheeseX = random.nextInt((newWidth - 3) / 2);
			cheeseX = 2*cheeseX + 1;
		}
		
		numRows = (newHeight-1)/2;
		numCols = (newWidth-1)/2;
		
		visitedCells = new boolean[(newHeight-1)/2][(newWidth-1)/2];
	}
	
	public char[][] generateAnyMaze() {
		
		int choice = 0;
		
		choice = random.nextInt(4);
		
		switch(choice)
		{
			// Random Maze
			case 0:
				System.out.println("RANDOM MAZE\n");
				generateRandomMaze();
				break;
			// Perfect Maze (1 solution)
			case 1:
				System.out.println("PERFECT MAZE\n");
				newMaze = backtrackAlgo(choice-1);
				
				newMaze[ratY][ratX] = 'S';
				newMaze[cheeseY][cheeseX] = 'G';
				
				adjustMaze();
				break;
			// Multiple Solution Maze (2+ solutions)
			case 2:
				System.out.println("MULTIPLE SOLUTION MAZE\n");
				newMaze = backtrackAlgo(ratY, ratX, choice-1);
				punctureMaze();
				newMaze = copyMaze;
				
				newMaze[ratY][ratX] = 'S';
				newMaze[cheeseY][cheeseX] = 'G';
				
				adjustMaze();
				break;
			// Impossible Maze (0 solutions)
			case 3:
				System.out.println("IMPOSSIBLE MAZE\n");
				newMaze = backtrackAlgo(ratY, ratX, choice-1);
				blockMaze();
				newMaze = copyMaze;
				
				newMaze[ratY][ratX] = 'S';
				newMaze[cheeseY][cheeseX] = 'G';
				
				adjustMaze();
				break;	
		}
		
		return maze;
	}
	
	public char[][] generateChosenMazeType(int choice) {
		
		switch(choice)
		{
			// Random Maze
			case 0:
				System.out.println("RANDOM MAZE\n");
				generateRandomMaze();
				break;
			// Perfect Maze (1 solution)
			case 1:
				System.out.println("PERFECT MAZE\n");
				newMaze = backtrackAlgo(choice-1);
				
				newMaze[ratY][ratX] = 'S';
				newMaze[cheeseY][cheeseX] = 'G';
				
				adjustMaze();
				break;
			// Multiple Solution Maze (2+ solutions)
			case 2:
				System.out.println("MULTIPLE SOLUTION MAZE\n");
				newMaze = backtrackAlgo(ratY, ratX, choice-1);
				punctureMaze();
				newMaze = copyMaze;
				
				newMaze[ratY][ratX] = 'S';
				newMaze[cheeseY][cheeseX] = 'G';
				
				adjustMaze();
				break;
			// Impossible Maze (0 solutions)
			case 3:
				System.out.println("IMPOSSIBLE MAZE\n");
				newMaze = backtrackAlgo(ratY, ratX, choice-1);
				blockMaze();
				newMaze = copyMaze;
				
				newMaze[ratY][ratX] = 'S';
				newMaze[cheeseY][cheeseX] = 'G';
				
				adjustMaze();
				break;	
		}
		
		return maze;
	}
	
	public char[][] generateRandomMaze() {

		int i, j, cheeseY = 0, cheeseX = 0, rand;
		
		ratY = random.nextInt(height-2);
		ratY++;
		ratX = random.nextInt(width-2);
		ratX++;
		
		while((cheeseY == 0 || cheeseY == ratY) && (cheeseX == 0 || cheeseX == ratX))
		{
			cheeseY = random.nextInt(height-2);
			cheeseY++;
		}
		
		while(cheeseX == 0 || cheeseX == ratX)
		{
			cheeseX = random.nextInt(width-2);
			cheeseX++;
		}
		
		maze[ratY][ratX] = 'S';
		maze[cheeseY][cheeseX] = 'G';
		
		for(i = 0; i < height; i++)
		{
			for(j = 0; j < width; j++)
			{
				if( !((i == ratY && j == ratX) || (i == cheeseY && j == cheeseX)) )
				{
					if(i == 0 || i == height - 1 || j == 0 || j == width - 1)
						maze[i][j] = '#';
					else
					{
						rand = random.nextInt(99);
						
						if(0 <= rand && rand <= 49)
							maze[i][j] = ' ';
						else
							maze[i][j] = '#';
					}
				}
			}
		}
		
		return maze;
	}
	
	private char[][] backtrackAlgo(int choice) {
		
		int i, j;
		
		for(i = 0; i < newHeight; i++)
		{
			for(j = 0; j < newWidth; j++)
			{
				if(i == 0 || i == newHeight - 1 || j == 0 || j == newWidth - 1)
					newMaze[i][j] = '#';
				else
				{
					if((i % 2 == 1) && (j % 2 == 1))
						newMaze[i][j] = ' ';
					else
						newMaze[i][j] = '#';
				}
			}
		}
		
		firstPathFinished = false;	
		carveMaze(0, 0, choice);
		
		return newMaze;
	}
	
	private char[][] backtrackAlgo(int ratY, int ratX, int choice) {
		
		int i, j;
		
		for(i = 0; i < newHeight; i++)
		{
			for(j = 0; j < newWidth; j++)
			{
				if(i == 0 || i == newHeight - 1 || j == 0 || j == newWidth - 1)
					newMaze[i][j] = '#';
				else
				{
					if((i % 2 == 1) && (j % 2 == 1))
						newMaze[i][j] = ' ';
					else
						newMaze[i][j] = '#';
				}
			}
		}
		
		copyMaze = newMaze;
		
		firstPathFinished = false;
		carveMaze((ratY - 1)/2, (ratX - 1)/2, choice);
		
		return newMaze;
	}
	
	private void carveMaze(int currRow, int currCol, int choice) {
		
		int newRow = 0, newCol = 0, scaledRow = 0, scaledCol = 0, nY, nX, sY, sX, eY, eX, wY, wX;
		List<Character> directions = new ArrayList<>();
		boolean moved = false;
		
		scaledRow = 2*currRow + 1;
		scaledCol = 2*currCol + 1;
		
		directions.add('N');
		directions.add('S');
		directions.add('E');
		directions.add('W');
		
		Collections.shuffle(directions);
		
		visitedCells[currRow][currCol] = true;
		
		if(choice == 2 && !firstPathFinished)
			copyMaze[scaledRow][scaledCol] = 'X';
		
		for(Character c : directions)
		{
			switch(c)
			{
				case 'N':
					newRow = currRow - 1;
					newCol = currCol;
					break;
				case 'S':
					newRow = currRow + 1;
					newCol = currCol;
					break;
				case 'E':
					newRow = currRow;
					newCol = currCol + 1;
					break;
				case 'W':
					newRow = currRow;
					newCol = currCol - 1;
					break;
			}
			
			if(0 <= newRow && newRow <= numRows - 1 && 0 <= newCol && newCol <= numCols - 1 && !visitedCells[newRow][newCol])
			{
				moved = true;
				
				nY = scaledRow - 1;
				nX = scaledCol;
				
				sY = scaledRow + 1;
				sX = scaledCol;
				
				eY = scaledRow;
				eX = scaledCol + 1;
				
				wY = scaledRow;
				wX = scaledCol - 1;
				
				if(choice == 1 && !firstPathFinished)
				{
				    if(0 < nY && nY < copyMaze.length - 1 && 0 < nX && nX < copyMaze[0].length - 1 && copyMaze[nY][nX] == '#')
				    {
				        copyMaze[nY][nX] = 'R';

				        if(c == 'N')
				        {
				            if(0 < nX - 1 && nX - 1 < copyMaze[0].length - 1 && copyMaze[nY][nX - 1] == '#')
				                copyMaze[nY][nX - 1] = 'R';

				            if(0 < nX + 1 && nX + 1 < copyMaze[0].length - 1 && copyMaze[nY][nX + 1] == '#')
				                copyMaze[nY][nX + 1] = 'R';
				        }
				    }

				    if(0 < sY && sY < copyMaze.length - 1 && 0 < sX && sX < copyMaze[0].length - 1 && copyMaze[sY][sX] == '#')
				    {
				        copyMaze[sY][sX] = 'R';

				        if(c == 'S')
				        {
				            if(0 < sX - 1 && sX - 1 < copyMaze[0].length - 1 && copyMaze[sY][sX - 1] == '#')
				                copyMaze[sY][sX - 1] = 'R';

				            if(0 < sX + 1 && sX + 1 < copyMaze[0].length - 1 && copyMaze[sY][sX + 1] == '#')
				                copyMaze[sY][sX + 1] = 'R';
				        }
				    }

				    if(0 < eY && eY < copyMaze.length - 1 && 0 < eX && eX < copyMaze[0].length - 1 && copyMaze[eY][eX] == '#')
				    {
				        copyMaze[eY][eX] = 'R';

				        if(c == 'E')
				        {
				            if(0 < eY - 1 && eY - 1 < copyMaze.length - 1 && copyMaze[eY - 1][eX] == '#')
				                copyMaze[eY - 1][eX] = 'R';

				            if(0 < eY + 1 && eY + 1 < copyMaze.length - 1 && copyMaze[eY + 1][eX] == '#')
				                copyMaze[eY + 1][eX] = 'R';
				        }
				    }

				    if(0 < wY && wY < copyMaze.length - 1 && 0 < wX && wX < copyMaze[0].length - 1 && copyMaze[wY][wX] == '#')
				    {
				        copyMaze[wY][wX] = 'R';

				        if(c == 'W')
				        {
				            if(0 < wY - 1 && wY - 1 < copyMaze.length - 1 && copyMaze[wY - 1][wX] == '#')
				                copyMaze[wY - 1][wX] = 'R';

				            if(0 < wY + 1 && wY + 1 < copyMaze.length - 1 && copyMaze[wY + 1][wX] == '#')
				                copyMaze[wY + 1][wX] = 'R';
				        }
				    }
				}
				
				switch(c)
				{
					case 'N':
						newMaze[scaledRow - 1][scaledCol] = ' ';
						if(choice == 1 && !firstPathFinished)
							copyMaze[scaledRow - 1][scaledCol] = ' ';
						else if(choice == 2 && !firstPathFinished)
							copyMaze[scaledRow - 1][scaledCol] = 'X';
						break;
					case 'S':
						newMaze[scaledRow + 1][scaledCol] = ' ';
						if(choice == 1 && !firstPathFinished)
							copyMaze[scaledRow + 1][scaledCol] = ' ';
						else if(choice == 2 && !firstPathFinished)
							copyMaze[scaledRow + 1][scaledCol] = 'X';
						break;
					case 'E':
						newMaze[scaledRow][scaledCol + 1] = ' ';
						if(choice == 1 && !firstPathFinished)
							copyMaze[scaledRow][scaledCol + 1] = ' ';
						else if(choice == 2 && !firstPathFinished)
							copyMaze[scaledRow][scaledCol + 1] = 'X';
						break;
					case 'W':
						newMaze[scaledRow][scaledCol - 1] = ' ';
						if(choice == 1 && !firstPathFinished)
							copyMaze[scaledRow][scaledCol - 1] = ' ';
						else if(choice == 2 && !firstPathFinished)
							copyMaze[scaledRow][scaledCol - 1] = 'X';
						break;
				}
				
				carveMaze(newRow, newCol, choice);
			}
		}
		
		if(!moved && (choice == 1 || choice == 2) && !firstPathFinished)
		{
			cheeseY = scaledRow;
		    cheeseX = scaledCol;
			
		    firstPathFinished = true;
		}
	}
	
	private void adjustMaze() {
		
		int i, j, duplicateRow = 0, duplicateCol = 0;
		Random random = new Random();
		
		if(newHeight != height && newWidth != width)
		{
			duplicateRow = 2 * random.nextInt((newHeight - 5) / 2) + 2;
		    duplicateCol = 2 * random.nextInt((newWidth - 5) / 2) + 2;

		    // Temporary maze after duplicating one row
		    char[][] rowDuplicatedMaze = new char[height][newWidth];

		    // Copy rows up to and including duplicateRow
		    for (i = 0; i <= duplicateRow; i++)
		    {
		        for (j = 0; j < newWidth; j++)
		        {
		            rowDuplicatedMaze[i][j] = newMaze[i][j];
		        }
		    }

		    // Duplicate the selected row
		    for (j = 0; j < newWidth; j++)
		    {
		        rowDuplicatedMaze[duplicateRow + 1][j] = newMaze[duplicateRow][j];
		    }

		    // Shift remaining rows down
		    for (i = duplicateRow + 1; i < newHeight; i++)
		    {
		        for (j = 0; j < newWidth; j++)
		        {
		            rowDuplicatedMaze[i + 1][j] = newMaze[i][j];
		        }
		    }

		    // Copy columns up to and including duplicateCol
		    for (i = 0; i < height; i++)
		    {
		        for (j = 0; j <= duplicateCol; j++)
		        {
		            maze[i][j] = rowDuplicatedMaze[i][j];
		        }
		    }

		    // Duplicate the selected column
		    for (i = 0; i < height; i++)
		    {
		        maze[i][duplicateCol + 1] = rowDuplicatedMaze[i][duplicateCol];
		    }

		    // Shift remaining columns right
		    for (i = 0; i < height; i++)
		    {
		        for (j = duplicateCol + 1; j < newWidth; j++)
		        {
		            maze[i][j + 1] = rowDuplicatedMaze[i][j];
		        }
		    }
		}
		else if(newHeight == height && newWidth != width)
		{
			duplicateCol = 2 * random.nextInt((newWidth - 5) / 2) + 2;

		    for (i = 0; i < newHeight; i++)
		    {
		        for (j = 0; j <= duplicateCol; j++)
		        {
		            maze[i][j] = newMaze[i][j];
		        }
		    }

		    for (i = 0; i < newHeight; i++)
		    {
		        maze[i][duplicateCol + 1] = newMaze[i][duplicateCol];
		    }

		    for (i = 0; i < newHeight; i++)
		    {
		        for (j = duplicateCol + 1; j < newWidth; j++)
		        {
		            maze[i][j+1] = newMaze[i][j];
		        }
		    }
		}
		else if(newHeight != height && newWidth == width)
		{
			duplicateRow = 2 * random.nextInt((newHeight - 5) / 2) + 2;

		    for (i = 0; i <= duplicateRow; i++)
		    {
		        for (j = 0; j < newWidth; j++)
		        {
		            maze[i][j] = newMaze[i][j];
		        }
		    }

		    for (j = 0; j < newWidth; j++)
		    {
		        maze[duplicateRow + 1][j] = newMaze[duplicateRow][j];
		    }

		    for (i = duplicateRow + 1; i < newHeight; i++)
		    {
		        for (j = 0; j < newWidth; j++)
		        {
		            maze[i + 1][j] = newMaze[i][j];
		        }
		    }
		}
		else
		{
			maze = newMaze;
		}
	}
	
	private void punctureMaze() {
		int i, j, rand;
		
		for(i = 0; i < newHeight; i++)
		{
			for(j = 0; j < newWidth; j++)
			{
				rand = random.nextInt(99);
				
				if(copyMaze[i][j] == 'R')
				{
					if(0 <= rand && rand <= 76)
						copyMaze[i][j] = '#';
					else
						copyMaze[i][j] = ' ';
				}
			}
		}
	}
	
	private void blockMaze() {
		int i, j, rand;
		
		for(i = 0; i < newHeight; i++)
		{
			for(j = 0; j < newWidth; j++)
			{
				rand = random.nextInt(99);
				
				if(copyMaze[i][j] == 'X')
				{
					if(0 <= rand && rand <= 76)
						copyMaze[i][j] = ' ';
					else
						copyMaze[i][j] = '#';
				}
			}
		}
	}
}
