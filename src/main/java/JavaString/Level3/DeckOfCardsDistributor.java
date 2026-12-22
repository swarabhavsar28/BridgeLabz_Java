package JavaString.Level3;

/*
10. Write a program to create a deck of cards, initialize the deck, shuffle the deck, and
distribute the deck of n cards to x number of players. Finally, print the cards the players have.

Hint =>
1. Create suits ("Hearts", "Diamonds", "Clubs", "Spades") and ranks ("2".."Ace").
2. Compute numOfCards = suits.length * ranks.length.
3. Write a method to initialize the deck as "rank of suit".
4. Write a method to shuffle the deck using:
   int randomCardNumber = i + (int) (Math.random() * (n - i));
5. Write a method to distribute n cards to x players (checking divisibility) into a 2D array.
6. Write a method to print the players and their cards.

Explanation =>
Builds a standard 52-card deck, shuffles it in-place with Fisher-Yates style random swapping,
validates that the requested n cards can be evenly distributed across x players, deals them
into a 2D String array, and prints each player's hand.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for initializing, shuffling, distributing, and printing a deck of cards
public class DeckOfCardsDistributor {
    private static final String[] SUITS = {"Hearts", "Diamonds", "Clubs", "Spades"}; // 4 suits
    private static final String[] RANKS = { // 13 ranks
            "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"
    };

    // Initialize the deck as "rank of suit" strings
    public static String[] initializeDeck() {
        int numOfCards = SUITS.length * RANKS.length; // Total cards (52)
        String[] deck = new String[numOfCards]; // Allocate deck array
        int index = 0; // Write cursor

        for (String suit : SUITS) { // Iterate suits
            for (String rank : RANKS) { // Iterate ranks
                deck[index++] = rank + " of " + suit; // Build card label
            }
        }
        return deck; // Return ordered deck
    }

    // Shuffle the deck in place by swapping each card with a random remaining card
    public static String[] shuffleDeck(String[] deck) {
        int n = deck.length; // Total cards
        for (int i = 0; i < n; i++) { // Iterate deck positions
            int randomCardNumber = i + (int) (Math.random() * (n - i)); // Random index in [i, n-1]
            String temp = deck[i]; // Hold current card
            deck[i] = deck[randomCardNumber]; // Move random card to position i
            deck[randomCardNumber] = temp; // Place original card at random index
        }
        return deck; // Return shuffled deck
    }

    // Distribute n cards evenly to x players into a 2D String array; returns null if invalid
    public static String[][] distributeCards(String[] deck, int cardsToDistribute, int numPlayers) {
        if (numPlayers <= 0 || cardsToDistribute <= 0 || cardsToDistribute > deck.length) { // Bounds check
            return null; // Invalid distribution parameters
        }
        if (cardsToDistribute % numPlayers != 0) { // Check even divisibility
            return null; // Cannot distribute evenly
        }

        int cardsPerPlayer = cardsToDistribute / numPlayers; // Hand size
        String[][] players = new String[numPlayers][cardsPerPlayer]; // [player][card]

        int deckIndex = 0; // Current card cursor
        for (int c = 0; c < cardsPerPlayer; c++) { // Round-robin deal
            for (int p = 0; p < numPlayers; p++) { // Give one card to each player
                players[p][c] = deck[deckIndex++]; // Assign card
            }
        }
        return players; // Return dealt hands
    }

    // Print each player and their dealt cards
    public static void printPlayersCards(String[][] players) {
        for (int p = 0; p < players.length; p++) { // Iterate each player
            System.out.println("\nPlayer " + (p + 1) + " cards:"); // Player header
            for (int c = 0; c < players[p].length; c++) { // Iterate player's hand
                System.out.println("  - " + players[p][c]); // Print card
            }
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        String[] deck = initializeDeck(); // Create 52-card deck
        shuffleDeck(deck); // Shuffle deck

        System.out.print("Enter number of cards to distribute (max " + deck.length + "): "); // Prompt cards
        int cardsToDistribute = scanner.nextInt(); // Read n

        System.out.print("Enter number of players: "); // Prompt players
        int numPlayers = scanner.nextInt(); // Read x

        String[][] players = distributeCards(deck, cardsToDistribute, numPlayers); // Deal cards
        if (players == null) { // Validation failed
            System.out.println("Cannot evenly distribute " + cardsToDistribute
                    + " cards to " + numPlayers + " players."); // Report error
        } else { // Distribution succeeded
            printPlayersCards(players); // Display each player's hand
        }

        scanner.close(); // Close Scanner to free memory
    }
}