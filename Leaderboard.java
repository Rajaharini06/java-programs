
import java.util.Arrays;
import java.util.Comparator;

public class Leaderboard {

    public static void rankPlayers(String[] players, int[] scores) {

        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must be equal");
        }

        Integer[] indexes = new Integer[players.length];

        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes, new Comparator<Integer>() {
            public int compare(Integer a, Integer b) {

                // Sort scores in descending order
                int result = Integer.compare(scores[b], scores[a]);

                // If scores are equal, sort names alphabetically
                if (result == 0) {
                    return players[a].compareToIgnoreCase(players[b]);
                }

                return result;
            }
        });

        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < indexes.length; i++) {
            sortedPlayers[i] = players[indexes[i]];
        }

        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"Rahul", "arun", "Kavin", "Bala"};
        int[] scores = {80, 95, 80, 90};

        rankPlayers(players, scores);

        System.out.println("Ranked Players:");

        System.out.println(Arrays.toString(players));
        System.out.println("Scores remain unchanged: " + Arrays.toString(scores));
    }
}
