package ca.sheridancollege.project;

public class Hand extends GroupOfCards {
    public Hand() {
        super(52);
    }

    public int getTotal() {
        int total = 0;
        int aces = 0;
        for (Card card : showCard()) {
            PlayingCard playingCard = (PlayingCard) card;
            int value = playingCard.getRank().getValue();
            total += value;
            if (playingCard.getRank() == Ranke.ACE) {
                aces++;
            }
        }

        while (total > 21 && aces > 0) {
            total -= total;
            aces --;
        }
        return total;
    }

    public boolean isBust() {
        return getTotal() > 21;
    }

    public boolean isBlackjack() {
        return showCards().size() == 2 && getTotal() == 21;
    }
}
