public class Game {
    Deck deck;
    Player[] players;

    Game(int num) {
        deck = new Deck();
        players = new Player[num];
        for(int i=0;i<num;i++) {
            players[i] = new Player("Player " + (i+1));}
    }

    void play() {
        for(int round=1; round<=5; round++) {
            System.out.println("Round " + round);
            int highest = -1;
            int winner = 0;
            for(int i=0;i<players.length;i++) {
                Card c = deck.drawCard();
                System.out.print(players[i].name + " drew ");
                c.showCard();
                if(c.value > highest) {
                    highest = c.value;
                    winner = i;}
            }

            players[winner].score++;
            System.out.println(players[winner].name + " wins the round");
            System.out.println();
        }
        showWinner();
    }

    void showWinner() {
        int max = players[0].score;
        String winner = players[0].name;
        for (int i = 1; i < players.length; i++) {
            if (players[i].score > max) {
                max = players[i].score;
                winner = players[i].name;
            }
        }
        System.out.println("Final Winner: " + winner);
        System.out.println("Score: " + max);
    }
}
