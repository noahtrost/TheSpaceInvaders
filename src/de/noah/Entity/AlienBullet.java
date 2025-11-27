package de.noah.Entity;

import de.noah.util.SoundManager;
import de.noah.util.SpriteManager;

public class AlienBullet extends Bullet {

	public AlienBullet(SoundManager soundEffectManager, int x, int y) {
		super(soundEffectManager, x, y);
		this.sprite = SpriteManager.alienBulletSprite;
	}
	
	@Override
	public void update() {
		y += 4; 
	}
	
}
