// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: Module 4 - Blackjack
// Resources used: None
/**
 * A stack of more than one deck of cards used in a casino game
 *
 */
public class DeckShoe {

    //An array of decks of cards that comprise this multi-deck.
    private Deck[] decks;

    // you may need other instance variables here
    private Card[] cards;
    private int position;

    //Constructor: instantiates the number of decks specified and
    //adds them to the list of decks
    public DeckShoe(int numDecks) {
        decks = new Deck[numDecks];
        for (int i = 0; i < numDecks; i++) {
            decks[i] = new Deck();
        }
        cards = setCardArray();
    }

    private Card[] setCardArray() {
        int length = 52 * decks.length;
        Card[] temp = new Card[length];
        for (int i = 0; i < decks.length; i++) {
            Deck d = decks[i];
            for (int j = 0; j < 52; j++) {
                Card c = d.dealTopCard();
                temp[(52*i)+j] = c;
            }
        }
        return temp;
    }

    //Deals the top card from the stack of decks and returns that Card.
    //You can implement this several ways, as long as it correctly
    //deals a card from one of the decks.
    //Important: if you've dealt the last card in all the decks, you'll want
    //to reshuffle all the decks and start over again
    public Card dealTopCard() {
        if (position < cards.length) {
            int temp = position;
            position++;
            return cards[temp];
        }
        else {
            position = 0;
            restoreDecks();
            position++;
            return cards[0];
        }
    }


    //Reshuffles all the decks.
    protected void restoreDecks() {
        for (int i = 0; i < decks.length; i++) {
            decks[i].shuffle();
        }
        cards = setCardArray();
    }


    //returns the number of cards left to be dealt in the entire stack of cards.
    public int cardsLeft() {
        return cards.length - position;
    }


}
