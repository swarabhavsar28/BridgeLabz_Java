package JavaString.Level2;

/*
9. Rock-Paper-Scissors game played between a user and a computer across multiple games.
Display stats of player and computer wins in a tabular format along with win percentages.

Hint =>
a. Rules: rock crushes scissors, paper covers rock, scissors cuts paper.
b. Create a method to find the computer choice using Math.random().
c. Create a method to find the winner between the user and the computer.
d. Create a method to calculate average and percentage of wins for user and computer and
   return a 2D String array.
e. Create a method to display every game's result as well as average and percentage wins.
f. In main(), read the number of games and invoke the methods to display results.

Explanation =>
Reads the number of rounds and each user move, generates computer moves with Math.random(),
records per-game outcomes, computes win averages and percentages into a 2D String array,
and prints both a round-by-round table and a summary table.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for multi-round Rock-Paper-Scissors tournament and statistics
public class RockPaperScissorsTournament {
    private static final String[] CHOICES = {"rock", "paper", "scissors"}; // Valid move set

    // b. Generate computer choice using Math.random()
    public static String getComputerChoice() {
        int index = (int) (Math.random() * CHOICES.length); // Random index in [0, 2]
        return CHOICES[index]; // Return selected move
    }

    // c. Determine round winner: "User", "Computer", or "Draw"
    public static String determineWinner(String userChoice, String computerChoice) {
        String user = userChoice.toLowerCase(); // Normalize user input
        String comp = computerChoice.toLowerCase(); // Normalize computer input

        if (user.equals(comp)) { // Identical moves
            return "Draw"; // Tie round
        }
        if ((user.equals("rock") && comp.equals("scissors"))
                || (user.equals("paper") && comp.equals("rock"))
                || (user.equals("scissors") && comp.equals("paper"))) { // User win conditions
            return "User"; // User wins
        }
        return "Computer"; // Otherwise computer wins
    }

    // d. Compute average and percentage of wins -> 2D String array: [Player, Average, Percentage]
    public static String[][] calculateStatsTable(int totalGames, int userWins, int computerWins) {
        double userAvg = (double) userWins / totalGames; // Average user wins per game
        double compAvg = (double) computerWins / totalGames; // Average computer wins per game
        double userPct = (userWins * 100.0) / totalGames; // User win percentage
        double compPct = (computerWins * 100.0) / totalGames; // Computer win percentage

        return new String[][] { // Return summary statistics as 2D String array
                {"User", String.format("%.2f", userAvg), String.format("%.2f%%", userPct)},
                {"Computer", String.format("%.2f", compAvg), String.format("%.2f%%", compPct)}
        };
    }

    // e. Display every game's result along with average and percentage wins
    public static void displayResults(String[][] gameHistory, String[][] statsTable) {
        System.out.println("\nGame | User Choice | Computer Choice | Winner"); // Round header
        System.out.println("-----+-------------+-----------------+---------"); // Header separator
        for (int i = 0; i < gameHistory.length; i++) { // Print each round
            System.out.printf("%4d | %-11s | %-15s | %-8s%n",
                    (i + 1), gameHistory[i][0], gameHistory[i][1], gameHistory[i][2]); // Round row
        }

        System.out.println("\nPlayer   | Average Wins | Win Percentage"); // Stats header
        System.out.println("---------+--------------+---------------"); // Stats separator
        for (String[] row : statsTable) { // Print summary rows
            System.out.printf("%-8s | %12s | %14s%n", row[0], row[1], row[2]); // Summary row
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter the number of games to play: "); // Prompt round count
        int totalGames = scanner.nextInt(); // Read round count

        if (totalGames <= 0) { // Validate positive round count
            System.out.println("Number of games must be greater than 0."); // Report error
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        String[][] gameHistory = new String[totalGames][3]; // [userChoice, computerChoice, winner]
        int userWins = 0; // User win counter
        int computerWins = 0; // Computer win counter

        for (int i = 0; i < totalGames; i++) { // Play each round
            String userChoice; // Validated user choice
            while (true) { // Prompt until valid move is entered
                System.out.print("Game " + (i + 1) + " - enter rock, paper, or scissors: "); // Prompt move
                String input = scanner.next().toLowerCase(); // Read token
                if ("rock".equals(input) || "paper".equals(input) || "scissors".equals(input)) { // Valid check
                    userChoice = input; // Accept move
                    break; // Exit prompt loop
                }
                System.out.println("Invalid choice. Please enter rock, paper, or scissors."); // Retry message
            }

            String computerChoice = getComputerChoice(); // Generate computer move
            String winner = determineWinner(userChoice, computerChoice); // Resolve winner

            if ("User".equals(winner)) { // Track user win
                userWins++; // Increment user wins
            } else if ("Computer".equals(winner)) { // Track computer win
                computerWins++; // Increment computer wins
            }

            gameHistory[i][0] = userChoice; // Store user move
            gameHistory[i][1] = computerChoice; // Store computer move
            gameHistory[i][2] = winner; // Store outcome
        }

        String[][] statsTable = calculateStatsTable(totalGames, userWins, computerWins); // Compute stats
        displayResults(gameHistory, statsTable); // Display full report

        scanner.close(); // Close Scanner to free memory
    }
}
