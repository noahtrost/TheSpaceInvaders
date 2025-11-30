package de.noah.entity;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import de.noah.util.Config;

public class Bullet extends Entity {
	
	public Bullet(int speed, int x , int y, BufferedImage sprite) {
		super(speed);
		setSprite(sprite);
		setWidth((int) (Config.TILE_SIZE * 1.5));
		setHeight((int) (Config.TILE_SIZE * 1.5));
		setHitBox(new Rectangle((int)(7 * 4.5),(int)(4 * 4.5),(int)(1 * 4.5),(int)(4 * 4.5)));
		setX(x);
		setY(y);
	}
	
	public void update() {
		setY(getY() - getSpeed());
	}
}
