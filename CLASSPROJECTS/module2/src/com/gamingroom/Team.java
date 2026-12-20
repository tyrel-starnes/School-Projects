package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A simple class to hold information about a team
 * 
 * Team inherits its id and name fields from Entity. Will only define specifics
 * to a game, such as players.
 * 
 * @author tyrel.starnes@snhu.edu
 * @author coce@snhu.edu
 *
 */
public class Team extends Entity {
	/**
	 * list of Player objects
	 **/
	private List<Player> players = new ArrayList<Player>();

	/**
	 * Constructor with an identifier and name
	 */
	public Team(long id, String name) {
		super(id, name);
	}

	public Player addPlayer(String name) {
		Iterator<Player> it = players.iterator();
		while (it.hasNext()) {
			Player current = it.next();
			if (current.getName().equals(name)) {
				return current;

			}
		}
		Player player = new Player(GameService.getInstance().getNextPlayerId(), name);
		players.add(player);
		return player;

	}

	@Override
	public String toString() {
		return "Team [id=" + getId() + ", name=" + getName() + "]";
	}
}
