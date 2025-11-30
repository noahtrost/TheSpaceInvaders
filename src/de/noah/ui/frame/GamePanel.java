package de.noah.ui.frame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.util.LinkedList;

import javax.swing.JPanel;

import de.noah.entity.Alien;
import de.noah.entity.AlienBullet;
import de.noah.entity.Bullet;
import de.noah.entity.Player;
import de.noah.ui.userinterface.UI;
import de.noah.util.Config;


@SuppressWarnings("serial")
public class GamePanel extends JPanel {

	private Player player;
	private LinkedList<Bullet> playerBullets;
	private LinkedList<AlienBullet> alienBullets;
	private LinkedList<Alien> aliens;
	private UI ui;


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
	
	public void addAliens(LinkedList<Alien> aliens) {
		this.aliens = aliens;
	}

	public void addAlienBullets(LinkedList<AlienBullet> alienBullets) {
		this.alienBullets = alienBullets;
	}
	
	public void addUI(UI ui) {
		this.ui = ui;
	}
	
	

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;
		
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
		
		// DRAW UI
		ui.draw(g2);
		
		
		
		
		Toolkit.getDefaultToolkit().sync();
	}

}
