package com.gamingroom;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple class to hold information about a player
 * 
 * Player inherits its id and name fields from Entity. Will only define specifics
 * to a player.
 * 
 * @author tyrel.starnes@snhu.edu
 * @author coce@snhu.edu
 *
 *
 */
public class Player extends Entity {

	
	/**
	 * Constructor with an identifier and name
	 */
	public Player(long id, String name) {
		super(id, name);
	}

	@Override
	public String toString() {
		return "Player [id=" + getId() + ", name=" + getName() + "]";
	}
}
