package de.noah.Entity;

import java.awt.Rectangle;

import de.noah.util.Config;
import de.noah.util.SoundManager;
import de.noah.util.SpriteManager;

public class Bullet extends Entity {
	
	public Bullet(SoundManager soundEffectManager, int x , int y) {
		super(soundEffectManager);
		this.sprite = SpriteManager.bulletSprite;
		this.width = (int) (Config.TILE_SIZE * 1.5);
		this.height = (int) (Config.TILE_SIZE * 1.5);
		this.hitBox = new Rectangle((int)(7 * 4.5),(int)(4 * 4.5),(int)(1 * 4.5),(int)(4 * 4.5));
		this.x = x;
		this.y = y;
	}
	
	public void update() {
		this.y -= 4;
	}
}
