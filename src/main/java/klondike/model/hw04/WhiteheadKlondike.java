package klondike.model.hw04;

import java.util.List;
import klondike.model.hw02.ExtendedCard;
import klondike.model.hw02.TableauPile;


/**
 * Whitehead is a variation of klondike that uses same suit descending while every card
 * is face up. A slight variation in rules are changed to make the game completely unique
 * from BasicKlondike.
 */
public class WhiteheadKlondike extends AbstractKlondike {

  @Override
  protected boolean shouldCardBeVisible(int pileCount, int pileNum) {
    return true;
  }

  /**
   * Moving pile from source to destination following the rules of must be same suit
   * and descending value.
   *
   * @param srcPile  the 0-based index (from the left) of the pile to be moved
   * @param numCards how many cards to be moved from that pile
   * @param destPile the 0-based index (from the left) of the destination pile for the moved cards
   */
  @Override
  public void movePile(int srcPile, int numCards, int destPile) {

    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }

    if (srcPile < 0 || srcPile >= tableau.size()) {
      throw new IllegalArgumentException("Source pile does not exist");
    }

    if (destPile < 0 || destPile >= tableau.size()) {
      throw new IllegalArgumentException("Destination pile does not exist");
    }

    if (srcPile == destPile) {
      throw new IllegalArgumentException("Source and destination pile are the same");
    }

    TableauPile source = tableau.get(srcPile);
    TableauPile destination = tableau.get(destPile);

    if (numCards > source.size() || numCards <= 0) {
      throw new IllegalArgumentException("Invalid number of cards to move");
    }

    List<ExtendedCard> movingCards = source.getBottomCards(numCards);

    for (int card = 0; card < movingCards.size() - 1; card++) {
      ExtendedCard upper = movingCards.get(card);
      ExtendedCard lower = movingCards.get(card + 1);

      if (!upper.getSuit().equals(lower.getSuit())
          || upper.getValue() != lower.getValue() + 1) {
        throw new IllegalStateException("Cards must be same-suit and descending");
      }
    }


    if (!destination.isEmpty()) {
      ExtendedCard topDestCard = destination.getCards().get(destination.size() - 1);
      ExtendedCard topMovingCard = movingCards.get(0);

      if (!sameColor(topMovingCard, topDestCard)
          || topDestCard.getValue() != topMovingCard.getValue() + 1) {
        throw new IllegalStateException("Invalid move: wrong color or value");
      }
    }

    source.removeBottomCards(numCards);
    for (ExtendedCard card : movingCards) {
      destination.addCard(card);
    }

  }


  @Override
  protected boolean canMoveTo(ExtendedCard source, ExtendedCard destination) {
    return source.getSuit().equals(destination.getSuit())
        && source.getValue() == destination.getValue() - 1;
  }

}


