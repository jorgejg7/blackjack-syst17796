/**
 * SYST 17796 Project - Blackjack
 * Modified by Jorge Galioto and Roshan Roby, December 2026
 */
package ca.sheridancollege.project;

/**
 * The 13 card ranks and their Blackjack values. Aces start at 11 and
 * Hand lowers them to 1 when needed.
 */
public enum Rank {
    ACE("Ace", 11), TWO("2", 2), THREE("3", 3), FOUR("4", 4), FIVE("5", 5),
    SIX("6", 6), SEVEN("7", 7), EIGHT("8", 8), NINE("9", 9), TEN("10", 10),
    JACK("Jack", 10), QUEEN("Queen", 10), KING("King", 10);

    private final String name; // name shown to the player
    private final int value;   // points in Blackjack

    Rank(String name, int value) {
        this.name = name;
        this.value = value;
    }

    /**
     * @return the Blackjack value of this rank
     */
    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return name;
    }
}
