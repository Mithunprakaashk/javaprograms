import java.util.*;

public class C2 {

    static void rankPlayers(String[] players, int[] scores) {

        Integer[] index = new Integer[players.length];

        for (int i = 0; i < players.length; i++) {
            index[i] = i;
        }

        Arrays.sort(index, (a, b) -> {
            if (scores[a] != scores[b]) {
                return Integer.compare(scores[b], scores[a]);
            }
            return players[a].compareToIgnoreCase(players[b]);
        });

        for (int i : index) {
            System.out.println(players[i] + " " + scores[i]);
        }
    }

    public static void main(String[] args) {

        String[] players = {"Arun", "john", "Bala", "JOHN"};
        int[] scores = {80, 95, 80, 95};

        rankPlayers(players, scores);
    }
}