package klondike.controller;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import klondike.model.hw02.Card;
import klondike.model.hw02.ExtendedCard;
import klondike.model.hw02.KlondikeModel;
import klondike.view.KlondikeTextualView;


/**
 * Controller that takes in a user input, and outlays the games current state.
 * Asks for a user input on what moves to make, and then edits the game with the users
 * request assuming it is valid. Should end with telling you, you won or if they quit then
 * game is over and their final score.
 */
public class KlondikeTextualController implements KlondikeController {
  private final Scanner scan;
  private final Appendable out;


  /**
   * Constructor for the controller that takes in an input as readable and outlays
   * an input known as appendable.
   *
   * @param in  input from the user.
   * @param out output of the game.
   */
  public KlondikeTextualController(Readable in, Appendable out) {
    if (in == null || out == null) {
      throw new IllegalArgumentException("readable or appendable cannot be null");
    }
    this.out = out;
    this.scan = new Scanner(in);

  }

  /**
   * Need to add GameWon to check if user wins for special message. Cannot say
   * game over when win based on assignment so we must implement a way to check
   * if the user actually wins for a unique message.
   *
   * @param model model of klondike game.
   * @return player won the game or not.
   */
  private boolean isGameWon(KlondikeModel<?> model) {
    int numFoundations = model.getNumFoundations();
    for (int foundation = 0; foundation < numFoundations; foundation++) {
      try {
        ExtendedCard topCard = (ExtendedCard) model.getCardAt(foundation);
        if (topCard == null || topCard.getValue() != 13) {
          return false;
        }
      } catch (Exception e) {
        return false;
      }
    }
    return true;
  }


  @Override
  public <C extends Card> void playGame(KlondikeModel<C> model, List<C> deck,
                                        boolean shuffle, int numPiles, int numDraw) {
    if (model == null) {
      throw new IllegalArgumentException("model cannot be null");
    }
    KlondikeTextualView view = new KlondikeTextualView(model, out);

    try {
      try {
        model.startGame(deck, shuffle, numPiles, numDraw);
      } catch (IllegalArgumentException e) {
        throw new IllegalStateException("Game cannot be started.", e);
      }

      printGameState(view, model);

      while (!model.isGameOver()) {
        try {
          boolean successfulMove = readInput(model);
          if (successfulMove && !model.isGameOver()) {
            printGameState(view, model);
          }
        } catch (QuitException e) {
          transmitGameQuit(view, model);
          return;
        }
      }
      transmitGameOver(view, model);
    } catch (IOException | NoSuchElementException e) {
      throw new IllegalStateException("unable to read input", e);
    }
  }

  /**
   * Print message for user to see.
   *
   * @param message message the user will see in output.
   * @throws IOException if input or output fails.
   */
  private void transmit(String message) throws IOException {
    out.append(message).append("\n");
  }

  private void printGameState(KlondikeTextualView view, KlondikeModel<?> model) throws IOException {
    view.render();
    transmit("Score: " + model.getScore());
  }


  private int readInt() throws IOException {
    while (scan.hasNext()) {
      String token = scan.next();
      if (token.equalsIgnoreCase("q")) {
        throw new QuitException();
      }
      try {
        return Integer.parseInt(token);
      } catch (NumberFormatException e) {
        transmit("Invalid move. Play again.");
      }
    }
    throw new NoSuchElementException();
  }

  private boolean readInput(KlondikeModel<?> model) throws IOException {
    if (!scan.hasNext()) {
      throw new NoSuchElementException();
    }
    String input = scan.next();

    if (input.equalsIgnoreCase("q")) {
      throw new QuitException();
    }

    try {
      if (input.equalsIgnoreCase("mpp")) {
        model.movePile(readInt() - 1, readInt(), readInt() - 1);
      } else if (input.equalsIgnoreCase("md")) {
        model.moveDraw(readInt() - 1);
      } else if (input.equalsIgnoreCase("mpf")) {
        model.moveToFoundation(readInt() - 1, readInt() - 1);
      } else if (input.equalsIgnoreCase("mdf")) {
        model.moveDrawToFoundation(readInt() - 1);
      } else if (input.equalsIgnoreCase("dd")) {
        model.discardDraw();
      } else {
        transmit("Invalid move. Play again.");
        return false;
      }
      return true;
    } catch (IllegalArgumentException | IllegalStateException e) {
      transmit("Invalid move. Play again. " + e.getMessage());
      return false;
    }
  }

  private void transmitGameOver(KlondikeTextualView view, KlondikeModel<?> model)
      throws IOException {
    view.render();
    if (isGameWon(model)) {
      transmit("You win!");
    } else {
      transmit("Game over. Score: " + model.getScore());
    }
  }

  private void transmitGameQuit(KlondikeTextualView view, KlondikeModel<?> model)
      throws IOException {
    transmit("Game quit!");
    transmit("State of game when quit:");
    transmit("Score: " + model.getScore());
  }

  private static class QuitException extends RuntimeException {
  }
}




