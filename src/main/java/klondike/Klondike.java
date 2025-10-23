package klondike;


import java.io.InputStreamReader;
import klondike.controller.KlondikeController;
import klondike.controller.KlondikeTextualController;
import klondike.model.hw02.ExtendedCard;
import klondike.model.hw02.KlondikeModel;
import klondike.model.hw04.KlondikeCreator;

/**
 * Class to play game and select game mode, choose pile amounts and all the
 * things that are variable.
 */

public final class Klondike {

  /**
   * Entry point for the program using the command line.
   *
   * @param args command line inputs.
   */
  public static void main(String[] args) {
    if (args.length < 1) {
      throw new IllegalArgumentException("Please enter a game type, basic or whitehead");
    }

    KlondikeModel<ExtendedCard> model;
    int numPiles = 7;
    int numDraw = 3;

    switch (args[0].toUpperCase()) {
      case "BASIC":
        model = KlondikeCreator.create(KlondikeCreator.GameType.BASIC);
        break;
      case "WHITEHEAD":
        model = KlondikeCreator.create(KlondikeCreator.GameType.WHITEHEAD);
        break;
      default:
        throw new IllegalArgumentException("Invalid game type");
    }

    try {
      if (args.length >= 2) {
        numPiles = Integer.parseInt(args[1]);
      }
      if (args.length >= 3) {
        numDraw = Integer.parseInt(args[2]);
      }
    } catch (NumberFormatException e) {
      System.out.println("invalid pile amount or draw amount, DEFAULTS used");
      numPiles = 7;
      numDraw = 3;
    }
    KlondikeController controller = new KlondikeTextualController(
        new InputStreamReader(System.in),
        System.out
    );

    controller.playGame(model, model.createNewDeck(), true, numPiles, numDraw);

  }

}


