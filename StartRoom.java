/* 
 * Author: Mahika Mahapatra 
 * Email: mmahapatra2@wisc.edu 
 * Assignment: Program 5
 * Course: Compsci300 Date: 10/20/2025
 * Citations: Help from TA's (Will C, Ruifeng)
 */

/**
 * Represents the starting room of the maze. 
 * This class enforces that only a single StartRoom can be instantiated by tracking 
 * its creation status using a private static field.
 */
public class StartRoom extends Room {
  static boolean hasBeenCreated = false;

  /**
	 * Static mutator method to reset the creation flag. 
	 * This method should be called at the beginning of relevant tester methods.
	 */
  public static void reset() {
    hasBeenCreated = false;
  }
  
  /**
	 * Creates a new StartRoom object.
	 * This room can be created ONLY if the static hasBeenCreated is currently false.
	 * If a StartRoom has already been created, the static room count is decremented 
	 * and an IllegalStateException is thrown.
   * @throws IllegalStateException if a StartRoom has already been created.
	 */

  public StartRoom() {
    super();
    if (hasBeenCreated == true) {
      totalRoomCount = totalRoomCount - 1;
      throw new IllegalStateException("room is already created");
    } else {
      hasBeenCreated = true;
    }
  }
  /**
	 * Overrides the base class toString() 
   * method to provide the description 
	 * specific to the starting room 
   * ("You find yourself in yon dungeon.").
	 * It also displays possible movement
   * directions and the visited status.
	 * @return A string representation of this room.
	 */
   
  @Override public String toString() {
    String retval = "You find yourself in yon dungeon.\n";
    if (getNorth() != null) {
      retval += "- NORTH \n";
    }
    if (getSouth() != null) {
      retval += "- SOUTH\n";
    }
    if (getEast() != null) {
      retval += "- EAST\n";
    }
    if (getWest() != null) {
      retval += "- WEST\n";
    }
    if (getHasBeenVisited()) {
      retval += "You suspect you've been here before...";
    }
    return retval.trim();
  }
}
