package klondike;


import static org.junit.Assert.assertTrue;

import java.io.StringReader;
import java.util.ArrayList;
import klondike.controller.KlondikeTextualController;
import klondike.mocks.MockKlondikeModel;
import org.junit.Before;
import org.junit.Test;

/**
 * Tests for the users end. Important to ensure the game is playing correctly
 * and will not pass the wrong messages or crash if an edge case is made. Need to ensure
 * errors are thrown in all the right spots and the right moves are made when the user
 * requests.
 */
public class PublicControllerTests {
  KlondikeTextualController controller;
  StringBuilder out;


  /**
   * Constructor resets logs and creates a clean sweep for the game.
   * No previous moves and fresh new game.
   */
  @Before
  public void setup() {
    out = new StringBuilder();
    controller = new KlondikeTextualController(new StringReader(""), out);
  }

  @Test
  public void testQuitImmediately() { //test first input is quit
    StringReader input = new StringReader("q");
    StringBuilder output = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(new StringBuilder());

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(output.toString().contains("Game quit!"));
    assertTrue(output.toString().contains("State of game when quit:"));
    assertTrue(output.toString().contains("Score: 0"));
  }

  @Test
  public void testInvalidCommandThenQuit() { //test bad input for move then quit
    StringReader input = new StringReader("abc q");
    StringBuilder output = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(new StringBuilder());

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(output.toString().contains("Invalid move. Play again."));
    assertTrue(output.toString().contains("Game quit!"));
  }

  @Test
  public void testGameOverMessage() { //test when game is over, game over messages show.
    StringReader input = new StringReader("");
    StringBuilder output = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(new StringBuilder()) {
      @Override
      public boolean isGameOver() {
        return true;
      }
    };
    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(output.toString().contains("Game over.") || output.toString().contains("You win!"));
  }

  @Test
  public void testValidCommandsThenQuit() { //Check quit works after good inputs.
    StringReader input = new StringReader("md 3 dd mpf 1 2 q");
    StringBuilder output = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(new StringBuilder());

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(output.toString().contains("Game quit!"));
    assertTrue(output.toString().contains("State of game when quit:"));
    assertTrue(output.toString().contains("Score: 0"));
  }

  @Test
  public void testValidInputMovePileToFoundation() {
    StringReader input = new StringReader("mpf 1 2 q");
    StringBuilder output = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(new StringBuilder());

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(output.toString().contains("Game quit!"));
  }

  @Test
  public void testMovePileOutOfRange() { //if user inputs value out of range, must pick again
    StringReader input = new StringReader("mpp 0 10 8 q");
    StringBuilder output = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(new StringBuilder());

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    controller.playGame(mock, new ArrayList<>(), false, 7, 3);

    assertTrue(output.toString().contains("Invalid move. Play again."));
    assertTrue(output.toString().contains("Game quit!"));
  }

  @Test
  public void testCatchEmptyInput() { //ensure no input is caught.
    StringReader input = new StringReader("");
    StringBuilder output = new StringBuilder();
    MockKlondikeModel mock = new MockKlondikeModel(new StringBuilder());

    KlondikeTextualController controller = new KlondikeTextualController(input, output);
    try {
      controller.playGame(mock, new ArrayList<>(), false, 7, 3);
    } catch (IllegalStateException e) {
      assertTrue(e.getMessage().contains("unable to read input"));
    }
  }
}


