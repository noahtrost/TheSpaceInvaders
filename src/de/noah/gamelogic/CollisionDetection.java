package de.noah.gamelogic;

import java.awt.Rectangle;

import de.noah.entity.Entity;

public class CollisionDetection {
	
	public static boolean collision(Entity a, Entity b) {
		
		if(a.getHitBox() == null || b.getHitBox() == null) {
			return false;		
		}
		//GET A HITBOX POS
		Rectangle aHitBox = a.getHitBox();
		
		//GET A HITBOX POS
		int leftA = a.getX() + aHitBox.x;
		int rightA = a.getX() + aHitBox.x + aHitBox.width;
		int topA = a.getY() + aHitBox.y;
		int bottomA = a.getY() + aHitBox.y + aHitBox.height;
		
		//GET B HITBOX POS
		Rectangle bHitBox = b.getHitBox();
		
		int leftB= b.getX() + bHitBox.x;
		int rightB = b.getX() + bHitBox.x + bHitBox.width;
		int topB = b.getY() + bHitBox.y;
		int bottomB = b.getY() + bHitBox.y + bHitBox.height;
		
		return (!(leftA > rightB || rightA < leftB || topA > bottomB || bottomA < topB));
		
	}

}
