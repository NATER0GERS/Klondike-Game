package klondike;


import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.io.StringReader;
import java.util.ArrayList;
import klondike.controller.KlondikeTextualController;
import klondike.mocks.MockKlondikeModel;
import org.junit.Before;
import org.junit.Test;


/**
 * Testing for more back end, private matters that the user doesn't see. I feel it is
 * important to ensure the controller is actually working for a lot of cases that may
 * not happen but could and I need to ensure it catches these exceptions and proceeds
 * through the users input and does the correct functions.
 */
public class PrivateControllerTests {
  KlondikeTextualController controller;
  StringBuilder out;


  /**
   * Get a fresh new mock model with empty logs,
   * the controller resets so it is ready for a new set of inputs. Fresh restart.
   */
  @Before
  public void setup() {
    out = new StringBuilder();
    controller = new KlondikeTextualController(new StringReader(""), out);
  }

  @Test
  public void testNullReadableThrows() { // no readable throw's exception.
    assertThrows(IllegalArgumentException.class, () -> new KlondikeTextualController(null, out));
  }

  @Test
  public void testNullAppendableThrows() { //no appendable throws exception.
    assertThrows(IllegalArgumentException.class, ()
        -> new KlondikeTextualController(new StringReader(""), null));
  }

  @Test
  public void testQuitImmediately() { //Quit before any move works without crashing.
    StringReader input = new StringReader("q");
    StringBuilder output = new StringBuilder();
    StringBuilder log = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(log);

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(output.toString().contains("Game quit!"));
    assertFalse(output.toString().contains("Invalid move. Play again."));
  }

  @Test
  public void testInvalidInputThrowsErrorMessage() { //Bad input throws exception, no crash.
    StringReader input = new StringReader("abc q");
    StringBuilder output = new StringBuilder();
    StringBuilder log = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(log);

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(output.toString().contains("Invalid move. Play again."));
  }

  @Test
  public void testMovePileCorrectly() { // Ensure indexes are correct and move will be
    //done correctly.
    StringReader input = new StringReader("mpp 1 2 3 q");
    StringBuilder output = new StringBuilder();
    StringBuilder log = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(log);

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(log.toString().contains("movePile(0, 2, 2)"));
    assertFalse(log.toString().contains("movePile(1, 2, 3)"));
  }

  @Test
  public void testMoveDrawCommandLogsCorrectly() { //Ensure the input changes to correct index
    //behind the scenes.
    StringReader input = new StringReader("md 3 q");
    StringBuilder output = new StringBuilder();
    StringBuilder log = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(log);

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(log.toString().contains("moveDraw(2)"));
  }

  @Test
  public void testQuitDuringMove() { //While in middle of move, quit does not crash the game.
    StringReader input = new StringReader("mpp q");
    StringBuilder output = new StringBuilder();
    StringBuilder log = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(log);

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(output.toString().contains("Game quit!"));

  }

  @Test
  public void testIncompleteCommandAndQuits() { //Command that is bad fails plus quit works.
    StringReader input = new StringReader("mpp 1 q");
    StringBuilder output = new StringBuilder();
    StringBuilder log = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(log);

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(output.toString().contains("Game quit!"));
    assertTrue(output.toString().contains("State of game when quit:"));
  }

  @Test
  public void testMultipleCommandsBeforeQuit() { //Ensure multiple inputs works then quit
    StringReader input = new StringReader("md 3 dd mpf 1 2 q");
    StringBuilder output = new StringBuilder();
    StringBuilder log = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(log);

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    String logs = log.toString();
    assertTrue(logs.contains("moveDraw(2)"));
    assertTrue(logs.contains("discardDraw()"));
    assertTrue(logs.contains("moveToFoundation(0, 1)"));
    assertFalse(logs.contains("moveDraw(4)"));
    assertFalse(logs.contains("discardDraw(3)"));
    assertFalse(logs.contains("moveToFoundation(1, 1)"));
  }

  @Test
  public void testMoveDrawToFoundationCommand() { //Test that MoveDrawToFoundation works
    //behind the scenes.
    StringReader input = new StringReader("mdf 1 q");
    StringBuilder output = new StringBuilder();
    StringBuilder log = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(log);

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(log.toString().contains("moveDrawToFoundation(0)"));
    assertFalse(log.toString().contains("moveDrawToFoundation(1)"));
  }


}


