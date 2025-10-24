package klondike;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;
import klondike.model.hw02.BasicKlondike;
import klondike.model.hw02.ExtendedCard;
import klondike.model.hw02.KlondikeModel;
import klondike.view.KlondikeTextualView;
import org.junit.Before;
import org.junit.Test;


/**
 * Test the view of the game, ensure draw, foundation, and tableau set up correctly
 * and are in good form. Ensure ? comes up for non-visible cards and none comes up
 * for foundations with no cards.
 */

public class KlondikeViewTests {

  private KlondikeModel<ExtendedCard> model;
  private KlondikeTextualView view;

  /**
   * Set up defaults for game. Base values for the game to be based on.
   */
  @Before
  public void setUp() {
    model = new BasicKlondike();
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, false, 3, 3);
    view = new KlondikeTextualView(model);
  }

  // Draw is shown for structure.
  @Test
  public void testToStringContainsDraw() { //Make sure Draw is created Correctly.
    String output = view.toString();
    assertTrue("'Draw:' is shown correctly", output.contains("Draw:"));
  }

  //Foundation is shown after start, making sure structure is met.
  @Test
  public void testToStringContainsFoundation() { //Make Sure Foundation is created Correctly.
    String output = view.toString();
    assertTrue("'Foundation:' is shown correctly ", output.contains("Foundation:"));
  }

  //Ensure none is shown for no foundation.
  @Test
  public void emptyFoundation() {
    String output = view.toString();
    assertTrue("Foundation section is <none>", output.contains("<none>"));
  }

  //Test the expected game look like on start.
  @Test
  public void testViewGameStarted() {
    String expected = "Draw: 2♠, 2♢, 3♣\n"
        +
        "Foundation: <none>, <none>, <none>, <none>\n"
        +
        "A♣   ?   ?\n"
        +
        "  A♢   ?\n"
        +
        "    2♡";
    assertEquals(expected, view.toString());
  }


}






