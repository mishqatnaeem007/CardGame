public class Deck {
    Card[] cards = new Card[52];
    int top = 0;
    Deck() {
        String[] suits = {"Hearts","Diamonds","Clubs","Spades"};
        int index = 0;

        for(int i=0;i<4;i++) {
            for(int j=1;j<=13;j++) {
                cards[index] = new Card(suits[i], j);
                index++;}
        }
    }
    Card drawCard() {
        Card c = cards[top];
        top++;
        return c;}
}


