/**
 * SYST 17796 Project - Blackjack
 * Modified by Roshan Roby, December 2026
 */
package ca.sheridancollege.project;

import java.util.Scanner;

/**
 * A human player in Blackjack. Takes their turn by choosing to hit or stand.
 *
 * @author Roshan Roby
 */
public class BlackjackPlayer extends Player {

    private final Hand hand;      // the player's cards for this round
    private final Deck deck;      // shared deck to draw from
    private final Scanner input;  // reads the player's choices

    /**
     * Creates a player with an empty hand.
     *
     * @param name  the player's unique name
     * @param deck  the deck this player draws from
     * @param input the Scanner used for hit/stand input
     */
    public BlackjackPlayer(String name, Deck deck, Scanner input) {
        super(name);
        this.deck = deck;
        this.input = input;
        this.hand = new Hand();
    }

    /**
     * @return the player's hand
     */
    public Hand getHand() {
        return hand;
    }

    /**
     * Plays the player's turn: hit or stand until they stand, reach 21 or bust.
     */
    @Override
    public void play() {
        while (!hand.isBust()) {
            showHand();

            if (hand.getValue() == 21) {
                System.out.println(getPlayerID() + " has 21 and stands.");
                return;
            }

            if (!wantsToHit()) {
                System.out.println(getPlayerID() + " stands on " + hand.getValue() + ".");
                return;
            }

            BlackjackCard card = deck.dealCard();
            hand.addCard(card);
            System.out.println(getPlayerID() + " draws " + card + ".");
        }

        showHand();
        System.out.println(getPlayerID() + " busts!");
    }

    /**
     * Asks hit or stand until the player gives a valid answer.
     *
     * @return true for hit, false for stand
     */
    private boolean wantsToHit() {
        while (true) {
            System.out.print("(H)it or (S)tand? ");
            String choice = input.nextLine().trim().toLowerCase();

            if (choice.equals("h") || choice.equals("hit")) {
                return true;
            }
            if (choice.equals("s") || choice.equals("stand")) {
                return false;
            }
            System.out.println("Invalid choice. Please enter H or S.");
        }
    }

    /**
     * Prints the player's cards and total.
     */
    public void showHand() {
        System.out.println(getPlayerID() + "'s hand: " + hand + " (Total: " + hand.getValue() + ")");
    }
}
