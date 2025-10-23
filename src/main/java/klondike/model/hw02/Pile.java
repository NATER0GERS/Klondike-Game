package klondike.model.hw02;


/**
 * Interface Pile is intended to remove the need to repeat code for what a pile can and cant do.
 * foundation and tableau have similar usages of pile but have slightly different rules so pile
 * allows for creating the simple general rules pile follows.
 */

public interface Pile {

  /**
   * Takes the top card off the Pile. Allows for movement of cards between piles.
   *
   * @return the removed card from the pile.
   */
  Card removeCard();

  /**
   * Adds the card to the top of the pile.
   *
   * @param c C is the card we are adding to the pile.
   */
  void addCard(ExtendedCard c);


  /**
   * Checks to see if the pile is empty.
   * This is important because we cant remove a card from the pile if it
   * is empty.
   * For the rules of the game, only a kind can start a pile so if the pile is
   * empty it must start with a king, same goes for the foundation as only an ace
   * can start.
   *
   * @return true if pile is empty, false if not empty.
   */
  boolean isEmpty();


  /**
   * Checks the size of the pile, important for if a pile is full and for piles height.
   *
   * @return how many cards are in the pile as an int.
   */
  int size();


  /**
   * Checks what card is visible on the top of the pile.
   * Important for sequencing when adding to piles, if the desired move between piles
   * is valid.
   *
   * @return the card on the top of the pile.
   */
  Card isVisible();


  /**
   * Many rules of the game need to follow certain rules, like cards going in
   * numerical order, canAddCard checks if the card trying to be added is valid.
   *
   * @param c the card your current using.
   * @return true if card can be added, false if card cannot be added.
   */
  boolean canAddCard(ExtendedCard c);

}
