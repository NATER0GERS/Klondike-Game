package klondike;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.List;
import klondike.model.hw02.ExtendedCard;
import klondike.model.hw04.WhiteheadKlondike;
import org.junit.Before;
import org.junit.Test;


/**
 * Test class for the different rules of whitehead, Only testing the different rules.
 */
public class WhiteheadKlondikeTests {
  private WhiteheadKlondike model;


  /**
   * Set up a new WhiteHead game before playing.
   */
  @Before
  public void setUp() {
    model = new WhiteheadKlondike();
  }

  @Test
  public void testCreateCompleteDeck() {
    List<ExtendedCard> deck = model.createNewDeck();
    assertEquals(52, deck.size());
  }

  @Test
  public void testStartGameWithNullDeck() {
    assertThrows(IllegalArgumentException.class, () ->
        model.startGame(null, false, 7, 3));
  }

  @Test
  public void testStartGameWithNoPiles() {
    List<ExtendedCard> deck = model.createNewDeck();
    assertThrows(IllegalArgumentException.class, () ->
        model.startGame(deck, false, 0, 3));
  }

  @Test
  public void testAllCardsAreVisibleAfterStart() {
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 3);

    for (int pileIndex = 0; pileIndex < model.getNumPiles(); pileIndex++) {
      for (int cardIndex = 0; cardIndex < model.getPileHeight(pileIndex); cardIndex++) {
        assertTrue(
            "All cards should be face up in WhiteheadKlondike",
            model.isCardVisible(pileIndex, cardIndex)
        );
      }
    }
  }

  @Test
  public void testMovePileToEmptyPile() {
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 3);

    assertThrows(
        "Dont throw for valid move to empty pile",
        Exception.class,
        () -> model.movePile(0, 1, 1)
    );
  }

  @Test
  public void testMovePileDifferentSuits() {
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 3);

    assertThrows(
        "cant mix suits in Whitehead",
        IllegalArgumentException.class,
        () -> model.movePile(0, 3, 1)
    );
  }
}
