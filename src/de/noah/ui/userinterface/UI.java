package de.noah.ui.userinterface;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

import de.noah.core.GameLoop;
import de.noah.util.Config;

public class UI {
	
	private GameLoop gameLoop;
	private Font monospaced_35;
	private Graphics2D g2;
	private BufferedImage [] sprites;

	
	public UI(GameLoop gameLoop, BufferedImage[] sprites, BufferedImage[] spaceSprites) {
		this.gameLoop = gameLoop;
		this.sprites = sprites;
		monospaced_35 = new Font("Monospaced", Font.BOLD, 35);
	}

	
	public void draw(Graphics2D g2) {
		this.g2 = g2;
		g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		drawTopBar();
	}
	
	private void drawTopBar() {
		// DRAW UI TOP
		g2.setColor(Color.white);
		g2.fillRect(0, 48, Config.SCREEN_WIDTH - 1, 1);
		g2.drawRect(0, 48, Config.SCREEN_WIDTH - 1, 1);

		// DRAW PLAYER SCORE
		g2.setFont(monospaced_35);
		String score = Integer.toString(gameLoop.getPlayerScore());

		g2.setColor(Color.red);
		g2.drawString("Score:" + score, 22, 38);

		g2.setColor(Color.white);
		g2.drawString("Score:" + score, 20, 36);

		// DRAW PLAYERLIVES
		int offSet = 14 * Config.TILE_SIZE;
		for (int i = 0; i < gameLoop.getPlayerLive(); i++) {
			g2.drawImage(sprites[0], offSet, 4, Config.TILE_SIZE, Config.TILE_SIZE, null);
			offSet -= Config.TILE_SIZE;
		}
	}

}
