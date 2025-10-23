package klondike.view;

import java.io.IOException;
import java.util.List;
import klondike.model.hw02.Card;
import klondike.model.hw02.KlondikeModel;


/**
 * Textual view for Klondike Game. Turns methods create earlier into string form
 * this class organizes the methods to form a visual for the game of Klondike.
 */
public class KlondikeTextualView implements TextualView {
  private final KlondikeModel<?> model;
  private final Appendable out;

  /**
   * Allows for the model to be rendered.
   *
   * @param model the model of the game.
   */
  public KlondikeTextualView(KlondikeModel<?> model) {
    if (model == null) {
      throw new IllegalArgumentException("model is null");
    }
    this.model = model;
    this.out = System.out;

  }


  /**
   * A new constructor for a view that uses renders to an appendable.
   *
   * @param model model of the given game.
   * @param out   the output.
   */
  public KlondikeTextualView(KlondikeModel<?> model, Appendable out) {
    if (model == null || out == null) {
      throw new IllegalArgumentException("Model or appendable are null");
    }
    this.model = model;
    this.out = out;
  }

  @Override
  public String toString() {
    StringBuilder builder = new StringBuilder();

    builder.append("Draw: ");
    List<?> drawCards = model.getDrawCards();
    if (drawCards.isEmpty()) {
      builder.append("X");
    } else {
      for (int draw = 0; draw < drawCards.size(); draw++) {
        builder.append(drawCards.get(draw).toString());
        if (draw < drawCards.size() - 1) {
          builder.append(", ");
        }
      }
    }
    builder.append("\n");


    builder.append("Foundation: ");
    int numFoundations = model.getNumFoundations();
    for (int foundations = 0; foundations < numFoundations; foundations++) {
      Card topCard;
      try {
        topCard = model.getCardAt(foundations);
      } catch (IllegalStateException | IllegalArgumentException e) {
        topCard = null;
      }

      if (topCard == null) {
        builder.append("<none>");
      } else {
        builder.append(topCard);
      }
      if (foundations < numFoundations - 1) {
        builder.append(", ");
      }
    }
    builder.append("\n");


    int numPiles = model.getNumPiles();
    int maxHeight = 0;
    for (int pile = 0; pile < numPiles; pile++) {
      maxHeight = Math.max(maxHeight, model.getPileHeight(pile));
    }

    for (int row = 0; row < maxHeight; row++) {
      for (int pile = 0; pile < numPiles; pile++) {


        if (model.getPileHeight(pile) == 0) {
          if (row == 0) {
            builder.append("X");
          } else {
            builder.append(" ");
          }
        } else if (row >= model.getPileHeight(pile)) {
          builder.append(" ");
        } else if (!model.isCardVisible(pile, row)) {
          builder.append("  ?");
        } else {
          builder.append(model.getCardAt(pile, row).toString());
        }

        if (pile < numPiles - 1) {
          builder.append(" ");
        }
      }

      if (row < maxHeight - 1) {
        builder.append("\n");
      }
    }

    return builder.toString();
  }

  @Override
  public void render() throws IOException {
    out.append(this.toString());
  }


}




