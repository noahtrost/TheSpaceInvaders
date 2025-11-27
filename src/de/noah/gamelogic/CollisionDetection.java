package de.noah.gamelogic;

import de.noah.Entity.Entity;

public class CollisionDetection {
	
	public static boolean collision(Entity a, Entity b) {
		
		//GET A HITBOX POS
		int leftA = a.getX() + a.getHitbox().x;
		int rightA = a.getX() + a.getHitbox().x + a.getHitbox().width;
		int topA = a.getY() + a.getHitbox().y;
		int bottomA = a.getY() + a.getHitbox().y + a.getHitbox().height;
		
		//GET B HITBOX POS
		int leftB= b.getX() + b.getHitbox().x;
		int rightB = b.getX() + b.getHitbox().x + b.getHitbox().width;
		int topB = b.getY() + b.getHitbox().y;
		int bottomB = b.getY() + b.getHitbox().y + b.getHitbox().height;
		
		return (!(leftA > rightB || rightA < leftB || topA > bottomB || bottomA < topB));
		
	}

}
