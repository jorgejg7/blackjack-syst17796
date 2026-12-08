/**
 * SYST 17796 Project - Blackjack
 * Modified by Roshan Roby, December 2026
 */
package ca.sheridancollege.project;

/**
 * The computer-controlled dealer. Hits until its hand reaches at least 17.
 *
 * @author Roshan Roby
 */
public class Dealer extends Player {

    private static final int STAND_VALUE = 17; // dealer stands at 17 or more

    private final Hand hand; // the dealer's cards for this round
    private final Deck deck; // shared deck to draw from

    /**
     * Creates the dealer with an empty hand.
     *
     * @param deck the deck the dealer draws from
     */
    public Dealer(Deck deck) {
        super("Dealer");
        this.deck = deck;
        this.hand = new Hand();
    }

    /**
     * @return the dealer's hand
     */
    public Hand getHand() {
        return hand;
    }

    /**
     * Shows only the dealer's first card while the players take their turns.
     */
    public void showUpCard() {
        System.out.println("Dealer shows: " + hand.showCards().get(0) + " and one hidden card");
    }

    /**
     * Reveals the hidden card, then hits until the hand is 17 or more.
     */
    @Override
    public void play() {
        System.out.println("Dealer reveals: " + hand + " (Total: " + hand.getValue() + ")");

        while (hand.getValue() < STAND_VALUE) {
            BlackjackCard card = deck.dealCard();
            hand.addCard(card);
            System.out.println("Dealer draws " + card + " (Total: " + hand.getValue() + ")");
        }

        if (hand.isBust()) {
            System.out.println("Dealer busts!");
        } else {
            System.out.println("Dealer stands on " + hand.getValue() + ".");
        }
    }
}
