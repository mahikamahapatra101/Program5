/* 
 * Author: Mahika Mahapatra 
 * Email: mmahapatra2@wisc.edu 
 * Assignment: Program 5
 * Course: Compsci300 Date: 10/20/2025
 * Citations: Help from TA's (Will C, Ruifeng)
 */

/**
 * The base class for all rooms in the maze. It maintains
 * connections to
 * adjacent rooms (north, south, east, west) and tracks
 * whether the room
 * has been visited. It is the parent class for all room types.
 */

public class Room {

  // static (class) field
  protected static int totalRoomCount = 0;

  // data fields
  private Room north;
  private Room south;
  private Room east;
  private Room west;
  protected boolean hasBeenVisited;


  /**
   * Initializes a new Room object.
   * Increments the total room count and sets all
   * directional fields to null
   * and the visited status to false.
   */

  public Room() {
    totalRoomCount = totalRoomCount + 1;
    this.north = null;
    this.south = null;
    this.east = null;
    this.west = null;
    this.hasBeenVisited = false;
  }


  /**
	 * Returns the total number of Room objects
	 * created across all types.
	 * @return The current value of totalRoomCount. 
	 */

  public static int getTotalRoomCount() {
    return totalRoomCount;
  }

  /**
   * Resets the static totalRoomCount to zero.
   * This is primarily for testing purposes.
   */

  public static void reset() {
    totalRoomCount = 0;
  }


  /**
	 * Returns a direct reference to the Room object to the north.
	 * @return The Room object to the north, or null if
	 * no connection exists.
	 */

  public Room getNorth() {
    return north;
  }

  /**
	 * Returns a direct reference to the Room object to the south.
	 * @return The Room object to the south, or null if no
	 * connection exists.
	 */

  public Room getSouth() {
    return south;
  }

  /**
	 * Returns a direct reference to the Room object to the east.
	 * @return The Room object to the east, or null if no
	 * connection exists.
	 */

  public Room getEast() {
    return east;
  }

  /**
	 * Returns a direct reference to the Room object to the west.
	 * @return The Room object to the west, or null if no
	 * connection exists.
	 */

  public Room getWest() {
    return west;
  }

  /**
	 * Checks if this room has been visited.
	 * @return true if the Room has been visited, false otherwise.
	 */

  public boolean getHasBeenVisited() {
    return hasBeenVisited;

  }


  /**
	 * Sets the room to the north, establishing a bidirectional
	 * link with the provided room.
	 * If the provided room is not null, it also sets that
	 * room's south link to this room.
	 * @param newNorth The Room object to link to the north.
   * @throws IllegalStateException if this room already has
	 * a north link, or
	 * if the provided room already has a south link.
	 */
    
  public void setNorth(Room newNorth) {
    if (newNorth == null) {
      throw new IllegalArgumentException("newNorth room is null");
    }
    if (this.north != null || newNorth.south != null) {
      throw new IllegalStateException("rooms cannot move!");
    }
    this.north = newNorth;
    newNorth.south = this;
   
  }

  /**
	 * Sets the room to the south, establishing a
	 * bidirectional link with the provided room.
	 * If the provided room is not null, it also sets that
	 * room's north link to this room.
	 * @param newSouth The Room object to link to the south.
   * @throws IllegalStateException if this room already
	 * has a south link, or
	 * if the provided room already has a north link.
	 */

  public void setSouth(Room newSouth) {
    if (newSouth == null) {
      throw new IllegalArgumentException("newSouth room is null");
    }
    if (this.south != null || newSouth.north != null) {
      throw new IllegalStateException("rooms cannot move!");
    }
    this.south = newSouth;
    newSouth.north = this;
  }

  /**
	 * Sets the room to the east, establishing a bidirectional
	 * link with the provided room.
	 * If the provided room is not null, it also sets that
	 *  room's west link to this room.
	 * @param newEast The Room object to link to the east.
   * @throws IllegalStateException if this room
	 * already has an east link, or
	 * if the provided room already has a west link.
	 */

  public void setEast(Room newEast) {
    if (newEast == null) {
      throw new IllegalArgumentException("newEast room is null");
    }
    if (this.east != null || newEast.west != null) {
      throw new IllegalStateException("rooms cannot move!");
    }
    this.east = newEast;
    newEast.west = this;
  }
  /**
	 * Sets the room to the west, establishing a
	 *  bidirectional link with the provided room.
	 * If the provided room is not null, it also sets
	 *  that room's east link to this room.
	 * @param newWest The Room object to link to the west.
   * @throws IllegalStateException if this room
	 * already has a west link, or
	 * if the provided room already has an east link.
	 */

  public void setWest(Room newWest) {
    if (newWest == null) {
      throw new IllegalArgumentException("newWest room is null");
    }
    if (this.west != null || newWest.east != null) {
      throw new IllegalStateException("rooms cannot move!");
    }
    this.west = newWest;
    newWest.east = this;
  }
  /**
   * Marks the room as having been visited.
   * Once set to true, it cannot be reverted.
   */

  public void visit() {
    hasBeenVisited = true;
  }



  /**
   * Creates a String representation of this room
   * for displaying during
   * the maze exploration. HINT: use this model to
   * help override this
   * method in child classes!
   * @return a string representation of this room and
   * its movement options
   */

  @Override public String toString() {
    String retval = "You find yourself in a normal room. You can go:\n";
    if (north != null) {
      retval += "- NORTH\n";
    }
    if (south != null) {
      retval += "- SOUTH\n";
    }
    if (east != null) {
      retval += "- EAST\n";
    }
    if (west != null) {
      retval += "- WEST\n";
    }
    if (hasBeenVisited) {
      retval += "You suspect you've been here before...";
    }
    return retval.trim();
  }

}
