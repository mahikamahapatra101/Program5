/* 
 * Author: Mahika Mahapatra 
 * Email: mmahapatra2@wisc.edu 
 * Assignment: Program 5
 * Course: Compsci300 Date: 10/20/2025
 * Citations: Help from TA's (Will C, Ruifeng)
 */

/**
 * Represents the final room and exit point of the maze. 
 * This class ensures that only a single instance 
 * of a GoalRoom can be created 
 * by tracking its creation status with a static field.
 */
 
public class GoalRoom extends Room {

  // class data field
  private static boolean hasBeenCreated = false;

  /**
	 * Resets the static flag that tracks whether a 
   * GoalRoom has been created.
	 * This method should be called at the beginning
   * of relevant tester methods.
	 */

  public static void reset() {
    hasBeenCreated = false;
  }

  /**
	 * Creates a new GoalRoom object.
	 * This room can be created ONLY if the static flag 
   * hasBeenCreated is currently false.
	 * If a GoalRoom has already been created,
   * the static room count is decremented 
	 * and an exception is thrown.
   * @throws IllegalStateException if a GoalRoom 
   * has already been created.
	 */

  public GoalRoom() {
    super();
    if (hasBeenCreated == true) {
      totalRoomCount = totalRoomCount - 1;
      throw new IllegalStateException("room is already created");
    } else {
      hasBeenCreated = true;
    }

  }

  /**
	 * Overrides the base class method to signal that the player 
	 * has reached the end of the maze.
	 * @return A string indicating the end of the game.
	 */

  @Override public String toString() {
    return "You have found the way out!! GAME OVER";
  }

}
