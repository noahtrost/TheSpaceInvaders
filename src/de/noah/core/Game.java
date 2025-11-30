package de.noah.core;

import de.noah.ui.frame.GamePanel;
import de.noah.ui.frame.GameWindow;
import de.noah.util.InputHandler;


public class Game {

	// GAMEWINDOW
	private GameWindow gameWindow;

	// GAMEPANEL
	private GamePanel gamePanel;

	// GAMELOOP
	private GameLoop gameLoop ;
	
	// THREAD for GAME-LOGIC
	private Thread game;

	// INPUTHANDLER
	private InputHandler inputHandler = new InputHandler();
	
	// CONSTRUCTOR
	public Game(GamePanel gamePanel, GameWindow gameWindow) {
		this.gamePanel = gamePanel;
		this.gameWindow = gameWindow;
	}

	// SETUP FOR GAME
	public void setupGame() {
		
		// CREATING GAMELOOP AND SETTING IT UP
		gameLoop = new GameLoop(gamePanel, inputHandler);
		gameLoop.setUpGameLoop();
		
		// CREATING THE THREAD THE GAME RUNS IN
		game = new Thread(gameLoop);

		// GIVING GAMEPANEL KEYLISTENER AND MAKE IT FOCUSABLE TO HANDLE INPUTS
		gamePanel.addKeyListener(inputHandler);
		gamePanel.setFocusable(true);

		// MAKE WINDOW VISIBLE AFTER EVERTHING IS SETUP - PANEL DRAWS NOW
		gameWindow.setVisible(true);

	}

	// START GAME AFTER SETUP IS COMPLETE - FROM MAIN METHODE
	public void startGame() {
		gameLoop.setRunning(true);
		game.start();
	}
}
