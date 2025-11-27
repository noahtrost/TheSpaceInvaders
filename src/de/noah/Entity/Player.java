package de.noah.Entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.LinkedList;

import de.noah.core.Game;
import de.noah.util.Config;
import de.noah.util.InputHandler;
import de.noah.util.SoundManager;
import de.noah.util.SpriteManager;

public class Player extends Entity {

	LinkedList<Bullet> playerBullets;
	InputHandler inputHandler; 
	private int shootCounter = 20;
	public boolean hit = false;
	public int hitFrame = 0;

	
	public Player(SoundManager soundEffectManager, InputHandler inputHandler, LinkedList<Bullet> playerBullets) {
		super(soundEffectManager);
		this.width = (int) (Config.TILE_SIZE * 1.5);
		this.height = (int) (Config.TILE_SIZE * 1.5);
		this.hitBox = new Rectangle((int)(8 * 1.5),(int)(20* 1.5),(int)(32 * 1.5),(int)(28 * 1.5));
		this.sprite = SpriteManager.playerSprite;
		this.inputHandler = inputHandler;
		this.playerBullets = playerBullets;
		this.soundEffectManager = soundEffectManager;
		this.setDefaultValues();
	}
	
	private void setDefaultValues() {
		this.x = Config.SCREEN_WIDTH/2 - width/2;
		this.y = Config.SCREEN_HEIGHT - Config.TILE_SIZE*2;
		this.speed = 4;
	}
	
	private void shoot() {
		playerBullets.add(new Bullet(soundEffectManager,x, y-height/2));
		if(Game.playerScore > 0) Game.playerScore -= 2d;		
		playSoundEffect(1);
	}	

	public void update() {
		if(hit) {
			if (Config.FRAMECOUNT < hitFrame -50){
				this.sprite = SpriteManager.playerHitSprite;
			} 
			else if (Config.FRAMECOUNT < hitFrame -40){
				this.sprite = SpriteManager.playerSprite;
			}
			else if (Config.FRAMECOUNT < hitFrame -30){
				this.sprite = SpriteManager.playerHitSprite;;
			}
			else if (Config.FRAMECOUNT < hitFrame -20){
				this.sprite = SpriteManager.playerSprite;;
			}
			else if (Config.FRAMECOUNT < hitFrame -10){
				this.sprite = SpriteManager.playerHitSprite;;
			}
			else {
				hit = false;
				this.sprite = SpriteManager.playerSprite;
			}

		}
		shootCounter++;
		if(inputHandler.leftPressed && x > 0) {
			this.x -= speed;
		}
		
		if (inputHandler.rightPressed && x + width < Config.SCREEN_WIDTH)
		{
			this.x += speed;
		}
		if (inputHandler.spacePressed && shootCounter >= 20) {
			shoot();
			shootCounter = 0;
		}
	}
	
	public void draw(Graphics2D g2) {
		g2.drawImage(sprite, x, y, width, height, null);
	}
}
