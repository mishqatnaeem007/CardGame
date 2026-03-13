public class Card {
    String suit;
    int value;
    Card(String s, int v) {
        suit = s;
        value = v;
    }
    void showCard() {
        System.out.println(value + " of " + suit);}
}
