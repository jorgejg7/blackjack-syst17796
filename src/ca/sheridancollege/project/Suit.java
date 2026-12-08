/**
 * SYST 17796 Project - Blackjack
 * Modified by Jorge Galioto and Roshan Roby, December 2026
 */
package ca.sheridancollege.project;

/**
 * The four card suits.
 */
public enum Suit {
    HEARTS("Hearts"), DIAMONDS("Diamonds"), CLUBS("Clubs"), SPADES("Spades");

    private final String name; // name shown to the player

    Suit(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
