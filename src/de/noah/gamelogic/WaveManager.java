package de.noah.gamelogic;

import java.awt.image.BufferedImage;
import java.util.LinkedList;
import java.util.Random;

import de.noah.entity.Alien;
import de.noah.entity.AlienBullet;
import de.noah.util.Config;

public class WaveManager {

	private String direction = "left";
	private boolean moveDown = false;
	private int downFrame = 0;

	private final LinkedList<Alien> aliens;
	private final LinkedList<AlienBullet> alienBullets;
	private final LinkedList<Alien> addCopysForSwarms = new LinkedList<>();
	private final LinkedList<Alien> uselessCopys = new LinkedList<>();

	private BufferedImage[] sprites;
	private static Random rand = new Random();;

	public WaveManager(LinkedList<Alien> aliens, LinkedList<AlienBullet> alienBullets, BufferedImage[] sprites) {
		this.aliens = aliens;
		this.alienBullets = alienBullets;
		this.sprites = sprites;
	}

	public void setWave(int level) {
		if (level == 1) {
			int alienColLim = 9;
			int alienRowLim = 3;
			int gapCounter = 0;
			int alienColOffset = Config.TILE_SIZE * 2;
			int alienRowOffset = Config.TILE_SIZE * 2;

			for (int alienRow = 0; alienRow < alienRowLim; alienRow++) {
				alienColOffset = Config.TILE_SIZE * 2;
				gapCounter = 0;
				for (int alienCol = 0; alienCol < alienColLim; alienCol++) {
					if (gapCounter == 3) {
						alienColOffset += Config.TILE_SIZE;
						gapCounter = 0;
					}
					int x = alienColOffset + alienCol * Config.TILE_SIZE;
					int y = alienRowOffset + alienRow * Config.TILE_SIZE;
					aliens.add(new Alien(1, x, y, alienBullets, sprites));
					gapCounter++;
				}
			}

		}
		if (level == 0) {
			aliens.add(new Alien(1, Config.TILE_SIZE, Config.TILE_SIZE, alienBullets, sprites));
		}
	}

	public void update(int frameCount, int playerX) {
		checkDirection(frameCount);
		
		
		for (Alien a : aliens) {
			if(a.isUselessCopy() || a.isCopy() && a.getRealAlien() == null) {
				uselessCopys.add(a);
				continue;
			}
			int randInt = rand.nextInt(10001);
			
			boolean shouldMoveDown = moveDown && frameCount < downFrame;
			
			
			boolean canShot = noAlienUnderCurrentAlien(a) && !a.isCopy();
			if (canShot) {
				if (randInt % 100 != 0) {
					canShot = false;
				}
			}
			
			
			if (randInt < 30) {
				if (a.getAlienCopy() == null && !a.isCopy()) {
					Alien copy = new Alien(a);
					addCopysForSwarms.add(copy);
					a.setSwarmStart(true);
				}
			}

			a.update(shouldMoveDown, direction, canShot, playerX);
		}
		
		for(Alien a : addCopysForSwarms) {
			aliens.addFirst(a);
		}
		addCopysForSwarms.clear();
		if(aliens.removeAll(uselessCopys)) {
			System.out.println("USELESS");
		}
	}

	private boolean noAlienUnderCurrentAlien(Alien a) {

		// SPACE UNDERNEATH CURRENT ALIEN
		int left = a.getX() + 10;
		int right = a.getX() + a.getWidth() - 10;
		int top = a.getY() + a.getHeight() + 10;
		int bottom = Config.SCREEN_HEIGHT;

		// OTHER ALIENS
		for (Alien other : aliens) {
			if (a == other)
				continue;
			int otherLeft = other.getX();
			int otherRight = other.getX() + other.getWidth();
			int otherTop = other.getY();
			int otherBottom = other.getY() + other.getHeight();

			if (!(left > otherRight || right < otherLeft || top > otherBottom || bottom < otherTop)) {
				return false;
			}
		}
		return true;
	}

	private void checkDirection(int frameCount) {
		for (int i = 0; i < aliens.size(); i++) {
			if (aliens.get(i).getX() <= 0) {
				direction = "right";
				downFrame = frameCount + 48;
				moveDown = true;
				return;
			}
			if (aliens.get(i).getX() + aliens.get(i).getWidth() >= Config.SCREEN_WIDTH) {
				direction = "left";
				downFrame = frameCount + 48;
				moveDown = true;
				return;
			}
		}
	}

}
