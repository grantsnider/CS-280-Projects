package assignments.algorithms;

import java.util.Scanner;

import assignments.datastructures.CircularLinkedList;

/**
 * This program simulates the Josephus Problem.
 * 
 * This begins with N players sitting in a circle. Player 1 must pass a "hot potato" around the circle.
 * After M passes, the player holding the "hot potato" is eliminated, the process continues until a winner emerges.
 * 
 * This implemented a custom JosephusCircle data stucture, that was built upon the CircularLinkedList.
 * 
 * It offers an interactive user interface to specify players and numbers before elimination.
 * 
 * Grant Snider
 */
public class JosephusProblem  {
    
    /**
     * Custom made data structure for the circle of players within Josephus Problem.
     * 
     * This structure stores players using a CircularLinkedList. The index keeps track of the position in the circle to count players after each elimination.
     */
    private static class JosephusCircle {
        private CircularLinkedList<Integer> players; // Remaining players.
        public int current = 0; // Current position.
        /**
         * Creates a circle to contain players 1 through n.
         * @param n the number of players;
         */
        public JosephusCircle(int n) {
            players = new CircularLinkedList<>();
            for (int i = 1; i <= n; i++) {
                players.enqueue(i);
            }
        }
        /**
         * Determines the number of players remaining within the circle.
         * @return the remaining player count.
         */
        public int size() {
            return players.length();
        }
        /**
         * Advanced "M" through the circle and eliminate a player.
         * @param m the number of passes.
         * @return the eliminated player.
         */
        public int eliminate(int m) {
            current = (current + m) % players.length();
            return players.delete(current);
        }
        /**
         * The final surviving player.
         * @return the winning player.
         */
        public int winner() {
            return players.at(0);
        }
    }

    /**
     * Main method of the Josephus Problem.
     * 
     * The user is asked for the number of players and the number of passes.
     * The program will display the elimination order and winner.
     * 
     * @param args command-line arguments.
     */
    public static void main(String[] args) {
        System.out.println("=====JOSEPHUS PROBLEM=====\n");
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Number of players: ");
        int n = keyboard.nextInt();
        System.out.print("Number of passes: ");
        int m = keyboard.nextInt();
        if (n <= 0 || m < 0) {
            System.out.println("Players and Passes cannot be negative.");
            keyboard.close();
            return;
        }
        JosephusCircle game = new JosephusCircle(n);
        System.out.println("\nElimination Order: ");
        while (game.size() > 1) {
            System.out.println(game.eliminate(m));
        }
        System.out.println("\nWinner: \n" + game.winner());
        keyboard.close();
    }
}

//java -cp lib/* -ea src/assignments/algorithms/JosephusProblem.java