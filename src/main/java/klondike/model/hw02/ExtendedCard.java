package klondike.model.hw02;

/**
 * Extended Card allows me to call for the value of the card and call for the suit of the card.
 */

public interface ExtendedCard extends Card {

  /**
   * Call for the value of the created card.
   *
   * @return value of the card.
   */
  int getValue();


  /**
   * In order to know the suit of the card we must call get suit.
   *
   * @return the suit of the card.
   */
  String getSuit();

  /**
   * is the card visible or not.
   *
   * @return true if card is visible, false otherwise.
   */
  boolean isVisible();


  /**
   * Sets the card face up or face down.
   *
   * @param visible make visible true if face up, false if face down.
   */
  void setVisible(boolean visible);
}




