package klondike.model.hw02;


import java.util.ArrayList;
import java.util.List;

/**
 * Tableau Pile sets the responsibilities the pile needs to check for in order
 * for the game to follow the rules.
 * Slightly different from foundation pile in the sense that the rules for
 * the players Tableau pile is different from the rules for the foundation pile
 * Rules that are different are this pile must start with king, the other must
 * start with Ace, and this pile checks suit and only works if it's the opposite.
 */

public class TableauPile implements Pile {
  private final List<ExtendedCard> cards = new ArrayList<>();


  private boolean isBlack(ExtendedCard card) {
    return (card.getSuit().equals("♣") || card.getSuit().equals("♠"));
  }

  private boolean isOppositeColor(ExtendedCard card1, ExtendedCard card2) {
    return (isBlack(card1) && !isBlack(card2) || isBlack(card2) && !isBlack(card1));
  }

  /**
   * Class allows for tableau piles to have cards added
   * on the start of the game.
   *
   * @param card card in the game.
   */
  public void startGameAddCard(final ExtendedCard card) {
    cards.add(card);
  }

  @Override
  public void addCard(final ExtendedCard card) {
    if (!canAddCard(card)) {
      throw new IllegalArgumentException("Can't add card to tableau pile");
    }
    cards.add(card);
  }

  @Override
  public ExtendedCard removeCard() {
    return cards.remove(cards.size() - 1);
  }

  @Override
  public boolean isEmpty() {
    return cards.isEmpty();
  }

  @Override
  public int size() {
    return cards.size();
  }

  @Override
  public Card isVisible() {
    if (cards.isEmpty()) {
      return null;
    }
    return cards.get(cards.size() - 1);
  }

  @Override
  public boolean canAddCard(ExtendedCard card) {
    if (cards.isEmpty()) {
      return card.getValue() == 13;
    }

    ExtendedCard topCard = (ExtendedCard) isVisible();
    boolean oppositeColor = isOppositeColor(card, topCard);
    boolean correctValue = card.getValue() == topCard.getValue() - 1;

    return oppositeColor && correctValue;
  }

  /**
   * Gets the bottom cards from the pile.
   *
   * @param numCards number of cards.
   * @return list of cards
   */
  public List<ExtendedCard> getBottomCards(int numCards) {
    if (numCards <= 0 || numCards > cards.size()) {
      throw new IllegalArgumentException("Selected number of cards is invalid");
    }
    return new ArrayList<>(cards.subList(cards.size() - numCards, cards.size()));
  }


  /**
   * A helped for BasicKlondike to be able to move a set of cards, not just one.
   * Very important for transferring a group of cards from a source and putting it
   * in the destination pile.
   *
   * @param numCards the amount of cards wanted to move from the bottom.
   */
  public void removeBottomCards(int numCards) {
    if (numCards <= 0 || numCards > cards.size()) {
      throw new IllegalArgumentException("Can't remove bottom cards");
    }
    for (int movedCards = 0; movedCards < numCards; movedCards++) {
      cards.remove(cards.size() - 1);
    }


  }

  public List<ExtendedCard> getCards() {
    return cards;
  }
}

