import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    public final String [] suitList = {"Spades", "Clubs", "Hearts", "Diamonds"};
    private ArrayList<Card> deck;

    public Deck(){
        deck = new ArrayList<Card>(52);
        for(int k = 0; k < 4; k++){
            for(int i = 0; i < 13; i++){
                deck.add(new Card(suitList[k], i + 1));
            }
        }
    }

    public void shuffle(){
        Collections.shuffle(deck);
    }

    public ArrayList<Card> getDeck(){
        return deck;
    }

    public void addCard(Card card){
        deck.add(card);
    }

    public ArrayList<Card> dealCards(int deal){
        ArrayList<Card> Cards = new ArrayList<>();

        if (deal > deck.size()){
            deal = deck.size();
        }

        for (int i = 0; i < deal; i++) {
            Cards.add(deck.remove(0));
        }

        return Cards;
    }

}
