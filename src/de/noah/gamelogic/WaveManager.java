package de.noah.gamelogic;

import java.util.LinkedList;

import de.noah.Entity.Alien;
import de.noah.Entity.AlienBullet;
import de.noah.util.Config;
import de.noah.util.SoundManager;

public class WaveManager {
	
	public static String direction = "left";
	public static boolean moveDown = false;
	public static int downFrame = 0;
	
	private LinkedList<Alien> aliens;
	private LinkedList<AlienBullet> alienBullets;
	private SoundManager soundEffectManager;
	
	public WaveManager(SoundManager soundEffectManager, LinkedList<Alien> aliens, LinkedList<AlienBullet> alienBullets) {
		this.soundEffectManager = soundEffectManager;
		this.aliens = aliens;
		this.alienBullets = alienBullets;
		
	}
	
	public void setWave(int level) {
		if(level == 1) {
			int alienColLim = 9;
			int alienRowLim = 3;
			int gapCounter = 0;
			int alienColOffset = Config.TILE_SIZE * 2;
			int alienRowOffset = Config.TILE_SIZE * 2;
			
			for(int alienRow = 0; alienRow < alienRowLim; alienRow++) {
				alienColOffset = Config.TILE_SIZE * 2;
				gapCounter = 0;
				for(int alienCol = 0; alienCol < alienColLim; alienCol++) {
					if(gapCounter == 3) {
						alienColOffset += Config.TILE_SIZE;
						gapCounter = 0;
					}
					int x = alienColOffset + alienCol * Config.TILE_SIZE;
					int y = alienRowOffset + alienRow * Config.TILE_SIZE;
					aliens.add(new Alien(soundEffectManager, x, y, aliens, alienBullets));
					gapCounter++;
				}
			}
			
		}
	}
	
	public void update() {
		if(Config.FRAMECOUNT >= downFrame) moveDown = false;
		checkDirection();
	}
	
	private void checkDirection() {
		for(int i = 0; i < aliens.size(); i++) {
			if(aliens.get(i).getX() <= 0) {
				WaveManager.direction = "right";
				WaveManager.downFrame = Config.FRAMECOUNT + 48;
				WaveManager.moveDown = true;
				return;
			}
			if(aliens.get(i).getX()+aliens.get(i).getWidth() >= Config.SCREEN_WIDTH) {
				WaveManager.direction = "left";
				WaveManager.downFrame = Config.FRAMECOUNT + 48;
				WaveManager.moveDown = true;
				return;
			}
		}
	}
	
}
