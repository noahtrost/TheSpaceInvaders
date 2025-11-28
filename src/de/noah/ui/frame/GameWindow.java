package de.noah.ui.frame;

import javax.swing.JFrame;

@SuppressWarnings("serial")
public class GameWindow extends JFrame {

	public GameWindow(GamePanel gamePanel) {
		setupWindow(gamePanel);
	}
	
	private void setupWindow(GamePanel gamePanel) {
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setTitle("SpaceInvaders");
		this.setResizable(false);
		this.add(gamePanel);
		this.pack();
		this.setLocationRelativeTo(null);
	}
	
}
