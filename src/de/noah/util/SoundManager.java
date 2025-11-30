package de.noah.util;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class SoundManager {
	
	Clip clip;
	URL[] soundURL = new URL[30];
	
	public SoundManager() {
		soundURL[0] = getClass().getResource("/sounds/spaceinvaders.wav");
		soundURL[1] = getClass().getResource("/sounds/shoot.wav");
		soundURL[2] = getClass().getResource("/sounds/invaderkilled.wav");
		soundURL[3] = getClass().getResource("/sounds/ufo_highpitch.wav");
		soundURL[4] = getClass().getResource("/sounds/explosion.wav");
		soundURL[5] = getClass().getResource("/sounds/playerhit.wav");
		soundURL[6] = getClass().getResource("/sounds/gameover.wav");
		soundURL[7] = getClass().getResource("/sounds/gamewin.wav");
		soundURL[8] = getClass().getResource("/sounds/BlueBoyAdventure.wav");
	}
	
	public void setSound(int index) {
		try {
			AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[index]);
			clip = AudioSystem.getClip();
			clip.open(ais);
		} catch (Exception e) {
			System.err.println("Konnte Sound nicht laden: index=" + index + ", url=" + soundURL[index]);
			e.printStackTrace();
		}
	}
	
	public void play() {
		clip.start();
	}

	public void loop() {
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}

	public void stop() {
		clip.stop();
	}
	
	public void playSoundEffect(int index) {
		setSound(index);
		play();
	}
}
