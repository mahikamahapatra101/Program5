/* 
 * Author: Mahika Mahapatra 
 * Email: mmahapatra2@wisc.edu 
 * Assignment: Program 5
 * Course: Compsci300 Date: 10/20/2025
 * Citations: Help from TA's (Will C, Ruifeng)
 */

/**
 * A testing suite for the Room class hierarchy.
 * Contains methods to validate the intended inheritance structure and the behavior of static fields
 * in the Room, StartRoom, GoalRoom, and
 * TreasureRoom classes, ensuring they meet project specifications.
 */

public class RoomTester {

  /**
   * Calls the testing methods and prints out the results.
   * @param args unused
   */
  public static void main(String[] args) {
    System.out.println("=== INHERITANCE TESTING SUITE ===\n");

    boolean allPassed = allTests();

    System.out.println("\n=== FINAL TEST RESULTS ===");
    if (allPassed) {
      System.out.println("ALL TESTS PASSED!");
    } else {
      System.out.println("Some tests failed. Review output above.");
    }
  }

  /**
   * Calls all the individual testing methods.
   * @return true if all tests passed, false if any test failed.
   */

  public static boolean allTests() {
    boolean allPassed = true;
    allPassed &= testInheritance();
    allPassed &= testStaticFields();
    return allPassed;
  }
  /**
	 * Tests whether all derived Room classes 
   * (StartRoom, GoalRoom, and TreasureRoom) 
	 * correctly inherit from the base Room class 
   * using the instanceof operator.
	 * Resets all static variables before testing.
   * @return true if all room types are 
   * instances of Room, false otherwise.
	 */

  public static boolean testInheritance() {
    System.out.println("Testing inheritance...");

    // TODO: create room of each type and verify that each is an instanceof Room
    StartRoom.reset();
    TreasureRoom.reset();
    try {
      StartRoom roomA = new StartRoom();
      if (roomA instanceof Room) {
        System.out.println("PASS");
      } else {
        System.out.println("FAIL: roomA not instanceof Room");
        return false;
      }
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }



    try {
      TreasureRoom roomB = new TreasureRoom();
      if (roomB instanceof Room) {
        System.out.println("PASS");
      } else {
        System.out.println("FAIL: roomB not instanceof Room");
        return false;
      }
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }

    return true;
  }
  /**
	 * Validates the functionality of static fields: 
	 * Checks that totalRoomCountcorrectly tracks the 
   * total number of rooms created.
	 * Verifies that attempting to create a 
   * second StartRoom or GoalRoom throws an
   * IllegalStateExceptionand leaves  
   * Room.totalRoomCount unchanged.
	 * @return true if all static field logic is
   *  correct, false otherwise.
	 */

  public static boolean testStaticFields() {
    System.out.println("Testing static fields...");

    // TODO: create one room of each type and verify that Room's totalRoomCount
    // correctly reflects the TOTAL number of rooms created
    StartRoom.reset();
    TreasureRoom.reset();
    Room.reset();
    GoalRoom.reset();
    try {
      StartRoom roomA = new StartRoom();
      if (roomA.getTotalRoomCount() == 1) {
        System.out.println("PASS");
      } else {
        System.out.println("Incorrect total room count (StartRoom)");
        return false;
      }
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }

    try {
      GoalRoom roomB = new GoalRoom();
      if (roomB.getTotalRoomCount() == 2) {
        System.out.println("PASS");
      } else {
        System.out.println("Incorrect total room count (Goal Room)");
        return false;
      }
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }
    
    try {
      TreasureRoom roomC = new TreasureRoom();
      if (roomC.getTotalRoomCount() == 3) {
        System.out.println("PASS");
      } else {
        System.out.println("Incorrect total room count (TreasureRoom)");
        return false;
      }
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }




    // TODO: attempt to create a second StartRoom and GoalRoom and verify that (1)
    // the constructor throws an exception instead of creating the object
    try {
      StartRoom roomD = new StartRoom();
      System.out.println("FAIL: Another StartRoom created");
      return false;
    } catch (IllegalStateException e) {
      System.out.println("PASS");
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }

    try {
      GoalRoom roomE = new GoalRoom();
      System.out.println("FAIL: Another GoalRoom created");
      return false;
    } catch (IllegalStateException e) {
      System.out.println("PASS");
    } catch (Exception e) {
      System.out.println(e.getMessage());
      return false;
    }

    // (2) the totalRoomCount in Room does not change

    if (Room.getTotalRoomCount() == 3) {
      System.out.println("PASS");
    } else {
      System.out.println("FAIL: totalRoomCount changes when it should not");
      return false;
    }
    return true;
  }
}
