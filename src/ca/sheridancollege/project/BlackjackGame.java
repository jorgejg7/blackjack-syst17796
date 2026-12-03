package ca.sheridancollege.project;

public class BlackjackGame extends Game {
    public BlackjackGame(String givenName) {
        super(givenName);
    }

    @Override
    // Prepare and shuffle deck
    // deal initial cards
    // player turn
    // dealer turn
    // determine results
    public void play() {
        declareWinner();
    }

    @Override
    public void declareWinner() {

    }

    public GameResult getResult(BlackjackPlayer player) {
        return null;
    }
}
