package de.noah.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.util.LinkedList;

import javax.swing.JPanel;

import de.noah.Entity.Alien;
import de.noah.Entity.Bullet;
import de.noah.Entity.AlienBullet;
import de.noah.Entity.Player;
import de.noah.core.Game;
import de.noah.util.Config;
import de.noah.util.SpriteManager;

@SuppressWarnings("serial")
public class GamePanel extends JPanel {

	Player player;
	private LinkedList<Bullet> playerBullets;
	private LinkedList<AlienBullet> alienBullets;
	private LinkedList<Alien> aliens;
	private Font monospaced_35 = new Font("Monospaced", Font.BOLD, 35);

	public GamePanel() {
		setupGamePanel();
	}

	private void setupGamePanel() {
		this.setBackground(Color.black);
		this.setPreferredSize(new Dimension(Config.SCREEN_WIDTH, Config.SCREEN_HEIGHT));
	}

	public void addPlayer(Player player) {
		this.player = player;
	}

	public void addPlayerBullets(LinkedList<Bullet> playerBullets) {
		this.playerBullets = playerBullets;
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;

		g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		// DRAW PLAYER BULLETS
		for (int i = 0; i < playerBullets.size(); i++) {
			playerBullets.get(i).draw(g2);
		}

		// DRAW ALIEN BULLETS
		for (int i = 0; i < alienBullets.size(); i++) {
			alienBullets.get(i).draw(g2);
		}
		// DRAW PLAYER
		player.draw(g2);

		// DRAW ALIEN
		for (int i = 0; i < aliens.size(); i++) {
			aliens.get(i).draw(g2);
		}
		
		// DRAW UI TOP
				g2.setColor(Color.white);
				g2.fillRect(0, 48, Config.SCREEN_WIDTH - 1, 1);
				g2.drawRect(0, 48, Config.SCREEN_WIDTH - 1, 1);

				// DRAW PLAYER SCORE
				g2.setFont(monospaced_35);
				String score = Integer.toString(Game.playerScore);

				g2.setColor(Color.red);
				g2.drawString("Score:" + score, 22, 38);

				g2.setColor(Color.white);
				g2.drawString("Score:" + score, 20, 36);

				// DRAW PLAYERLIVES
				int offSet = 14 * Config.TILE_SIZE;
				for (int i = 0; i < Game.playerLive; i++) {
					g2.drawImage(SpriteManager.heartSprite, offSet, 4, Config.TILE_SIZE, Config.TILE_SIZE, null);
					offSet -= Config.TILE_SIZE;
				}


		Toolkit.getDefaultToolkit().sync();
	}

	public void addAliens(LinkedList<Alien> aliens) {
		this.aliens = aliens;
	}

	public void addAlienBullets(LinkedList<AlienBullet> alienBullets) {
		this.alienBullets = alienBullets;
	}

}
