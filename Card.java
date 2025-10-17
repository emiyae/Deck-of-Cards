public class Card{
    private String suit; 
    private int rank; 

    public Card(String suitSet, int rankSet){
        suit = suitSet; 
        rank = rankSet;
    }

    public String getSuit(){
        return suit;
    }

    public String getDisplay(){
        if (rank == 1){
            return "Ace";
        } else if (rank == 11) {
            return "Jack";
        } else if (rank == 12) {
            return "Queen";
        } else if (rank == 13) {
            return "King";
        } else {
            return "" + rank;
        }
    }
}
