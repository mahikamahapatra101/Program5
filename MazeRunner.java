/* 
 * Author: Mahika Mahapatra 
 * Email: mmahapatra2@wisc.edu 
 * Assignment: Program 5
 * Course: Compsci300 Date: 10/20/2025
 * Citations: Help from TA's (Will C, Ruifeng)
 */
 
import java.util.Scanner;

/**
 * This is a simple utility class to create and run a Player through a simple fixed maze.
 * 
 * If you are interested in a more procedural algorithm, we encourage you to add
 * additional methods to this class implementing a maze-creation algorithm like
 * https://weblog.jamisbuck.org/2011/1/3/maze-generation-kruskal-s-algorithm or
 * https://weblog.jamisbuck.org/2010/12/27/maze-generation-recursive-backtracking
 * 
 * (But this is NOT required for this assignment.)
 */
public class MazeRunner {
  
  /**
   * This method creates a simple 9-room maze with two possible treasure rooms:
   * 
   * |-----------|
   * | S   R | T |
   * |---|   |   |
   * | G | R   R |
   * |   |   |---|
   * | R   R   T |
   * |-----------|
   * 
   * @return a reference to the StartRoom at the beginning of the maze
   */
  public static StartRoom createSimpleMaze() {
    StartRoom start = new StartRoom();
    
    start.setEast(new Room());
    Room current = start.getEast();
    
    current.setSouth(new Room());
    current = current.getSouth();
    
    current.setEast(new Room());
    current.getEast().setNorth(new TreasureRoom());
    current.setSouth(new Room());
    current = current.getSouth();
    
    current.setEast(new TreasureRoom());
    current.setWest(new Room());
    current.getWest().setNorth(new GoalRoom());
    
    return start;
  }
  
  /**
   * This is an interactive method for navigating through a generated maze, represented as
   * a linked set of Room objects. Prevents players from moving to a null room (unlinked 
   * direction), and handles Treasure being thrown at the player from TreasureRooms.
   * @param args unused
   */
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    Player p = null;

    // initialize the player with a valid name (as many tries as it takes)
    while (p == null) {
      try {
        System.out.print("Enter your player's name: ");
        String name = in.nextLine();
        p = new Player(name.trim());
      } catch (IllegalArgumentException e) {
        System.out.print("Not a name we can use here, try a different name: ");
      }
    }
    
    // display welcome message
    System.out.println("==========================================");
    System.out.println("WELCOME TO THE MAZE, "+p.getName().toUpperCase());
    System.out.println();
    System.out.println("Your goal is to find the exit, and collect");
    System.out.println("treasure along the way.");
    System.out.println();
    System.out.println("This maze has " + Room.getTotalRoomCount() + " rooms...");
    System.out.println("==========================================");
    
    // initialize navigation variables
    Room mazeRoom = createSimpleMaze();
    char next = '\0';
    
    while (!(mazeRoom instanceof GoalRoom)) {
      System.out.println(mazeRoom); // display the information about this room
      
      // visit this room and collect treasure if there is any
      try {
        mazeRoom.visit();
      } catch (Treasure t) {
        System.out.println("Oh wow treasure!");
        p.findTreasure();
        System.out.println("You now have "+p.getTreasureCount()+" treasure.");
      }
      
      // get a valid direction from the user for the next direction to move
      while (next != 'n' && next != 's' && next != 'e' && next != 'w') {
        System.out.print("\nWhere do you go? ");
        next = in.next().toLowerCase().charAt(0);
      }
      
      // attempt to move in the direction indicated
      if (next == 'n' && mazeRoom.getNorth() != null) {
        mazeRoom = mazeRoom.getNorth();
      }
      else if (next == 's' && mazeRoom.getSouth() != null) {
        mazeRoom = mazeRoom.getSouth();
      }
      else if (next == 'e' && mazeRoom.getEast() != null) {
        mazeRoom = mazeRoom.getEast();
      }
      else if (next == 'w' && mazeRoom.getWest() != null) {
        mazeRoom = mazeRoom.getWest();
      }
      else {
        System.out.println("You can't go that way!");
      }
      
      // reset choice
      next = '\0';
    }

    // display endgame output
    System.out.println(mazeRoom);
    mazeRoom.visit();
    in.close();
    
    System.out.println("==========================================");
    System.out.println("Player " + p.getName() + " completed the maze:");
    System.out.println("  Found " + p.getTreasureCount() + " treasure");
    System.out.println("==========================================");
  }

}
