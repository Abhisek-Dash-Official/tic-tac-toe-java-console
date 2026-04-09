package game;

import java.util.Scanner;

public class App {
    private static final String RESET = "\u001B[0m";

    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";

    // Handles the main game menu, mode selection (AI/PvP),
    // and play-again loop. Uses the same Scanner passed from main.
    public static void playGame(Scanner sc) {
        // Check if user wants to start the game (accepts any input containing "yes")
        boolean wantToPlay = sc.nextLine().toLowerCase().contains("yes");

        // Exit early if user doesn't want to play
        if (!wantToPlay) {
            System.out.println(CYAN + "Oh..." + RESET);
            System.out.println(CYAN + "I was excited to play with you." + RESET);
            System.out.println(CYAN + "It might get a bit boring here without you." + RESET);
            System.out.println(CYAN + "Maybe next time... I'll be waiting." + RESET);
            System.out.println(YELLOW + "Press Enter to exit..." + RESET);
            sc.nextLine();
            return;
        }

        Logic logic = new Logic();

        // Main menu loop (runs until user chooses not to play again)
        while (wantToPlay) {
            System.out.println(YELLOW + "Do you want:" + RESET);
            System.out.println(BLUE + "1. Play with me (AI)" + RESET);
            System.out.println(BLUE + "2. Play with your friend" + RESET);

            boolean vsAI;
            try {
                System.out.print(BLUE + "Enter: " + RESET);
                int choice = sc.nextInt();
                System.out.println();
                if (choice != 1 && choice != 2) {
                    throw new Exception("Invalid choice");
                }
                vsAI = choice == 1;
            } catch (Exception e) {
                System.out.println(RED + "Enter either 1 or 2" + RESET);
                sc.nextLine();
                continue;
            }
            sc.nextLine(); // Consume the newline left by nextInt()

            if (vsAI) {
                System.out.println(PURPLE + "You chose me?" + RESET);
                System.out.println(PURPLE + "I was secretly hoping for that." + RESET);
                System.out.println(PURPLE + "Let's play." + RESET);
            }

            // Start the selected game mode
            logic.startGame(vsAI, sc);

            try {
                Thread.sleep(2000); // Small pause before asking to play again
            } catch (InterruptedException e) {
            }

            // Ask user if they want to play another round
            System.out.println(YELLOW + "Do you want to play again?" + RESET);
            wantToPlay = sc.nextLine().toLowerCase().contains("yes");

            // Exit if user doesn't want to play again
            if (!wantToPlay) {
                System.out.println(CYAN + "Alright...\n" + RESET);
                System.out.println(CYAN + "It was fun playing with you.\n" + RESET);
                System.out.println(CYAN + "I'll be here when you return.\n" + RESET);
                System.out.println(YELLOW + "Press Enter to exit." + RESET);
                sc.nextLine();
                break;
            }

        }
    }

    // Entry point: initializes Scanner and starts the game
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(CYAN + "Hello, I am your Tic Tac Toe buddy" + RESET);
        System.out.println(CYAN + "I was waiting for someone to play with..." + RESET);
        System.out.println(YELLOW + "Do you want to play a game?" + RESET);
        System.out.print(BLUE + "Yes/No: " + RESET);
        try {
            playGame(sc);
        } catch (Exception e) {
            System.out.println("An unexpected error occurred.");
        }

        System.out.println(GREEN + "Goodbye... Have a nice day." + RESET);
        sc.close();
    }
}