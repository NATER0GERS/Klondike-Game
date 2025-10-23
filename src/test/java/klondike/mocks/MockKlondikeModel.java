package klondike.mocks;

import java.util.ArrayList;
import java.util.List;
import klondike.model.hw02.Card;
import klondike.model.hw02.KlondikeModel;

/**
 * A mock KlondikeModel that records method calls for testing the controller.
 * The game is not actually played but allows for testing each method and to ensure
 * the controller is calling correctly and the methods do not fail.
 */
public class MockKlondikeModel implements KlondikeModel<Card> {
  private final StringBuilder log;
  private final int score = 0;
  private final boolean gameOver = false;
  private boolean started = false;


  /**
   * Constructor, tracks all calls the controller makes to the model for testing.
   *
   * @param log important for tracking how the controller is working.
   */
  public MockKlondikeModel(StringBuilder log) {
    this.log = log;
  }

  @Override
  public void startGame(List<Card> deck, boolean shuffle, int numPiles, int numDraw)
      throws IllegalArgumentException, IllegalStateException {
    log.append("startGame called with numPiles=")
        .append(numPiles).append(" numDraw=").append(numDraw)
        .append(" shuffle=").append(shuffle).append("\n");
    started = true;
  }

  @Override
  public void movePile(int srcPile, int numCards, int destPile)
      throws IllegalArgumentException, IllegalStateException {
    //52 because the largest deck for simplicity is 52.
    if (srcPile < 0 || destPile < 0 || numCards <= 0 || srcPile >= 52 || destPile >= 52) {
      throw new IllegalArgumentException("Invalid pile index or number of cards");
    }
    log.append(String.format("movePile(%d, %d, %d)\n", srcPile, numCards, destPile));
  }

  @Override
  public void moveDraw(int destPile)
      throws IllegalArgumentException, IllegalStateException {
    log.append("moveDraw(").append(destPile).append(")\n");
  }

  @Override
  public void moveToFoundation(int srcPile, int foundationPile)
      throws IllegalArgumentException, IllegalStateException {
    log.append(String.format("moveToFoundation(%d, %d)\n", srcPile, foundationPile));
  }

  @Override
  public void moveDrawToFoundation(int foundationPile)
      throws IllegalArgumentException, IllegalStateException {
    log.append("moveDrawToFoundation(").append(foundationPile).append(")\n");
  }

  @Override
  public void discardDraw() throws IllegalStateException {
    log.append("discardDraw()\n");
  }

  @Override
  public boolean isGameOver() {
    log.append("isGameOver()\n");
    return gameOver;
  }

  @Override
  public int getScore() {
    log.append("getScore()\n");
    return score;
  }

  @Override
  public List<Card> createNewDeck() {
    return new ArrayList<>();
  }

  @Override
  public int getNumRows() {
    return 0;
  }

  @Override
  public int getNumPiles() {
    return 0;
  }

  @Override
  public int getNumDraw() {
    return 0;
  }

  @Override
  public int getPileHeight(int pileNum) {
    return 0;
  }

  @Override
  public Card getCardAt(int pileNum, int card) {
    return null;
  }

  @Override
  public Card getCardAt(int foundationPile) {
    return null;
  }

  @Override
  public boolean isCardVisible(int pileNum, int card) {
    return false;
  }

  @Override
  public List<Card> getDrawCards() {
    return new ArrayList<>();
  }

  @Override
  public int getNumFoundations() {
    return 0;
  }
}


