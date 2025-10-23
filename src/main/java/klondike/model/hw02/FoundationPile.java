package klondike.model.hw02;

import java.util.ArrayList;
import java.util.List;

/**
 * Sets the rules for the foundation piles, otherwise known as the piles
 * you put the card into at the end. Allows for checking if you can add cards,remove cards
 * if the card is visible. This class is important as it has unique rules that differ from
 * tableauPile. They follow different rules so we must seperate their rules.
 */

public class FoundationPile implements Pile {
  private final List<ExtendedCard> cards = new ArrayList<>();


  @Override
  public Card removeCard() {
    if (cards.isEmpty()) {
      throw new IllegalStateException("Pile is empty, cannot remove.");
    }
    return cards.remove(cards.size() - 1);
  }

  @Override
  public void addCard(ExtendedCard card) {
    if (!canAddCard(card)) {
      throw new IllegalStateException("Can't add card this card to the foundation pile.");
    }
    cards.add(card);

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
  public boolean canAddCard(ExtendedCard c) {
    if (cards.isEmpty()) {
      return c.getValue() == 1;
    }
    ExtendedCard topCard = (ExtendedCard) isVisible();
    return c.getSuit().equals(topCard.getSuit()) && c.getValue() == topCard.getValue();
  }

  public List<ExtendedCard> getCards() {
    return cards;
  }


}
