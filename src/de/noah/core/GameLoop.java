package de.noah.core;

import java.util.LinkedList;

import de.noah.entity.Alien;
import de.noah.entity.AlienBullet;
import de.noah.entity.Bullet;
import de.noah.entity.Player;
import de.noah.gamelogic.CollisionDetection;
import de.noah.gamelogic.WaveManager;
import de.noah.ui.frame.GamePanel;
import de.noah.ui.userinterface.UI;
import de.noah.util.Config;
import de.noah.util.InputHandler;
import de.noah.util.SoundManager;
import de.noah.util.SpriteManager;
import de.noah.util.UtilityTool;

public class GameLoop implements Runnable {

	// GAME-LOOP SETTIING
	private static final int FPS = 60;
	private static final double NS_PER_FRAME = 1_000_000_000.0 / FPS;
	private int frameCount = 0;
	private boolean running = false;

	// GAMEPANEL
	private GamePanel gamePanel;
	
	// INPUTHANDLER
	InputHandler inputHandler;

	// PLAYERSCORE
	private int playerScore = 0;

	// PLAYERLIVES
	private int playerLive = 3;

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

	//UTILITYTOOL
	UtilityTool utilityTool = new UtilityTool();
	
	// SPRITEMANAGER
	private SpriteManager spriteManager = new SpriteManager(utilityTool);

	// SOUNDMANAGER
	private SoundManager soundManager = new SoundManager();
	private SoundManager soundEffectManager = new SoundManager();

	// WAVEMANAGER
	private WaveManager waveManager;

	// UI
	private UI ui;

	public void setRunning(boolean running) {
		this.running = running;
	}

	public int getPlayerScore() {
		return playerScore;
	}

	public int getPlayerLive() {
		return playerLive;
	}
	
	private void setPlayerInputs() {
		if (inputHandler.leftPressed) {
			player.setLeftPressed(true);
		}
		if (inputHandler.rightPressed) { 
			player.setRightPressed(true);
		}
		if (inputHandler.spacePressed) {
			player.setSpacePressed(true);
		}
	}
	
	private void setPlayerInputsFalse() {
		player.setLeftPressed(false);
		player.setRightPressed(false);
		player.setSpacePressed(false);
	}
	
	public GameLoop(GamePanel gamePanel, InputHandler inputHandler) {
		this.gamePanel = gamePanel;
		this.inputHandler = inputHandler;
	}

	public void setUpGameLoop() {
		// SETTING SPRITES
		spriteManager.setSprites();
		
		//CREATING UI AND WAVEMANAGER AFTER SPRITES READY
		ui = new UI(this, spriteManager.getUISprites(), spriteManager.getSpaceSprites());
		waveManager = new WaveManager(aliens, alienBullets, spriteManager.getAlienSprites());

		// CREATING PLAYER ENTITY
		player = new Player(4, playerBullets, spriteManager.getPlayerSprites());

		// CREATING WAVES
		waveManager.setWave(1);

		// GIVING GAMEPANAL ENTITYS AND UI
		gamePanel.addPlayer(player);
		gamePanel.addPlayerBullets(playerBullets);
		gamePanel.addAliens(aliens);
		gamePanel.addAlienBullets(alienBullets);
		gamePanel.addUI(ui);

		// PLAY MUSIC
		playMainMusic();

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
			acc += (currentTime - lastTime) / GameLoop.NS_PER_FRAME;
			if (acc > 1.0) {
				update();
				draw();
				acc = 0.0;
				counter++;
				frameCount++;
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

	public void playMainMusic() {
		soundManager.setSound(8);
		soundManager.play();
		soundManager.loop();
	}

	private boolean gameStop() {
		if (getPlayerLive() <= 0) {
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
					if(a.getAlienCopy() != null) {
						a.getAlienCopy().setRealAlien(null);
					}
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
		playerScore = getPlayerScore() + removeAliens.size() * 10;
		if (aliens.removeAll(removeAliens)) {
			soundEffectManager.playSoundEffect(2);
		}

		if (alienBullets.removeAll(removeAlienBullets)) {
			soundEffectManager.playSoundEffect(5);
			player.setHit(true);
			player.setHitCoolDownFrame(frameCount + 60);
			playerLive = getPlayerLive() - 1;
		}

		playerBullets.removeAll(removePlayerBullets);

		removeAliens.clear();
		removePlayerBullets.clear();
		removeAlienBullets.clear();
	}

	public void update() {

		// PLAYER INPUTS
		setPlayerInputs();
		
		// PLAY SOUND IF PLAYER SHOOT
		if(player.isShotFired()){
			soundEffectManager.playSoundEffect(1);
			player.setShotFired(false);
		}
		
		// UPDATE PLAYER
		player.update(frameCount);

		// UPDATE PLAYERBULLETS
		playerBullets.forEach(Bullet::update);

		// UPDATE AlienBULLETS
		alienBullets.forEach(AlienBullet::update);

		// UPDATE ALIENWAVE AND ALIENS
		waveManager.update(frameCount, player.getX());


		// PLAYER INPUTS BACK TO DEFAULT
		setPlayerInputsFalse();
		
		// MARK COLLISIONS
		mark();
		
		// HANDLE COLLISIONS
		sweep();

		// CHECK WIN/LOSE CONDITIONS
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
