package ca.sheridancollege.project;

public class Deck extends GroupOfCards {
    public Deck() {
        super(52);
        for (Suit suit: Suit.values()) {
            for (Rank rank: Rank.values()) {
                showCards().add(newPlayingCard(rank, suit));
            }
        }
        shuffle();
    }

    public PlayingCard drawCard() {
        if (showCards().isEmpty()) {
            return null;
        }
        return (PlayingCard) showCards().remove(0);
    }

}
