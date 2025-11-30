package de.noah.entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.LinkedList;

import de.noah.util.Config;

public class Player extends Entity {
	
	private final LinkedList<Bullet> playerBullets;
	private final BufferedImage[] sprites;

	private boolean leftPressed, rightPressed, spacePressed;
	private int shootCoolDown = 20;
	private boolean hit = false;
	private int hitCoolDownFrame;
	private boolean shotFired = false;

	public void setLeftPressed(boolean leftPressed) {
		this.leftPressed = leftPressed;
	}

	public void setRightPressed(boolean rightPressed) {
		this.rightPressed = rightPressed;
	}

	public void setSpacePressed(boolean spacePressed) {
		this.spacePressed = spacePressed;
	}

	public void setHit(boolean hit) {
		this.hit = hit;
	}

	public void setHitCoolDownFrame(int hitCoolDownFrame) {
		this.hitCoolDownFrame = hitCoolDownFrame;
	}

	public boolean isShotFired() {
		return shotFired;
	}

	public void setShotFired(boolean shotFired) {
		this.shotFired = shotFired;
	}

	public Player(int speed, LinkedList<Bullet> playerBullets, BufferedImage[] sprites) {
		super(speed);
		this.sprites = sprites;
		this.playerBullets = playerBullets;
		setWidth((int) (Config.TILE_SIZE * 1.5));
		setHeight((int) (Config.TILE_SIZE * 1.5));
		setHitBox(new Rectangle((int) (8 * 1.5), (int) (20 * 1.5), (int) (32 * 1.5), (int) (28 * 1.5)));
		setSprite(sprites[0]);
		setDefaultPosValues();
	}

	private void setDefaultPosValues() {
		setX(Config.SCREEN_WIDTH / 2 - getWidth() / 2);
		setY(Config.SCREEN_HEIGHT - Config.TILE_SIZE * 2);
	}

	private void shoot() {
		playerBullets.add(new Bullet(4, getX(), getY() - getHeight() / 2, sprites[2]));
		setShotFired(true);
	}

	private void hitSpriteAnimation(int frameCount) {

		int remaining = hitCoolDownFrame - frameCount;

		if (remaining <= 0) {
			hit = false;
			setSprite(sprites[0]);
			return;
		}

		int phase = remaining / 10;
		setSprite((phase % 2 == 0) ? sprites[0] : sprites[1]);
	}

	private void handlePlayerInput() {
		if (leftPressed && getX() > 0) {
			setX(getX() - getSpeed());
		}
		if (rightPressed && getX() + getWidth() < Config.SCREEN_WIDTH) {
			setX(getX() + getSpeed());
		}
		if (spacePressed && shootCoolDown >= 20) {
			shoot();
			shootCoolDown = 0;
		}
	}

	public void update(int frameCount) {
		if (hit)
			hitSpriteAnimation(frameCount);
		handlePlayerInput();
		shootCoolDown++;
	}
}
