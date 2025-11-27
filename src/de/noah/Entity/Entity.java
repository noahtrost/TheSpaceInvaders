package de.noah.Entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import de.noah.util.Config;
import de.noah.util.SoundManager;

public abstract class Entity {
	
		protected int x;
		protected int y;
		protected int width;
		protected int height;
		protected int speed;
		protected Rectangle hitBox;
		protected BufferedImage sprite;
		protected SoundManager soundEffectManager;
		
		public Entity(SoundManager soundEffectManager) {
			this.soundEffectManager = soundEffectManager;
			this.width = Config.TILE_SIZE;
			this.height = Config.TILE_SIZE;
		}	
		
		public void setSprite(BufferedImage sprite) {
			this.sprite = sprite;
		}
		
		public int getWidth() {
			return width;
		}

		public int getHeight() {
			return height;
		}

		public int getX() {
			return x;
		}
		
		public int getY() {
			return y;
		}
		
		public Rectangle getHitbox() {
			return hitBox;
		}
		
		protected void playSoundEffect(int i) {
			soundEffectManager.setSound(i);
			soundEffectManager.play();
		}
		
		public void draw(Graphics2D g2) {
			g2.drawImage(sprite, x, y, width, height, null);
		}
}