package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A singleton service for the game engine
 * Service acts as our singular placeholder for the single instance generated
 * by getInstance(). This class is solely responsible for generating unique
 * id's for players, teams, and games, respectively. 
 * 
 * @author coce@snhu.edu
 */
public class GameService {

	/**
	 * A list of the active games
	 */
	private static List<Game> games = new ArrayList<Game>();

	/*
	 * Holds the next game identifier
	 */
	private static long nextGameId = 1;
	private static long nextPlayerId = 1;
	private static long nextTeamId = 1;

	/**
	 * @author tyrel.starnes@snhu.edu Singleton Design pattern characteristics: -
	 *         only one instance possible -global access point -class manages its
	 *         own object creation -Must first be called to build.
	 */

	// Instance variable for Singleton
	private static volatile GameService service; // one and only placeholder for one and only object. utilized a
													// double-checked lock
													// in below getService(), so volatile is needed here.

	private GameService() {
	} // private constructor to prevent external calls.

	// Method that instantia33321tes no more than a single object

	public static GameService getInstance() {
		// copy instance field value into local method variable
		GameService uniqueInstance = service;

		if (uniqueInstance == null) { // skip lock if service already exists.
			synchronized (GameService.class) { // used synchronize to prevent more than one thread from accessing
												// creational code at one time.
				uniqueInstance = service; // local method variable assigned object value for speed optimization.
				if (uniqueInstance == null) { // additional single thread protection measure.
					service = uniqueInstance = new GameService();
				}
			}
		}
		return uniqueInstance;
	}

	/**
	 * public getter methods for player id and name;
	 * 
	 */

	/**
	 * Construct a new game instance
	 * 
	 * @param name the unique name of the game
	 * @return the game instance (new or existing)
	 */
	public Game addGame(String name) {

		// a local game instance
		Game game = null;

		Iterator<Game> it = games.iterator();
		while (it.hasNext()) {
			Game current = it.next();
			if (current.getName().equals(name)) {
				game = current;
				break;
			}
		}

		// if not found, make a new game instance and add to list of games
		if (game == null) {
			game = new Game(nextGameId++, name);
			games.add(game);
		}

		// return the new/existing game instance to the caller
		return game;
	}

	/**
	 * Returns the game instance at the specified index.
	 * <p>
	 * Scope is package/local for testing purposes.
	 * </p>
	 * 
	 * @param index index position in the list to return
	 * @return requested game instance
	 */
	Game getGame(int index) {
		return games.get(index);
	}

	/**
	 * Returns the game instance with the specified id.
	 * 
	 * @param id unique identifier of game to search for
	 * @return requested game instance
	 */
	public Game getGame(long id) {

		// a local game instance
		Game game = null;

		/**
		 * added iterator
		 */

		Iterator<Game> it = games.iterator();
		while (it.hasNext()) {
			Game current = it.next();
			if (current.getId() == id) {
				game = current;
				break;
			}
		}

		return game;
	}

	/**
	 * Returns the game instance with the specified name.
	 * 
	 * @param name unique name of game to search for
	 * @return requested game instance
	 */
	public Game getGame(String name) {

		// a local game instance
		Game game = null;

		/**
		 * added iterator
		 */

		Iterator<Game> it = games.iterator();
		while (it.hasNext()) {
			Game current = it.next();
			if (current.getName().equals(name)) {
				game = current;
				break;
			}
		}

		return game;
	}

	/**
	 * Returns the number of games currently active
	 * 
	 * @return the number of games currently active
	 */
	public int getGameCount() {
		return games.size();
	}



	public long getNextPlayerId() {
		long id = nextPlayerId;
		nextPlayerId++;
		return id;
	}

	public long getNextTeamId() {
		long id = nextTeamId;
		nextTeamId++;
		return id;
	}

}
