/* 
 * Author: Mahika Mahapatra 
 * Email: mmahapatra2@wisc.edu 
 * Assignment: Program 5
 * Course: Compsci300 Date: 10/20/2025
 * Citations: Help from TA's (Will C, Ruifeng)
 */

/**
 * Represents the Player character navigating the maze.
 * This standalone class stores the player's name and tracks the number of
 * treasures collected during exploration.
 */

public class Player {

  // data fields
  private int treasureCount;
  private String name;

  /**
	 * Initializes a new Player object.
	 * The constructor verifies that the provided name is not null or blank.
	 * @param name The name of the player.
	 * @throws IllegalArgumentException if the provided name is null or blank.
	 */
  public Player(String name) {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("name can't be null or blank");
    }
    this.name = name;
  }

  /**
	 * Returns the name of the player.
	 * @return The player's name.
	 */
  public String getName() {
    return name;
  }
  /**
	 * Returns the current number of treasure items the player has found.
	 * @return The count of treasure items.
	 */

  public int getTreasureCount() {
    return treasureCount;
  }

  /**
	 * Adds one (1) to the player's current treasure count, signifying a treasure find.
	 */
  public void findTreasure() {
    treasureCount = treasureCount + 1;
    this.treasureCount = treasureCount;
  }

}
