package de.noah.entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.LinkedList;
import java.util.Random;

import de.noah.util.Config;

public class Alien extends Entity {

	private final LinkedList<AlienBullet> alienBullets;
	private BufferedImage[] sprites;
	private static Random rand = new Random();
	private boolean swarmStart = false;
	private boolean swarmEnd = false;
	private Alien alienCopy;
	private Alien realAlien;
	private boolean isCopy = false;
	private boolean uselessCopy = false;

	public Alien(int speed, int x, int y, LinkedList<AlienBullet> alienBullets, BufferedImage[] sprites) {
		super(speed);
		setX(x);
		setY(y);
		this.alienBullets = alienBullets;
		this.sprites = sprites;
		setRandomSprite();
		setHitBox(new Rectangle(8, 4, 32,40));
	}

	public Alien(Alien a) {
		super(a.getSpeed());
		setX(a.getX());
		setY(a.getY());
		this.alienBullets = null;
		this.isCopy = true;
		this.realAlien = a;
		setHitBox(null);
		a.setAlienCopy(this);
		this.sprites = null;
	}

	private void setRandomSprite() {
		int randInt = rand.nextInt(4);
		if (randInt == 0) {
			setSprite(sprites[0]);
			return;
		}
		if (randInt == 1) {
			setSprite(sprites[1]);
			return;
		}
		if (randInt == 2) {
			setSprite(sprites[2]);
			return;
		}
		if (randInt == 3) {
			setSprite(sprites[3]);
			return;
		}
	}

	private void moveSideWays(String direction) {
		if (direction.equals("left")) {
			setX(getX() - getSpeed());
		}
		if (direction.equals("right")) {
			setX(getX() + getSpeed());
		}
	}

	private void moveDownWards() {
		setY(getY() + getSpeed());
	}

	private void shoot() {
		alienBullets.add(new AlienBullet(4, getX(), getY(), sprites[4]));
	}

	public void update(boolean shouldMoveDown, String direction, boolean canShot, int playerX) {
		if (swarmStart) {
			startSwarming(playerX);
		} else if (swarmEnd) {
			returnAfterSwarming(this.alienCopy.getX());
		}

		else {

			if (shouldMoveDown) {
				moveDownWards();
			}
			moveSideWays(direction);
			if (canShot) {
				shoot();
			}

		}

	}

	private void returnAfterSwarming(int copyX) {
		int adjustedCopyX = copyX + Config.TILE_SIZE/2;
		moveTowardsTarget(adjustedCopyX, this.getAlienCopy().getY());
		if(getX() == this.getAlienCopy().getX() && getY() == this.getAlienCopy().getY()) {
			swarmEnd = false;
			getAlienCopy().uselessCopy = true;
		}
	}

	private void startSwarming(int playerX) {
		int adjustedPlayerX = playerX + (int) (Config.TILE_SIZE * 1.5 / 2);
		moveTowardsTarget(adjustedPlayerX, Config.SCREEN_HEIGHT - Config.TILE_SIZE*1);
		if(getY() >= Config.SCREEN_HEIGHT - Config.TILE_SIZE*2) {
			swarmStart = false;
			swarmEnd = true;
		}
	}

	private void moveTowardsTarget(int adjustedPositionX, int positionY) {
		int adjustedOwnX = getX()+ getWidth()/2;

		int diffX = adjustedOwnX - adjustedPositionX;
		int speedX = 0;
		
		// ALIEN LEFT FROM TARGET
		if (diffX < 0) {
			diffX *= -1;
			speedX = diffX / 50;

			// CLAMPING
			if (speedX < 1)
				speedX = 1;
			if (speedX > 4)
				speedX = 4;
		}

		// ALIEN RIGHT FROM TARGET
		else if (diffX > 0) {
			diffX *= -1;
			speedX = diffX / 50;

			// CLAMPING
			if (speedX < -4)
				speedX = -4;
			if (speedX > -1)
				speedX = -1;
		}
		
		int diffY = getY() - positionY;
		int speedY = 0;
		
		if (diffY < 0) {
			diffY *= -1;
			speedY = diffY / 50;

			// CLAMPING
			if (speedY < 1)
				speedY = 1;
			if (speedY > 4)
				speedY = 4;
		}

		// ALIEN LEFT FROM TARGET
		else if (diffY > 0) {
			diffY *= -1;
			speedY = diffY / 50;

			// CLAMPING
			if (speedY < -4)
				speedY = -4;
			if (speedY > -1)
				speedY = -1;
		}

		//CLAMPING
		setX(getX() + speedX);
		setY(getY() + speedY);
	}

	public void setSwarmStart(boolean swarmStart) {
		this.swarmStart = swarmStart;
	}

	public void setAlienCopy(Alien alienCopy) {
		this.alienCopy = alienCopy;
	}

	public Alien getAlienCopy() {
		return alienCopy;
	}

	public boolean isCopy() {
		return isCopy;
	}

	public void setCopy(boolean isCopy) {
		this.isCopy = isCopy;
	}

	public boolean isUselessCopy() {
		return uselessCopy;
	}

	public Alien getRealAlien() {
		return realAlien;
	}

	public void setRealAlien(Alien a) {
		this.realAlien = a;
	}

}
