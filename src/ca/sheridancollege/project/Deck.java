/**
 * SYST 17796 Project - Blackjack
 * Modified by Jorge Galioto and Roshan Roby, December 2026
 */
package ca.sheridancollege.project;

/**
 * A standard 52-card deck that refills itself when it runs out.
 */
public class Deck extends GroupOfCards {

    private static final int DECK_SIZE = 52;

    /**
     * Creates a full, shuffled deck.
     */
    public Deck() {
        super(DECK_SIZE);
        refill();
    }

    /**
     * Removes and returns the top card. Starts a new shuffled deck if empty.
     *
     * @return the card drawn
     */
    public PlayingCard drawCard() {
        if (showCards().isEmpty()) {
            refill();
        }
        return (PlayingCard) showCards().remove(0);
    }

    /**
     * Clears the deck, adds all 52 cards and shuffles them.
     */
    private void refill() {
        showCards().clear();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                showCards().add(new PlayingCard(rank, suit));
            }
        }
        shuffle();
    }
}
