package de.noah.entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import de.noah.util.Config;

public abstract class Entity {
	
		private int x;
		private int y;
		private int width;
		private int height;
		private int speed;
		private Rectangle hitBox;
		private BufferedImage sprite;
		
		public Entity(int speed) {
			this.width = Config.TILE_SIZE;
			this.height = Config.TILE_SIZE;
			this.speed = speed;
		}	
		
		protected int getSpeed() {
			return speed;
		}

		protected void setSpeed(int speed) {
			this.speed = speed;
		}

		public Rectangle getHitBox() {
			Rectangle copy = hitBox;
			return copy;
		}

		public void setHitBox(Rectangle hitBox) {
			this.hitBox = hitBox;
		}

		protected BufferedImage getSprite() {
			return sprite;
		}

		protected void setX(int x) {
			this.x = x;
		}

		protected void setY(int y) {
			this.y = y;
		}

		protected void setWidth(int width) {
			this.width = width;
		}

		protected void setHeight(int height) {
			this.height = height;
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
		
		
		public void draw(Graphics2D g2) {
			g2.drawImage(sprite, x, y, width, height, null);
		}
}