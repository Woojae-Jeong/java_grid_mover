package main.java.grid;

import java.util.Map;

public class GridMover {
	private int row;
	private int col;
	private int height;
	private int width;
	private int[][] map;
	private static int[] dr = {-1, 1, 0, 0, -1, -1, 1, 1};
	private static int[] dc = {0, 0, -1, 1, -1, 1, -1, 1};
	
	public GridMover (int height, int width) {
		this(height, width, 0, 0);
	}
	
	public GridMover (int height, int width, int row, int col) {
		this.row = row;
		this.col = col;
		this.height = height;
		this.width = width;
		this.map = new int[height][width];
	}
	
	public int[] getPosition() {
		return new int[] {row, col};
	}
	
	public void move(String command) {
		int direction = getDirection(command);
		
		int currentRow = row + dr[direction];
		int currentCol = col + dc[direction];
		
		if (isIn(currentRow, currentCol)) {
			this.row = currentRow;
			this.col = currentCol;
		}
	}
	
	public void moveAll(String[] commands) {
		for (int i = 0 ; i < commands.length; i++ ) {
			move(commands[i]);
		}
	}
	
	private int getDirection(String command) {
		int direction = 0;
		switch (command) {
		case "U":
			direction = 0;
			break;
		case "D":
			direction = 1;
			break;
		case "L":
			direction = 2;
			break;
		case "R":
			direction = 3;
			break;
		case "UL":
			direction = 4;
			break;
		case "UR":
			direction = 5;
			break;
		case "DL":
			direction = 6;
			break;
		case "DR":
			direction = 7;
			break;
		}
		
		return direction;
	}
	
	private boolean isIn(int row, int col) {
		return 0<=row && row < height && 0<col && col < width; 
	}
	
}
