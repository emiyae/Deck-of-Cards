import java.util.ArrayList;

public class Main {
    public static void main(String args[]){
        Deck deck = new Deck (); 
        Card newCard = new Card("Spades", 1);
        deck.addCard(newCard);

        ArrayList<Card> dealtCards = deck.dealCards(10);

        System.out.println("Dealt Cards:");
        for (int i = 0; i < dealtCards.size(); i++){
            Card card = dealtCards.get(i);
            System.out.println(card.getDisplay() + " of " + card.getSuit());
        }
        System.out.println();

        deck.shuffle();
        ArrayList<Card> remainingCards = deck.getDeck();
        System.out.println("Remaining Cards:");
        for (int i = 0; i < remainingCards.size(); i++){
            Card card = remainingCards.get(i);
            System.out.println(card.getDisplay() + " of " + card.getSuit());
        }
    }
}