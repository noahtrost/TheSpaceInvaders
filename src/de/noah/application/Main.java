package de.noah.application;

import de.noah.core.Game;
import de.noah.ui.GamePanel;
import de.noah.ui.GameWindow;
import de.noah.util.SpriteManager;

public class Main {

	public static void main(String [] args) {
		
		//PANEL CREATION
		GamePanel gamePanel = new GamePanel();
		
		//WINDOW CREATION
		@SuppressWarnings("unused")
		GameWindow gameWindow = new GameWindow(gamePanel);
		
		//SPRITE MANAGER CREATION
		SpriteManager spriteManager = new SpriteManager();
		
		//GAME CREATION
		Game spaceInvaders = new Game(gamePanel, gameWindow, spriteManager);
		spaceInvaders.setupGame();
		spaceInvaders.startGame();
		
	}
	
}
