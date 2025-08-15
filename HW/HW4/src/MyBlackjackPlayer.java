// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Homework Name: Module 4 - Blackjack
// Resources used: Used AI to help with researching blackjack strategies because I am not very familiar with the game. I coded it all myself.
/*
 * Define a blackjack player by inheriting from the superclass BlackjackPlayer
 *   and implementing the 3 abstract methods.
 */
public class MyBlackjackPlayer extends BlackjackPlayer{

	@Override
	public int getBet() {
		return 10; //always bet 10
	}

	@Override
	public Move getMove() {
		/* Hits until we get a score of 16 or better */
		// When to Hit
		if (this.handScore() <= 12) {
			return Move.HIT;
		}
		Card c = dealer.getVisibleCard();
		int dealerRank = c.getRank();
		if ((this.handScore() >= 12 && this.handScore() <= 16) && dealerRank >= 7) {
			return Move.HIT;
		}
		// When to Stand
		if (this.handScore() >= 17) {
			return Move.STAY;
		}
		if ((this.handScore() >= 12 && this.handScore() <= 16) && dealerRank <= 6) {
			return Move.STAY;
		}
		return null;
	}

	@Override
	public void handOver(Card[] dealerHand) {
		/**
		 * If you care about looking at the dealer's hand once
		 * the hand is over, then you can do it here. This method
		 * is called automatically after every hand and a copy of the dealer's
		 * final hand is given to you to process. The dealer's hand will be
		 * found in the array of Cards that you pass when the method returns.
		 */
		
	}

	
}
