package klondike.controller;

import java.util.List;
import klondike.model.hw02.Card;
import klondike.model.hw02.KlondikeModel;


/**
 * Controller for the game of Klondike.
 * Receives input, changing the model to an updated version and outputting the
 * appendable for the user to see.
 */
public interface KlondikeController {

  /**
   * Play Game is the official start of a new game.
   *
   * @param model    model of the game.
   * @param deck     deck of cards the game is played with.
   * @param shuffle  whether the cards are shuffled or not.
   * @param numPiles how many piles is the game played with.
   * @param numDraw  how many draw piles the game is played with.
   * @param <C>      the array of cards used in the game.
   */
  <C extends Card> void playGame(KlondikeModel<C> model, List<C> deck,
                                 boolean shuffle, int numPiles, int numDraw);
}
