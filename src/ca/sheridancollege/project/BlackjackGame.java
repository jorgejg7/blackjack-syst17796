package ca.sheridancollege.project;

public class BlackjackGame extends Game {
    public BlackjackGame(String givenName) {
        super(givenName);
    }

    @Override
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
