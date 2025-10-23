package klondike.hw04;

import klondike.model.hw02.BasicKlondike;
import klondike.model.hw02.ExtendedCard;
import klondike.model.hw02.KlondikeModel;

/**
 * Creates an instance of Klondike depending on the game type, if basic, call
 * basicKlondikes rules. If whitehead, call WhiteHeadKlondikes rules.
 */

public class KlondikeCreator {

  /**
   * Checks for which type is collected, and calls that game type, if known, throws.
   *
   * @param type value of parameter that determines game type.
   * @return instance of KlondikeModel, either basic or whitehead or argumentException.
   */
  public static KlondikeModel<ExtendedCard> create(GameType type) {
    switch (type) {
      case BASIC:
        return new BasicKlondike();

      case WHITEHEAD:
        return new WhiteheadKlondike();

      default:
        throw new IllegalArgumentException("Unknown game type " + type);
    }
  }


  /**
   * 2 Game types, BASIC and WHITEHEAD.
   */
  public enum GameType { BASIC, WHITEHEAD }


}
