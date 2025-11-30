package de.noah.entity;

import java.awt.image.BufferedImage;

public class AlienBullet extends Bullet {

	public AlienBullet(int speed, int x, int y, BufferedImage sprite) {
		super(speed, x, y, sprite);
	}
	
	@Override
	public void update() {
		setY(getY() + getSpeed());
	}
	
}
