package klondike.model.hw02;

import java.util.List;
import klondike.model.hw04.AbstractKlondike;


/**
 * BasicKlondike holds the basic operations of Klondike such as what moves are valid,
 * when the game is over, the current score, and when a move is made. BasicKlondike implements
 * an extended class of Card to call actions that allow the game to be played.
 * Many of the implementations prevent illegal moves to be made, causing a game crash.
 */
public class BasicKlondike extends AbstractKlondike {



  /**
   * Allows for movement of cards between source piles and destination piles.
   * Checks for validity of the move before making it, eliminating rule breaking
   * moves along the way.
   *
   * @param srcPile  the 0-based index (from the left) of the pile to be moved
   * @param numCards how many cards to be moved from that pile
   * @param destPile the 0-based index (from the left) of the destination pile for the moved cards
   */

  public void movePile(int srcPile, int numCards, int destPile) {

    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }
    if (srcPile < 0 || srcPile >= tableau.size()) {
      throw new IllegalArgumentException("source pile does not exist");
    }
    if (destPile < 0 || destPile >= tableau.size()) {
      throw new IllegalArgumentException("destination pile does not exist");
    }
    if (srcPile == destPile) {
      throw new IllegalArgumentException(
          "source pile and destination pile are the same, no change would occur");
    }

    TableauPile source = tableau.get(srcPile);
    TableauPile destination = tableau.get(destPile);

    if (numCards > source.size() || numCards <= 0) {
      throw new IllegalArgumentException("Trying to move to many cards.");
    }


    List<ExtendedCard> movingCards = source.getBottomCards(numCards);
    if (!destination.canAddCard(movingCards.get(0))) {
      throw new IllegalStateException("Can't add card to destination");
    }

    source.removeBottomCards(numCards);
    for (ExtendedCard card : movingCards) {
      destination.addCard(card);
    }


  }

  @Override
  protected boolean canMoveTo(ExtendedCard source, ExtendedCard destination) {
    return sameColor(source, destination) && destination.getValue() == source.getValue() + 1;
  }


  @Override
  public int getNumRows() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }
    return tableau.size();

  }





  @Override
  public int getPileHeight(int pileNum) throws IllegalArgumentException, IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }

    if (pileNum < 0 || pileNum > tableau.size()) {
      throw new IllegalArgumentException("invalid pile index");
    }
    return tableau.get(pileNum).size();


  }



}

