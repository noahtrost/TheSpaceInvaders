package de.noah.Entity;


import java.awt.Rectangle;
import java.util.LinkedList;
import java.util.Random;

import de.noah.gamelogic.WaveManager;
import de.noah.util.Config;
import de.noah.util.SoundManager;
import de.noah.util.SpriteManager;


public class Alien extends Entity {

	private static final int speed = 1;
	private LinkedList<Alien> aliens;
	private static LinkedList<AlienBullet> alienBullets;
	
	private static Random rand = new Random();
	
	public Alien(SoundManager soundEffectManager, int x, int y, LinkedList<Alien> aliens, LinkedList<AlienBullet> alienBullets) {
		super(soundEffectManager);
		this.x = x;
		this.y = y;
		this.hitBox = new Rectangle(8,4,32,40);
		setRandomSprite();
		this.aliens = aliens;
		Alien.alienBullets = alienBullets;
	}
	
	private void setRandomSprite() {
		int randInt = rand.nextInt(4);
		if(randInt == 0) {
			this.sprite = SpriteManager.alienSprite;
			return;
		}
		if(randInt == 1) {
			this.sprite = SpriteManager.alienSprite2;
			return;
		}
		if(randInt == 2) {
			this.sprite = SpriteManager.alienSprite3;
			return;
		}
		if(randInt == 3) {
			this.sprite = SpriteManager.alienSprite4;
			return;
		}
	}

	private void moveSideWays() {
		if(WaveManager.direction.equals("left")) {
			this.x -= speed;
		}
		if(WaveManager.direction.equals("right")) {
			this.x += speed;
		}
	}
	
	private void moveDownWards() {
			this.y += speed;
	}
	
	private void shoot() {
			alienBullets.add(new AlienBullet(soundEffectManager,x,y));
		}

	
	private boolean noAlienUnderMe() {
		
		//SPACE UNDERNEATH CURRENT ALIEN
		int left = x + 10;
		int right = x + width - 10;
		int top = y + this.height + 10;
		int bottom = Config.SCREEN_HEIGHT;
		
		//OTHER ALIENS
		for(Alien other : aliens) {
			if(this == other) continue;
			int otherLeft = other.x;
			int otherRight = other.x + other.width;
			int otherTop = other.y;
			int otherBottom = other.y + other.height;
			
			if(!(left > otherRight || right < otherLeft || top > otherBottom || bottom < otherTop)) {
				return false;
			}
		}
		return true;
	}
	
	
	public void update() {
		if(WaveManager.moveDown && Config.FRAMECOUNT < WaveManager.downFrame) {
			moveDownWards();
		}
		moveSideWays();
		if(noAlienUnderMe()) {
			int randInt = rand.nextInt(100);
			if(randInt == 0) {
				shoot();
			}
		}
	}
}
