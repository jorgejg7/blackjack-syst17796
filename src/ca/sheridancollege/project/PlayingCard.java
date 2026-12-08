/**
 * SYST 17796 Project - Blackjack
 * Modified by Jorge Galioto and Roshan Roby, December 2026
 */
package ca.sheridancollege.project;

/**
 * A standard playing card. Rank and suit cannot change after the card is made.
 */
public class PlayingCard extends Card {

    private final Rank rank;
    private final Suit suit;

    /**
     * @param rank the card's rank
     * @param suit the card's suit
     */
    public PlayingCard(Rank rank, Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    /**
     * @return the card's rank
     */
    public Rank getRank() {
        return rank;
    }

    /**
     * @return the card's suit
     */
    public Suit getSuit() {
        return suit;
    }

    /**
     * @return the card's Blackjack value (ace counts as 11 here)
     */
    public int getValue() {
        return rank.getValue();
    }

    /**
     * @return the card as text, for example "King of Hearts"
     */
    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
