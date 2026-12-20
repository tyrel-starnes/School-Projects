package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * @author tyrel.starnes@snhu.edu A simple class to hold information about a
 *         game
 * 
 *         Game inherits its id and name fields from Entity. Will only define
 *         specifics to a game, such as teams.
 * 
 * @author coce@snhu.edu
 *
 *
 *
 */
public class Game extends Entity {

	private List<Team> teams = new ArrayList<Team>();

	/**
	 * Constructor with an identifier and name
	 **/
	public Game(long id, String name) {
		super(id, name);
	}

	public Team addTeam(String name) {
		Iterator<Team> it = teams.iterator();
		while (it.hasNext()) {
			Team current = it.next();
			if (current.getName().equals(name)) {
				return current;
			}
		}
		Team team = new Team(GameService.getInstance().getNextTeamId(), name);
		teams.add(team);
		return team;
	}

	@Override
	public String toString() {

		return "Game [id=" + getId() + ", name=" + getName() + "]";
	}

}
