/**
 * SYST 17796 Project - Blackjack
 * Modified by Jorge Galioto, Roshan Roby and Sano Pasi Ngango, December 2026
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

    /**
     * Explains the result so players can see why they won, lost or tied.
     * Busts are checked first because a bust decides the round by itself.
     *
     * @param player the player's hand
     * @param dealer the dealer's hand
     * @return a short reason, for example "tie, both have 18"
     */
    public static String getReason(Hand player, Hand dealer) {
        if (player.isBust()) {
            return "bust, went over 21";
        }
        if (dealer.isBust()) {
            return "dealer bust";
        }

        String result = getResult(player, dealer);
        if (result.equals(PUSH)) {
            return "tie, both have " + player.getTotal();
        }
        if (result.equals(WIN)) {
            return "higher total than the dealer";
        }
        return "lower total than the dealer";
    }
}
