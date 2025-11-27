package de.noah.util;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class SpriteManager {

	public static BufferedImage playerSprite;
	public static BufferedImage playerHitSprite;
	public static BufferedImage alienSprite;
	public static BufferedImage alienSprite2;
	public static BufferedImage alienSprite3;
	public static BufferedImage alienSprite4;
	public static BufferedImage bulletSprite;
	public static BufferedImage alienBulletSprite;
	public static BufferedImage heartSprite;
	
	public void setSprites() {
		
		try {
			playerSprite = ImageIO.read(getClass().getResourceAsStream("/entity/ship.png"));
			playerHitSprite = ImageIO.read(getClass().getResourceAsStream("/entity/shiphit.png"));
			bulletSprite = ImageIO.read(getClass().getResourceAsStream("/entity/bullet.png"));
			alienBulletSprite = ImageIO.read(getClass().getResourceAsStream("/entity/alienBullet.png"));
			alienSprite = ImageIO.read(getClass().getResourceAsStream("/entity/alien.png"));
			alienSprite2 = ImageIO.read(getClass().getResourceAsStream("/entity/alien-cyan.png"));
			alienSprite3 = ImageIO.read(getClass().getResourceAsStream("/entity/alien-yellow.png"));
			alienSprite4 = ImageIO.read(getClass().getResourceAsStream("/entity/alien-magenta.png"));
			heartSprite = ImageIO.read(getClass().getResourceAsStream("/entity/heart.png"));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
