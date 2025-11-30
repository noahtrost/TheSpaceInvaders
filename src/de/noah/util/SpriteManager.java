package de.noah.util;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class SpriteManager {

	private UtilityTool utilityTool;
	
	private BufferedImage [] playerSprites = new BufferedImage[3];
	private BufferedImage [] alienSprites = new BufferedImage[5];
	private BufferedImage [] uiSprites = new BufferedImage[1];
	private BufferedImage [] spaceSprites = new BufferedImage[6];


	public SpriteManager(UtilityTool utilityTool) {
		this.utilityTool = utilityTool;
	}
	
	public void setSprites() {
		
		try {
			playerSprites[0] = ImageIO.read(getClass().getResourceAsStream("/entity/ship.png"));
			playerSprites[0] = utilityTool.scaleImage(playerSprites[0], (int) (Config.TILE_SIZE * 1.5), (int) (Config.TILE_SIZE * 1.5));
			
			playerSprites[1] = ImageIO.read(getClass().getResourceAsStream("/entity/shiphit.png"));
			playerSprites[1] = utilityTool.scaleImage(playerSprites[1], (int) (Config.TILE_SIZE * 1.5), (int) (Config.TILE_SIZE * 1.5));
			
			playerSprites[2]= ImageIO.read(getClass().getResourceAsStream("/entity/bullet.png"));
			playerSprites[2] = utilityTool.scaleImage(playerSprites[2], (int) (Config.TILE_SIZE * 1.5), (int) (Config.TILE_SIZE * 1.5));
			
			alienSprites[0] = ImageIO.read(getClass().getResourceAsStream("/entity/alien.png"));
			alienSprites[0] = utilityTool.scaleImage(alienSprites[0], Config.TILE_SIZE , Config.TILE_SIZE);
			
			alienSprites[1] = ImageIO.read(getClass().getResourceAsStream("/entity/alien-cyan.png"));
			alienSprites[1] = utilityTool.scaleImage(alienSprites[1], Config.TILE_SIZE , Config.TILE_SIZE);
			
			alienSprites[2] = ImageIO.read(getClass().getResourceAsStream("/entity/alien-yellow.png"));
			alienSprites[2] = utilityTool.scaleImage(alienSprites[2], Config.TILE_SIZE , Config.TILE_SIZE);
			
			alienSprites[3] = ImageIO.read(getClass().getResourceAsStream("/entity/alien-magenta.png"));
			alienSprites[3] = utilityTool.scaleImage(alienSprites[3], Config.TILE_SIZE , Config.TILE_SIZE);
			
			alienSprites[4] = ImageIO.read(getClass().getResourceAsStream("/entity/alienBullet.png"));
			alienSprites[4] = utilityTool.scaleImage(alienSprites[4], Config.TILE_SIZE , Config.TILE_SIZE);
			
			uiSprites[0] = ImageIO.read(getClass().getResourceAsStream("/entity/heart.png"));
			uiSprites[0] = utilityTool.scaleImage(uiSprites[0], Config.TILE_SIZE , Config.TILE_SIZE);
			
			spaceSprites[0] = ImageIO.read(getClass().getResourceAsStream("/space/space_1.png"));
			spaceSprites[0] = utilityTool.scaleImage(spaceSprites[0], Config.BG_TILE_SIZE , Config.BG_TILE_SIZE); 
			
			spaceSprites[1] = ImageIO.read(getClass().getResourceAsStream("/space/space_2.png"));
			spaceSprites[1] = utilityTool.scaleImage(spaceSprites[1], Config.BG_TILE_SIZE , Config.BG_TILE_SIZE); 
			
			spaceSprites[2] = ImageIO.read(getClass().getResourceAsStream("/space/space_3.png"));
			spaceSprites[2] = utilityTool.scaleImage(spaceSprites[2], Config.BG_TILE_SIZE , Config.BG_TILE_SIZE); 
			
			spaceSprites[3] = ImageIO.read(getClass().getResourceAsStream("/space/space_4.png"));
			spaceSprites[3] = utilityTool.scaleImage(spaceSprites[3], Config.BG_TILE_SIZE , Config.BG_TILE_SIZE); 
			
			spaceSprites[4] = ImageIO.read(getClass().getResourceAsStream("/space/space_5.png"));
			spaceSprites[4] = utilityTool.scaleImage(spaceSprites[4], Config.BG_TILE_SIZE , Config.BG_TILE_SIZE); 
			
			spaceSprites[5] = ImageIO.read(getClass().getResourceAsStream("/space/space_6.png"));
			spaceSprites[5] = utilityTool.scaleImage(spaceSprites[5], Config.BG_TILE_SIZE , Config.BG_TILE_SIZE); 
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public BufferedImage[] getPlayerSprites() {
		return playerSprites;
	}


	public BufferedImage [] getUISprites() {
		return uiSprites;
	}
	
	public BufferedImage[] getAlienSprites() {
		return alienSprites;
	}

	public BufferedImage[] getSpaceSprites() {
		return spaceSprites;
	}

}
