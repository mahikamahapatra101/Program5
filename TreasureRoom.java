/* 
 * Author: Mahika Mahapatra 
 * Email: mmahapatra2@wisc.edu 
 * Assignment: Program 5
 * Course: Compsci300 Date: 10/20/2025
 * Citations: Help from TA's (Will C, Ruifeng)
 */

/**
 * Represents a room in the maze that contains a single treasure.
 * Visiting the room for the first time causes it to throw a Treasure exception, 
 * which is caught by the MazeRunner to award treasure to the Player. This class
 * demonstrates polymorphism by overriding the visit() and  toString() methods.
 */

public class TreasureRoom extends Room {
  private boolean hasTreasure = true;

  /**
    * Visits the TreasureRoom, marking it as visited.
    * If the room still holds its treasure hasTreasure is true, 
    * it sets the flag to false and throws a new Treasure exception.
    * @throws Treasure if the room still has its treasure when this method is called.
    */
  
  @Override public void visit() {
    hasBeenVisited = true;
    if (hasTreasure == true) {
      hasTreasure = false;
      throw new Treasure();
    }
  }
  
  /**
     * Overrides the base class toString() method to provide the description 
     * specific to the treasure room, including whether the treasure has been found.
     * It also displays possible movement directions and the visited status.
     * @return A string representation of this room.
     */

  @Override public String toString() {
    String retval = "You find yourself in a treasure room!\n";
    if (hasTreasure == true) {
      retval += "You got a new treasure!";
    }
    if (getNorth() != null) {
      retval += "- NORTH\n";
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
