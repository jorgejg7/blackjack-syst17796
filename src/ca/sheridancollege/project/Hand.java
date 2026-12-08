/**
 * SYST 17796 Project - Blackjack
 * Modified by Jorge Galioto and Roshan Roby, December 2026
 */
package ca.sheridancollege.project;

/**
 * The cards one player or the dealer holds. Works out its own total.
 */
public class Hand extends GroupOfCards {

    private static final int BLACKJACK = 21;
    private static final int ACE_ADJUSTMENT = 10; // ace changes from 11 to 1

    /**
     * Creates an empty hand.
     */
    public Hand() {
        super(0);
    }

    /**
     * @param card the card to add to this hand
     */
    public void addCard(PlayingCard card) {
        showCards().add(card);
    }

    /**
     * Adds up the cards. Aces count as 11, or 1 if 11 would go over 21.
     *
     * @return the hand's total
     */
    public int getTotal() {
        int total = 0;
        int aces = 0;

        for (Card card : showCards()) {
            PlayingCard playingCard = (PlayingCard) card;
            total += playingCard.getValue();
            if (playingCard.getRank() == Rank.ACE) {
                aces++;
            }
        }

        while (total > BLACKJACK && aces > 0) {
            total -= ACE_ADJUSTMENT;
            aces--;
        }
        return total;
    }

    /**
     * @return true if the total is over 21
     */
    public boolean isBust() {
        return getTotal() > BLACKJACK;
    }

    /**
     * @return true if the hand is exactly two cards totalling 21
     */
    public boolean isBlackjack() {
        return showCards().size() == 2 && getTotal() == BLACKJACK;
    }

    /**
     * Empties the hand for a new round.
     */
    public void clear() {
        showCards().clear();
    }

    /**
     * @return the cards as text, for example "[King of Hearts, 7 of Clubs]"
     */
    @Override
    public String toString() {
        return showCards().toString();
    }
}
