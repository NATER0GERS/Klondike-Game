package klondike.model.hw02;

import java.util.Objects;

/**
 * CardModel is intended to model a card in the game of Klondike.
 * It creates values for the cards, such as 3 of hearts and king of diamonds.
 */


public class CardModel implements ExtendedCard {

  private final String suit;
  private final int value;
  private boolean visible = false;

  /**
   * Checks for exceptions for values too high or too low, or if it has no suit.
   * If it passes its suit and value are returned.
   *
   * @param value card value 2 through Ace.
   * @param suit  1 of 4 suits a card can be.
   */
  public CardModel(int value, String suit) {
    if (value < 1) {
      throw new IllegalArgumentException("Value cannot be below 1");

    } else if (value > 13) {
      throw new IllegalArgumentException("Value cannot be above 14");
    }

    if (!suit.equals("♣") && !suit.equals("♢") && !suit.equals("♡") && !suit.equals("♠")) {
      throw new IllegalArgumentException("suit cannot be anything but ♣, ♢, ♡, or ♠");
    }

    this.suit = suit;
    this.value = value;
    this.visible = false;


  }

  @Override
  public int getValue() {
    return value;
  }

  @Override
  public String getSuit() {
    return suit;
  }

  /**
   * Converts all values to String and for the weird cases of Jack, Queen, King, and Ace.
   *
   * @return value of card and its suit.
   */
  public String toString() {


    String cardValue;
    switch (value) {
      case 11 -> cardValue = "J";
      case 12 -> cardValue = "Q";
      case 13 -> cardValue = "K";
      case 1 -> cardValue = "A";
      default -> cardValue = String.valueOf(value);
    }
    return cardValue + suit;
  }


  /**
   * It checks to see if 2 cards in the memory are the same by checking value and suit.
   * If they are both a math, they become 1.
   *
   * @param obj the thing we are comparing that too.
   * @return 2 objects are equal, return true, 2 objects are not equal, return false.
   */

  @Override
  public boolean equals(Object obj) {
    if (!(obj instanceof CardModel that)) {
      return false;
    }
    return this.suit.equals(that.suit) && this.value == that.value;
  }

  @Override
  public int hashCode() {
    return Objects.hash(suit, value);
  }

  public boolean isVisible() {
    return visible;
  }

  public void setVisible(boolean visible) {
    this.visible = visible;
  }
}



