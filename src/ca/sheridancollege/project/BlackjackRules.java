/**
 * SYST 17796 Project - Blackjack
 * Modified by Jorge Galioto and Roshan Roby, December 2026
 */
package ca.sheridancollege.project;

/**
 * Decides the result of a player's hand against the dealer's hand.
 */
public class BlackjackRules {

    public static final String WIN = "WIN";
    public static final String LOSE = "LOSE";
    public static final String PUSH = "PUSH";

    /**
     * @param player the player's hand
     * @param dealer the dealer's hand
     * @return WIN, LOSE or PUSH for the player
     */
    public static String getResult(Hand player, Hand dealer) {
        if (player.isBust()) {
            return LOSE;
        }
        if (dealer.isBust()) {
            return WIN;
        }
        if (player.getTotal() > dealer.getTotal()) {
            return WIN;
        }
        if (player.getTotal() < dealer.getTotal()) {
            return LOSE;
        }
        return PUSH;
    }
}
