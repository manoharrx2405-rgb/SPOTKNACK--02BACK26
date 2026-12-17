public class MAIN {
    public static void main(String[] args) {
        String[] players = {"Virat", "Rohit", "Gill", "Rahul", "Hardik"};
        int[] runs = {45, 78, 22, 56, 88};

        int total = 0;
        int maxRuns = runs[0];
        String topScorer = players[0];

        System.out.println("Player Scores:");
        for (int i = 0; i < players.length; i++) {
            System.out.println(players[i] + " - " + runs[i]);
            total += runs[i];

            if (runs[i] > maxRuns) {
                maxRuns = runs[i];
                topScorer = players[i];
            }
        }

        System.out.println("\nHighest Scorer: " + topScorer + " (" + maxRuns + " runs)");

        System.out.println("\nPlayers who scored more than 50:");
        for (int i = 0; i < players.length; i++) {
            if (runs[i] > 50) {
                System.out.println(players[i] + " - " + runs[i]);
            }
        }

        System.out.println("\nTotal Team Score: " + total);
    }
}