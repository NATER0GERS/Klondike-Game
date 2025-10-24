package klondike.model.hw04;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import klondike.model.hw02.CardModel;
import klondike.model.hw02.ExtendedCard;
import klondike.model.hw02.FoundationPile;
import klondike.model.hw02.KlondikeModel;
import klondike.model.hw02.TableauPile;


/**
 * Abstract class to remove code duplication. Implements all the methods of KlondikeModel that
 * are the same rules for BasicKlondike and WhiteHead klondike and allows for either game to
 * change the rules accordingly. Many of the rules are the same but a slight variation means an
 * abstract is perfect for this scenario.
 */
public abstract class AbstractKlondike implements KlondikeModel<ExtendedCard> {
  public final List<FoundationPile> foundation = new ArrayList<>();
  protected final List<ExtendedCard> discardPile = new ArrayList<>();
  protected final List<TableauPile> tableau = new ArrayList<>();
  protected final List<ExtendedCard> drawPile = new ArrayList<>();
  protected List<ExtendedCard> playPile = new ArrayList<>();
  protected int numPiles;
  protected int numDraw;
  protected boolean gameStarted;

  /**
   * Start game is responsible for getting a created deck, shuffling,
   * clearing all the piles when the game starts, and allows for cards to enter
   * different piles. Very important method.
   *
   * @param deck     the deck to be dealt.
   * @param shuffle  if {@code false}, use the order as given by {@code deck},
   *                 otherwise use a randomly shuffled order
   * @param numPiles number of piles to be dealt
   * @param numDraw  maximum number of draw cards available at a time
   */
  @Override
  public void startGame(List<ExtendedCard> deck, boolean shuffle, int numPiles, int numDraw) {
    if (deck == null || deck.contains(null) || numPiles <= 0 || numDraw <= 0) {
      throw new IllegalArgumentException("deck is null or piles are invalid.");
    }

    int minCardsNeeded = (numPiles * (numPiles + 1)) / 2;
    if (deck.size() < minCardsNeeded) {
      throw new IllegalArgumentException("Deck too small");
    }

    if (gameStarted) {
      throw new IllegalStateException("Game already started.");
    }
    for (ExtendedCard card : deck) {
      if (card == null) {
        throw new IllegalArgumentException("card in deck is null.");
      }
    }


    List<ExtendedCard> currentDeck = new ArrayList<>(deck);
    if (shuffle) {
      Collections.shuffle(currentDeck);
    }
    //clear all piles.
    tableau.clear();
    foundation.clear();
    playPile.clear();
    drawPile.clear();

    int index = 0;

    for (int pileNum = 0; pileNum < numPiles; pileNum++) {
      tableau.add(new TableauPile());
    }

    for (int pileCount = 0; pileCount < numPiles; pileCount++) {
      for (int pileNum = pileCount; pileNum < numPiles && index < currentDeck.size(); pileNum++) {
        ExtendedCard card = currentDeck.get(index++);
        card.setVisible(shouldCardBeVisible(pileNum, pileCount));
        tableau.get(pileNum).startGameAddCard(card);
      }
    }

    int drawCount = Math.min(numDraw, currentDeck.size() - index);
    for (int count = 0; count < drawCount; count++) {
      drawPile.add(currentDeck.get(index++));
    }
    playPile = new ArrayList<>(currentDeck.subList(index, currentDeck.size()));


    for (int foundationIdx = 0; foundationIdx < 4; foundationIdx++) {
      foundation.add(new FoundationPile());
    }

    this.numDraw = numDraw;
    this.numPiles = numPiles;
    this.gameStarted = true;
  }

  /**
   * shouldCardBeVisible allows for checking what card should be visible,
   * subclasses can override to their respective rules.
   *
   * @param pileCount the card position within the pile
   * @param pileNum   the index of pile.
   * @return only top card is visible
   */
  protected boolean shouldCardBeVisible(int pileCount, int pileNum) {
    return pileCount == pileNum;
  }

  @Override
  public List<ExtendedCard> createNewDeck() {
    List<ExtendedCard> deck = new ArrayList<>();
    String[] suits = {"♣", "♡", "♠", "♢"};
    for (int value = 1; value <= 13; value++) {
      for (String suit : suits) {
        deck.add(new CardModel(value, suit));
      }
    }
    return deck;
  }

  @Override
  public int getNumRows() {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }
    return tableau.size();
  }

  @Override
  public int getNumPiles() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }

    int maxHeight = 0;
    for (TableauPile pile : tableau) {
      maxHeight = Math.max(maxHeight, pile.size());
    }
    return maxHeight;
  }

  @Override
  public int getNumDraw() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }
    return numDraw;
  }

  /**
   * Check if game started, if it has, check draw and discard, if neither are empty
   * game is not over. Check basic conditions like if a card can be moved to foundation
   * game cannot be over. if a source pile is not empty, the game cant be over. If you can add
   * a source pile to a target file, game is not over.
   *
   * @return game is over or not.
   * @throws IllegalStateException if game is not started.
   */

  @Override
  public boolean isGameOver() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }

    if (!drawPile.isEmpty() || !discardPile.isEmpty()) {
      return false;
    }

    for (int sourcePileIndex = 0; sourcePileIndex < tableau.size(); sourcePileIndex++) {
      TableauPile sourcePile = tableau.get(sourcePileIndex);

      if (!sourcePile.isEmpty()) {
        ExtendedCard topSourceCard = sourcePile.getCards()
            .get(sourcePile.size() - 1);

        for (FoundationPile foundationPile : foundation) {
          if (foundationPile.canAddCard(topSourceCard)) {
            return false;
          }
        }
        for (int targetPileIndex = 0; targetPileIndex < tableau.size(); targetPileIndex++) {
          if (sourcePileIndex != targetPileIndex) {
            TableauPile targetPile = tableau.get(targetPileIndex);
            if (targetPile.canAddCard(topSourceCard)) {
              return false;
            }
          }
        }
      }
    }

    return true;
  }

  @Override
  public int getScore() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }

    int score = 0;

    for (FoundationPile pile : foundation) {
      if (!pile.isEmpty()) {
        score += pile.getCards().get(pile.size() - 1).getValue();
      }
    }
    return score;
  }

  @Override
  public int getPileHeight(int pileNum) throws IllegalArgumentException, IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }

    if (pileNum < 0 || pileNum >= tableau.size()) {
      throw new IllegalArgumentException("invalid pile index");
    }
    return tableau.get(pileNum).size();


  }

  @Override
  public ExtendedCard getCardAt(int pileNum, int card)
      throws IllegalArgumentException, IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }

    if (pileNum < 0 || pileNum >= tableau.size()) {
      throw new IllegalArgumentException("coordinates do not exist");
    }

    TableauPile pile = tableau.get(pileNum);

    if (pile.isEmpty()) {
      throw new IllegalArgumentException("pile is empty");
    }

    if (card < 0 || card >= pile.size()) {
      throw new IllegalArgumentException("coordinates do not exist");

    }

    if (!pile.getCards().get(card).isVisible()) {
      throw new IllegalArgumentException("card is not visible");
    }

    return pile.getCards().get(card);

  }

  @Override
  public ExtendedCard getCardAt(int foundationPile)
      throws IllegalArgumentException, IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }
    if (foundationPile < 0 || foundationPile >= foundation.size()) {
      throw new IllegalArgumentException("foundation pile number is invalid");
    }

    FoundationPile pile = foundation.get(foundationPile);

    if (pile.isEmpty()) {
      return null;
    }
    return (ExtendedCard) pile.isVisible();

  }

  @Override
  public boolean isCardVisible(int pileNum, int card)
      throws IllegalArgumentException, IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");

    }
    if (pileNum < 0 || pileNum >= tableau.size()) {
      throw new IllegalArgumentException("pile number is invalid");
    }
    TableauPile pile = tableau.get(pileNum);

    if (card < 0 || card >= pile.size()) {
      throw new IllegalArgumentException("card number is invalid");
    }

    return pile.getCards().get(card).isVisible();

  }

  @Override
  public List<ExtendedCard> getDrawCards() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }

    return new ArrayList<>(drawPile);

  }

  @Override
  public int getNumFoundations() throws IllegalStateException {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }
    return foundation.size();

  }

  /**
   * allows for moving of a card from the discard pile to a destination in tableau.
   *
   * @param destPile the 0-based index (from the left) of the destination pile for the card.
   */
  @Override
  public void moveDraw(int destPile) {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }
    if (destPile < 0 || destPile >= tableau.size()) {
      throw new IllegalArgumentException("destination pile does not exist");
    }
    if (discardPile.isEmpty()) {
      throw new IllegalStateException("discard pile is empty");
    }

    ExtendedCard topDrawCard = discardPile.remove(discardPile.size() - 1);
    TableauPile destination = tableau.get(destPile);


    if (!destination.isEmpty()) {
      ExtendedCard destCard = destination.getCards().get(destination.size() - 1);


      if (!canMoveTo(topDrawCard, destCard)) {
        discardPile.add(topDrawCard);
        throw new IllegalStateException("Can't add card to destination");
      }
      destination.addCard(topDrawCard);
    }
  }

  /**
   * Rule for if cards can be moved from 1 pile to another, rule depends on game type.
   *
   * @param source      source pile
   * @param destination destination pile
   * @return true if you can move, false otherwise.
   */
  protected abstract boolean canMoveTo(ExtendedCard source, ExtendedCard destination);

  /**
   * Check if 2 cards are the same color, either both red or both black.
   *
   * @param cardA card 1 of 2 to check
   * @param cardB card 2 of 2 to check
   * @return card A and B are same color or not.
   */
  protected boolean sameColor(ExtendedCard cardA, ExtendedCard cardB) {
    return (isRed(cardA) && isRed(cardB)) || (isBlack(cardA) && isBlack(cardB));
  }

  /**
   * Is the card 1 of 2 suits that means it is a red suit.
   *
   * @param card card to check for suit.
   * @return card is a diamond or heart.
   */
  protected boolean isRed(ExtendedCard card) {
    return card.getSuit().equals("♡") || card.getSuit().equals("♢");
  }

  /**
   * Is the card 1 of 2 black suits.
   *
   * @param card card to check for suit.
   * @return card is black or not.
   */
  protected boolean isBlack(ExtendedCard card) {
    return card.getSuit().equals("♠") || card.getSuit().equals("♣");
  }

  /**
   * move card from the source pile to the foundation pile.
   * Checks for illegal moves first and if it passes, a card is moved from pile to pile.
   *
   * @param srcPile        the 0-based index (from the left) of the pile to move a card
   * @param foundationPile the 0-based index (from the left) of the foundation pile to place card
   */
  @Override
  public void moveToFoundation(int srcPile, int foundationPile) {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }

    if (foundationPile < 0 || foundationPile >= foundation.size()) {
      throw new IllegalArgumentException("invalid foundation index");
    }

    if (srcPile < 0 || srcPile >= tableau.size()) {
      throw new IllegalArgumentException("invalid source pile");
    }

    TableauPile source = tableau.get(srcPile);
    if (source.isEmpty()) {
      throw new IllegalArgumentException("source pile is empty");
    }

    ExtendedCard topCard = source.getCards().get(source.size() - 1);
    FoundationPile destination = foundation.get(foundationPile);

    if (destination.isEmpty()) {
      if (topCard.getValue() != 1) {
        throw new IllegalStateException("only an ace can start the foundation pile.");

      }
    } else {

      ExtendedCard foundationTop = (ExtendedCard) destination.isVisible();
      if (!foundationTop.getSuit().equals(topCard.getSuit())
          || topCard.getValue() != foundationTop.getValue() + 1) {
        throw new IllegalStateException("Card cannot be placed on foundation pile.");
      }
    }
    source.removeCard();
    destination.addCard(topCard);

  }

  /**
   * moves the draw card from the top straight to the foundation.
   *
   * @param foundationPile the 0-based index (from the left) of the foundation pile to place card
   */
  @Override
  public void moveDrawToFoundation(int foundationPile) {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }

    if (foundationPile < 0 || foundationPile >= foundation.size()) {
      throw new IllegalArgumentException("invalid foundation index, foundation does not exist");
    }

    if (discardPile.isEmpty()) {
      throw new IllegalStateException("discard pile is empty");
    }

    ExtendedCard topMostDraw = discardPile.get(discardPile.size() - 1);

    FoundationPile destination = foundation.get(foundationPile);

    if (!destination.canAddCard(topMostDraw)) {
      throw new IllegalStateException("Cannot add card to destination");
    }

    discardPile.remove(discardPile.size() - 1);
    destination.addCard(topMostDraw);


  }

  @Override
  public void discardDraw() {
    if (!gameStarted) {
      throw new IllegalStateException("Game not started.");
    }

    if (drawPile.isEmpty()) {
      if (discardPile.isEmpty()) {
        throw new IllegalStateException("No card in discard and draw piles");
      }
      Collections.reverse(discardPile);
      drawPile.addAll(discardPile);
      discardPile.clear();

    }
    if (drawPile.isEmpty()) {
      throw new IllegalStateException("No card in draw pile.");
    }

    ExtendedCard discarded = drawPile.remove(0);
    discardPile.add(discarded);
  }

}


