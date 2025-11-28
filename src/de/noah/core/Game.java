package de.noah.core;

import java.util.LinkedList;

import de.noah.Entity.Alien;
import de.noah.Entity.AlienBullet;
import de.noah.Entity.Bullet;
import de.noah.Entity.Player;
import de.noah.gamelogic.CollisionDetection;
import de.noah.gamelogic.WaveManager;
import de.noah.ui.frame.GamePanel;
import de.noah.ui.frame.GameWindow;
import de.noah.ui.userinterface.UI;
import de.noah.util.Config;
import de.noah.util.InputHandler;
import de.noah.util.SoundManager;
import de.noah.util.SpriteManager;

public class Game implements Runnable {

	// GAME-LOOP SETTIING
	private final int FPS = 60;
	private final double NS_PER_FRAME = 1_000_000_000.0 / FPS;
	private boolean running = false;

	// PLAYERSCORE
	public static int playerScore = 0;

	// PLAYERLIVES
	public static int playerLive = 3;

	// GAMEWINDOW
	private GameWindow gameWindow;

	// GAMEPANEL
	private GamePanel gamePanel;

	// THREAD for GAME-LOGIC
	private Thread game;

	// PLAYER
	private Player player;

	// PLAYERBULLETS
	private LinkedList<Bullet> playerBullets = new LinkedList<>();
	private LinkedList<Bullet> removePlayerBullets = new LinkedList<>();

	// ALIENS
	private LinkedList<Alien> aliens = new LinkedList<>();
	private LinkedList<Alien> removeAliens = new LinkedList<>();

	// ALIENBULLETS
	private LinkedList<AlienBullet> alienBullets = new LinkedList<>();
	private LinkedList<AlienBullet> removeAlienBullets = new LinkedList<>();

	// SPRITEMANAGER
	private SpriteManager spriteManager = new SpriteManager();;

	// INPUTHANDLER
	private InputHandler inputHandler = new InputHandler();

	// SOUNDMANAGER
	private SoundManager soundManager = new SoundManager();
	private SoundManager soundEffectManager = new SoundManager();

	// WAVEMANAGER
	private WaveManager waveManager = new WaveManager(soundEffectManager, aliens, alienBullets);

	// UI
	private UI ui = new UI();

	// CONSTRUCTOR
	public Game(GamePanel gamePanel, GameWindow gameWindow) {
		this.gamePanel = gamePanel;
		this.gameWindow = gameWindow;
	}

	// SETUP FOR GAME
	public void setupGame() {

		// CREATING THE THREAD THE GAME RUNS IN
		game = new Thread(this);
		
		// SETTING SPRITES
		spriteManager.setSprites();

		// CREATING PLAYER ENTITY
		player = new Player(soundEffectManager, inputHandler, playerBullets);

		// CREATING WAVES
		waveManager.setWave(1);

		// GIVING GAMEPANAL ENTITYS AND UI
		gamePanel.addPlayer(player);
		gamePanel.addPlayerBullets(playerBullets);
		gamePanel.addAliens(aliens);
		gamePanel.addAlienBullets(alienBullets);
		gamePanel.addUI(ui);
		
		//GIVING GAMEPANEL KEYLISTENER AND MAKE IT FOCUSABLE TO HANDLE INPUTS
		gamePanel.addKeyListener(inputHandler);
		gamePanel.setFocusable(true);

		// MAKE WINDOW VISIBLE AFTER EVERTHING IS SETUP - PANEL DRAWS NOW
		gameWindow.setVisible(true);
		
		//PLAY MUSIC
		playMainMusic();
	}
	
	// START GAME AFTER SETUP IS COMPLETE - FROM MAIN METHODE
	public void startGame() {
			running = true;
			game.start();
		}
	
	// GAME LOOP - CALL UPDATE/DRAW 60 times per Second
		@Override
		public void run() {

			// TIMER FOR FPS
			long timer = 0;
			int counter = 0;

			// LOOP
			long currentTime;
			long lastTime = System.nanoTime();
			double acc = 0.0;

			while (running) {
				currentTime = System.nanoTime();
				timer += (currentTime - lastTime);
				acc += (currentTime - lastTime) / NS_PER_FRAME;
				if (acc > 1.0) {
					update();
					draw();
					acc = 0.0;
					counter++;
					Config.FRAMECOUNT++;
				}
				lastTime = currentTime;

				if (timer > 1_000_000_000) {
					System.out.println(counter);
					counter = 0;
					timer = 0;
				}

			}

		}

	private void playMainMusic() {
		soundManager.setSound(8);
		soundManager.play();
		soundManager.loop();
	}

	private boolean gameStop() {
		if (playerLive <= 0) {
			System.out.println("No more lifes!");
			return true;
		}

		for (Alien a : aliens) {
			if (a.getY() >= Config.SCREEN_HEIGHT - Config.TILE_SIZE) {
				System.out.println("Aliens escaped!");
				return true;
			}
		}

		for (Alien a : aliens) {
			if (CollisionDetection.collision(a, player)) {
				playerLive = 0;
				System.out.println("Explosion!");
				return true;
			}
		}
		return false;
	}

	private boolean winCondition() {
		return (aliens.isEmpty());
	}

	private void mark() {
		for (Bullet b : playerBullets) {
			for (Alien a : aliens) {
				if (CollisionDetection.collision(a, b)) {
					removeAliens.add(a);
					removePlayerBullets.add(b);
					break;
				}
			}
			if (b.getY() < Config.TILE_SIZE) {
				removePlayerBullets.add(b);
			}
		}

		for (AlienBullet b : alienBullets) {
			if (CollisionDetection.collision(player, b)) {
				removeAlienBullets.add(b);
			}
		}
	}

	private void sweep() {
		playerScore += removeAliens.size() * 10;
		if (aliens.removeAll(removeAliens)) {
			soundEffectManager.setSound(2);
			soundEffectManager.play();
		}

		if (alienBullets.removeAll(removeAlienBullets)) {
			player.hit = true;
			player.hitFrame = Config.FRAMECOUNT + 60;
			soundEffectManager.setSound(5);
			soundEffectManager.play();
			playerLive--;
		}

		playerBullets.removeAll(removePlayerBullets);

		removeAliens.clear();
		removePlayerBullets.clear();
		removeAlienBullets.clear();
	}

	private void update() {

		// ___UPDATE ENTITYS____

		// UPDATE PLAYER
		player.update();

		// UPDATE PLAYERBULLETS
		playerBullets.forEach(Bullet::update);

		// UPDATE AlienBULLETS
		alienBullets.forEach(AlienBullet::update);

		// UPDATE ALIENWAVE
		waveManager.update();

		// UPDATE ALIENS
		aliens.forEach(Alien::update);

		mark();
		sweep();

		if (gameStop() || winCondition()) {
			if (winCondition()) {
				System.out.println("You Won!");
				soundEffectManager.setSound(7);
				soundEffectManager.play();
				soundManager.stop();
				running = false;
			} else {
				System.out.println("You Lost!");
				soundEffectManager.setSound(6);
				soundEffectManager.play();
				soundManager.stop();
				running = false;
			}
		}
	}

	private void draw() {
		gamePanel.repaint();
	}
}
