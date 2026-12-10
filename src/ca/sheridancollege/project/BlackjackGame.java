/**
 * SYST 17796 Project - Blackjack
 * Modified by Roshan Roby and Sano Pasi Ngango, December 2026
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Runs a game of Blackjack: registers players, deals, runs each turn and shows results.
 * After each round the players can play again, start a new game or quit.
 *
 * @author Roshan Roby
 * @author Sano Pasi Ngango (replay, new game, quit, and tie/bust results)
 */
public class BlackjackGame extends Game {

    private static final int MIN_PLAYERS = 1;
    private static final int MAX_PLAYERS = 4;

    // choices in the menu shown after each round
    private static final String PLAY_AGAIN = "p";
    private static final String NEW_GAME = "n";
    private static final String QUIT = "q";

    private final Deck deck;
    private final Dealer dealer;
    private final ArrayList<BlackjackPlayer> blackjackPlayers; // same players, typed for Blackjack
    private final Scanner input;

    /**
     * Creates a new game with a fresh deck and dealer.
     *
     * @param input the Scanner used for all keyboard input
     */
    public BlackjackGame(Scanner input) {
        super("Blackjack");
        this.input = input;
        this.deck = new Deck();
        this.dealer = new Dealer(deck);
        this.blackjackPlayers = new ArrayList<>();
    }

    /**
     * Registers the players, then plays rounds until they choose to quit.
     */
    @Override
    public void play() {
        registerPlayers();

        boolean playing = true;
        while (playing) {
            playRound();
            collectCards();

            String choice = askNextAction();
            if (choice.equals(NEW_GAME)) {
                startNewGame();
            } else if (choice.equals(QUIT)) {
                playing = false;
            }
            // PLAY_AGAIN needs no extra step: the loop repeats with the same players
        }

        System.out.println("\nThanks for playing Blackjack. Goodbye!");
    }

    /**
     * Asks how many players (1-4) and a unique name for each.
     */
    public void registerPlayers() {
        int count = askNumberOfPlayers();
        ArrayList<Player> players = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            String name = askUniqueName(i);
            BlackjackPlayer player = new BlackjackPlayer(name, deck, input);
            blackjackPlayers.add(player);
            players.add(player);
        }
        setPlayers(players);
    }

    /**
     * Plays one round: deal, player turns, dealer turn, results.
     */
    public void playRound() {
        deck.shuffle();
        dealStartingCards();

        System.out.println();
        dealer.showUpCard();

        for (BlackjackPlayer player : blackjackPlayers) {
            System.out.println("\n--- " + player.getPlayerID() + "'s turn ---");
            player.play();
        }

        System.out.println("\n--- Dealer's turn ---");
        if (allPlayersBust()) {
            System.out.println("All players bust. Dealer does not need to play.");
        } else {
            dealer.play();
        }

        declareWinner();
    }

    /**
     * Shows each player's result against the dealer and the reason for it.
     * The dealer's total is left out for a player who busted, because that
     * player loses no matter what the dealer has.
     */
    @Override
    public void declareWinner() {
        System.out.println("\n--- Results ---");
        for (BlackjackPlayer player : blackjackPlayers) {
            String result = BlackjackRules.getResult(player.getHand(), dealer.getHand());
            String reason = BlackjackRules.getReason(player.getHand(), dealer.getHand());

            String scores = player.getPlayerID() + " (" + player.getHand().getTotal() + ")";
            if (!player.getHand().isBust()) {
                scores += " vs Dealer (" + dealer.getHand().getTotal() + ")";
            }
            System.out.println(scores + ": " + result + " - " + reason);
        }
    }

    /**
     * Empties every hand so a new round can start.
     */
    public void clearHands() {
        for (BlackjackPlayer player : blackjackPlayers) {
            player.getHand().clear();
        }
        dealer.getHand().clear();
    }

    /**
     * Puts every used card back in the deck, then empties the hands, so the
     * next round starts with all 52 cards.
     */
    private void collectCards() {
        for (BlackjackPlayer player : blackjackPlayers) {
            deck.showCards().addAll(player.getHand().showCards());
        }
        deck.showCards().addAll(dealer.getHand().showCards());
        clearHands();
    }

    /**
     * Removes the current players and registers new ones.
     */
    private void startNewGame() {
        System.out.println("\nStarting a new game!");
        blackjackPlayers.clear();
        registerPlayers();
    }

    /**
     * Asks what to do after a round until a valid choice is entered.
     *
     * @return PLAY_AGAIN, NEW_GAME or QUIT
     */
    private String askNextAction() {
        while (true) {
            System.out.print("\n(P)lay again, (N)ew game or (Q)uit? ");
            String choice = input.nextLine().trim().toLowerCase();

            if (choice.equals(PLAY_AGAIN) || choice.equals("play again")) {
                return PLAY_AGAIN;
            }
            if (choice.equals(NEW_GAME) || choice.equals("new game")) {
                return NEW_GAME;
            }
            if (choice.equals(QUIT) || choice.equals("quit")) {
                return QUIT;
            }
            System.out.println("Invalid choice. Please enter P, N or Q.");
        }
    }

    /**
     * Deals two cards to each player and the dealer, one at a time.
     */
    private void dealStartingCards() {
        for (int round = 0; round < 2; round++) {
            for (BlackjackPlayer player : blackjackPlayers) {
                player.getHand().addCard(deck.drawCard());
            }
            dealer.getHand().addCard(deck.drawCard());
        }
    }

    /**
     * @return true if every player busted
     */
    private boolean allPlayersBust() {
        for (BlackjackPlayer player : blackjackPlayers) {
            if (!player.getHand().isBust()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Asks for the number of players until a number from 1 to 4 is entered.
     *
     * @return the number of players
     */
    private int askNumberOfPlayers() {
        while (true) {
            System.out.print("How many players (" + MIN_PLAYERS + "-" + MAX_PLAYERS + ")? ");
            String line = input.nextLine().trim();
            try {
                int count = Integer.parseInt(line);
                if (count >= MIN_PLAYERS && count <= MAX_PLAYERS) {
                    return count;
                }
            } catch (NumberFormatException e) {
                // not a number, falls through to the error message
            }
            System.out.println("Invalid number. Please enter a number from "
                    + MIN_PLAYERS + " to " + MAX_PLAYERS + ".");
        }
    }

    /**
     * Asks for a name until it is not blank and not already taken.
     *
     * @param number the player number shown in the prompt
     * @return a unique player name
     */
    private String askUniqueName(int number) {
        while (true) {
            System.out.print("Enter name for player " + number + ": ");
            String name = input.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name cannot be blank.");
            } else if (isNameTaken(name)) {
                System.out.println("That name is already taken. Please choose another.");
            } else {
                return name;
            }
        }
    }

    /**
     * @param name the name to check
     * @return true if a player (or the dealer) already uses this name
     */
    private boolean isNameTaken(String name) {
        if (name.equalsIgnoreCase(dealer.getPlayerID())) {
            return true;
        }
        for (BlackjackPlayer player : blackjackPlayers) {
            if (player.getPlayerID().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Starts the game.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Blackjack!");
        BlackjackGame game = new BlackjackGame(input);
        game.play();
    }
}
