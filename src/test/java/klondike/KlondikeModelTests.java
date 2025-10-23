package klondike;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.util.Collections;
import java.util.List;
import klondike.model.hw02.BasicKlondike;
import klondike.model.hw02.ExtendedCard;
import klondike.model.hw02.KlondikeModel;
import org.junit.Before;
import org.junit.Test;

/**
 * A class for testing the KlondikeModel. All tests
 * in this class cannot create Card type objects. Instead,
 * the tests use the createNewDeck method to help create
 * example games.
 */
public class KlondikeModelTests {
  private KlondikeModel<ExtendedCard> model;

  /**
   * Initialize set up for a new klondike game.
   */

  @Before
  public void setUp() {
    model = new BasicKlondike();
  }


  //Test if the created deck has the standard 52 cards.
  @Test
  public void testCreateCompleteDeck() { //deck is created successfully.
    List<ExtendedCard> deck = model.createNewDeck();
    assertEquals(52, deck.size());
  }

  @Test
  public void testStartGameWithNullDeck() { //no deck throws argument exception.
    assertThrows(IllegalArgumentException.class, () -> model.startGame(null, false, 7, 3));
  }


  @Test
  public void testStartGameWithZeroPiles() { //no piles throw exception.
    List<ExtendedCard> deck = model.createNewDeck();
    assertThrows(IllegalArgumentException.class, () -> model.startGame(deck, false, 0, 3));
  }

  @Test
  public void typicalGameStartup() { //Ensure the parameters of start game implement correctly.
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 3);
    assertEquals(7, model.getNumPiles());
    assertEquals(3, model.getNumDraw());
    assertEquals(4, model.getNumFoundations());
  }

  @Test
  public void smallestPossibleGame() { //edge case, smallest possible game.
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, false, 1, 1);
    assertEquals(1, model.getNumPiles());
    assertEquals(1, model.getNumDraw());
  }

  @Test
  public void largestPossibleGame() { //edge case, largest game you can make.
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 24); // 52 - 28 = 24 left for draw pile
    assertEquals(7, model.getNumPiles());
    assertEquals(24, model.getDrawCards().size());
  }

  @Test
  public void tooLargeOfGame() {
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 25);
    assertEquals(7, model.getNumPiles());
    assertThrows(IllegalStateException.class, //testing throws exception when numDraw is too large.
        () -> model.startGame(deck, false, 7, 25));

  }

  @Test
  public void testVisibleCards() { //Check the amount of visible cards is after game starts.
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, true, 7, 3);
    List<ExtendedCard> allCards = new java.util.ArrayList<>();
    allCards.addAll(model.getDrawCards());
    for (int i = 0; i < model.getNumPiles(); i++) {
      for (int j = 0; j < model.getPileHeight(i); j++) {
        if (model.isCardVisible(i, j)) {
          allCards.add(model.getCardAt(i, j));
        }
      }
    }
    assertEquals(10, allCards.size());
  }

  @Test
  public void noCardsLostOnShuffle() {
    List<ExtendedCard> deckNoShuffle = model.createNewDeck();
    List<ExtendedCard> deckShuffled = model.createNewDeck();
    Collections.shuffle(deckShuffled);
    assertEquals(52, deckNoShuffle.size());
    assertEquals(52, deckShuffled.size());

  }

  //Test if created deck contains 4 of each value, specifically ace.
  @Test
  public void test4Aces() {
    List<ExtendedCard> deck = model.createNewDeck();

    int aceCount = 0;

    for (ExtendedCard card : deck) {
      if (card.getValue() == 1) {
        aceCount++;
      }
    }
    assertEquals(4, aceCount);
  }

  //Test ensures IllegalState is thrown if a move is made before the game starts.
  @Test(expected = IllegalStateException.class)
  public void testMovePileBeforeStart() {
    model.movePile(0, 1, 1);
  }


  @Test
  public void testStartGame() {
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, true, 7, 3);
    assertEquals(7, model.getNumPiles());
    assertEquals(3, model.getNumDraw());

  }

  @Test
  public void testEmptyFoundationAtStart() { // make sure foundation piles exist,
    // ensure no card is inside at start.
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, true, 7, 3);

    int numFoundations = model.getNumFoundations();
    assertTrue("There should be at least one foundation pile", numFoundations > 0);

    for (int i = 0; i < numFoundations; i++) {
      try {
        assertNull("Foundation pile should be empty at start", model.getCardAt(i));
      } catch (IllegalArgumentException e) {
        throw new AssertionError("Foundation pile number " + i + " was invalid");
      }
    }
  }

  @Test
  public void testFoundationNotNullAfterStart() { //foundation being null is bad,
    // 4 piles should be present.
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, true, 7, 3);
    assertNotNull("Foundation should not be null after startGame",
        ((BasicKlondike) model).foundation);
    assertEquals("Foundation should have 4 piles", 4, ((BasicKlondike) model).foundation.size());
  }


  @Test
  public void drawPileSizeTooLarge() {
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, false, 7, 52); //52 is the size of the deck, too large.
    assertTrue("Draw pile cannot exceed remaining cards",
        model.getDrawCards().size() <= deck.size() - 28); // tableau takes in 28 so only 24 left.
  }

  @Test
  public void aceToFoundation() { //get card at pile 0 card 0, if card = 0 move to foundation.
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, true, 7, 3);
    ExtendedCard card = model.getCardAt(0, 0);

    if (card.getValue() == 1) {
      model.moveToFoundation(0, 0);
      assertEquals(card, model.getCardAt(0));
    }

  }

  @Test
  public void testMovePileInvalidSourceIndex() { // source deck does not exist, throw exception.
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, true, 7, 3);
    assertThrows(IllegalArgumentException.class, () -> model.movePile(999, 1, 1));
  }

  @Test
  public void testMovePileInvalidDestinationIndex() { // destination deck does not exist.
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, true, 7, 3);
    assertThrows(IllegalArgumentException.class, () -> model.movePile(0, 999, 1));
  }


  @Test
  //Any card but ace cant move to foundation if foundation empty.
  public void testMoveToFoundationNonAceCard() {
    List<ExtendedCard> deck = model.createNewDeck();
    model.startGame(deck, true, 7, 3);
    ExtendedCard card = model.getCardAt(0, 0);

    if (card.getValue() != 1) { // not an ace
      assertThrows(IllegalStateException.class, () -> model.moveToFoundation(0, 0));
    }
  }
}

