package de.noah.util;

public class Config {
	
	//TILE_SIZE IN 48x48 PIXEL
	public static final int TILE_SIZE = 48;
	
	// SCREEN DIMENSION IN TILE ROW/COLUMNS
	public static final int COLUMNS = 16;
	public static final int ROWS = 12;
	
	// SCREEN DIMENSION IN PIXEL
	public static final int SCREEN_WIDTH = TILE_SIZE * COLUMNS;
	public static final int SCREEN_HEIGHT = TILE_SIZE * ROWS;
	
	//FRAMECOUNTER
	public static int FRAMECOUNT = 0;
}
