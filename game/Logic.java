package game;

import java.util.Random;
import java.util.Scanner;

/*
    Handles all game logic: board state, AI moves, PvP mode,
    win detection, and move evaluation.
    NOTE: This implementation is designed specifically for a 3x3 board.
*/

public class Logic {
    private static final String RESET = "\u001B[0m";

    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String BRIGHT_RED = "\u001B[91m";
    private static final String BRIGHT_BLUE = "\u001B[94m";

    private char[][] board;

    // Initializes board, shows rules, and starts selected game mode
    public void startGame(boolean vsAI, Scanner sc) {
        initializeBoard();
        displayRules();
        displayBoard();

        if (vsAI) {
            playWithAI(sc);
        } else {
            playWithFriend(sc);
        }
    }

    // Handles AI vs Player gameplay loop
    private void playWithAI(Scanner sc) {
        // Randomly decide who starts first
        Random rand = new Random();
        boolean aiTurn = rand.nextBoolean();

        try {
            System.out.println(YELLOW + "Tossing coin..." + RESET);
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }

        if (aiTurn) {
            System.out.println(PURPLE + "I start first." + RESET);
        } else {
            System.out.println(PURPLE + "You start first." + RESET);
        }

        char currentPlayer = 'X'; // whoever starts first is 'X'
        int position;
        int row, col;
        boolean win = false;
        boolean gameEnd = false;
        while (!gameEnd) {
            if (aiTurn) {
                // AI turn: try winning move, block opponent, else random move
                try {
                    System.out.println(CYAN + "Bot Thinking..." + RESET);
                    Thread.sleep(2000); // Simulate thinking time
                } catch (InterruptedException e) {
                }
                int[] winPos = canWin(currentPlayer);
                if (winPos[0] != -1) {
                    board[winPos[0]][winPos[1]] = currentPlayer;
                    System.out.println(PURPLE + "I choose position " + (winPos[0] * 3 + winPos[1] + 1) + "." + RESET);
                    win = true;
                    displayBoard();
                    break;
                } else {
                    // Try to block opponent's winning move
                    char opponent = (currentPlayer == 'X') ? 'O' : 'X';
                    winPos = canWin(opponent);
                    if (winPos[0] != -1) {
                        board[winPos[0]][winPos[1]] = currentPlayer;
                        System.out.println(PURPLE + "I choose position " + (winPos[0] * 3 + winPos[1] + 1)
                                + " to block you." + RESET);
                    } else {
                        // Otherwise, choose a random empty position
                        do {
                            position = rand.nextInt(9) + 1;
                            row = (position - 1) / 3;
                            col = (position - 1) % 3;
                        } while (board[row][col] != ' ');
                        board[row][col] = currentPlayer;
                        System.out.println(PURPLE + "I choose position " + position + "." + RESET);
                    }
                }
            } else {
                // Player turn: read input and validate position
                try {
                    System.out.print(BLUE + "Your turn! Enter a position (1-9): " + RESET);
                    position = sc.nextInt();
                    System.out.println();
                    sc.nextLine(); // Consume the newline left by nextInt()

                    if (position < 1 || position > 9) {
                        System.out.println(RED + "Please enter a number between 1 and 9." + RESET);
                        continue;
                    }

                    row = (position - 1) / 3;
                    col = (position - 1) % 3;
                    if (board[row][col] == ' ') {
                        board[row][col] = currentPlayer;
                    } else {
                        System.out.println(RED + "Cell already occupied. Try another." + RESET);
                        continue;
                    }
                } catch (Exception e) {
                    System.out.println(RED + "Invalid input!" + RESET);
                    sc.nextLine(); // Consume the invalid input
                    continue;
                }
            }

            displayBoard();

            // Check for win or draw after each move
            win = checkWin();
            gameEnd = win || boardFull();
            if (!gameEnd) {
                if (!aiTurn) {
                    evaluateMove(currentPlayer);
                }
                // Switch turn and player mark
                aiTurn = !aiTurn;
                currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
            }
        }

        if (win) {
            if (aiTurn) {
                System.out.println(PURPLE + "Heh... I won." + RESET);
                System.out.println(PURPLE + "Did you really think you could beat me?\n" + RESET);
            } else {
                System.out.println(GREEN + "Oh... you won." + RESET);
                System.out.println(GREEN + "That was a clever setup. Well Played.\n" + RESET);
            }
        } else {
            System.out.println(YELLOW + "It's a draw!" + RESET);
            System.out.println(YELLOW + "Not bad, you played well.\n" + RESET);
        }
    }

    // Handles Player vs Player gameplay
    private void playWithFriend(Scanner sc) {
        char currentPlayer = 'X'; // whoever starts first is 'X'
        int position;
        int row, col;
        boolean win = false;
        boolean gameEnd = false;
        while (!gameEnd) {
            try {
                System.out.print(BLUE + "Player " + currentPlayer + "'s turn! Enter a position (1-9): " + RESET);
                position = sc.nextInt();
                System.out.println();
                sc.nextLine(); // Consume the newline left by nextInt()

                if (position < 1 || position > 9) {
                    System.out.println(RED + "Please enter a number between 1 and 9." + RESET);
                    continue;
                }

                row = (position - 1) / 3;
                col = (position - 1) % 3;
                if (board[row][col] == ' ') {
                    board[row][col] = currentPlayer;
                } else {
                    System.out.println(RED + "Cell already occupied. Try another." + RESET);
                    continue;
                }
            } catch (Exception e) {
                System.out.println(RED + "Invalid input!" + RESET);
                sc.nextLine(); // Consume the invalid input
                continue;
            }

            displayBoard();

            // Check for win or draw after each move
            win = checkWin();
            gameEnd = win || boardFull();
            if (!gameEnd) {
                evaluateMove(currentPlayer);
                currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
            }
        }

        if (win) {
            System.out.println(GREEN + "Nice! Player " + currentPlayer + " wins." + RESET);
            System.out.println(GREEN + "Well played both of you." + RESET);
        } else {
            System.out.println(YELLOW + "It's a draw!" + RESET);
            System.out.println(YELLOW + "Not bad, both of you played well." + RESET);
        }
    }

    // Create empty board and simulate loading animation
    private void initializeBoard() {
        board = new char[3][3];
        try {
            System.out.println(CYAN + "Initializing board...\n" + RESET);
            Thread.sleep(3000); // Simulate loading time
            System.out.println(CYAN + "Loading game...\n" + RESET);
            Thread.sleep(2000); // Simulate loading time
        } catch (InterruptedException e) {
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Prints current board state
    public void displayBoard() {
        char cell;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                cell = board[i][j];

                if (cell == 'X') {
                    System.out.print(BRIGHT_RED + cell + RESET);
                } else if (cell == 'O') {
                    System.out.print(BRIGHT_BLUE + cell + RESET);
                } else {
                    System.out.print(cell);
                }

                if (j < 2)
                    System.out.print(" | ");
            }
            System.out.println();
            if (i < 2)
                System.out.println("--+---+--");
        }
        System.out.println();
    }

    // Shows position reference (1-9) to user
    public void displayRules() {
        System.out.println(YELLOW + "Choose a position (1-9) to place your mark:" + RESET);
        System.out.println();
        System.out.println(" 1 | 2 | 3 ");
        System.out.println("---+---+---");
        System.out.println(" 4 | 5 | 6 ");
        System.out.println("---+---+---");
        System.out.println(" 7 | 8 | 9 ");
        System.out.println();
        System.out.println(YELLOW + "Enter the number corresponding to the cell.\n" + RESET);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }
    }

    // Checks rows, columns and diagonals for win
    private boolean checkWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return true;
            }
        }
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != ' ' && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                return true;
            }
        }
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return true;
        }
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return true;
        }
        return false;
    }

    // Returns true if no empty cells remain
    private boolean boardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') { // empty cell
                    return false;
                }
            }
        }
        return true; // no empty cells
    }

    // Returns true if current move allows opponent to win next turn
    private boolean isBadMove(char currentPlayer) {
        char opponent = (currentPlayer == 'X') ? 'O' : 'X';

        // Check if opponent can win in the next move
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = opponent;
                    if (checkWin()) {
                        board[i][j] = ' ';
                        return true;
                    }
                    board[i][j] = ' ';
                }
            }
        }
        return false;
    }

    // Returns winning position for player if exists, else [-1, -1]
    private int[] canWin(char player) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = player;
                    if (checkWin()) {
                        board[i][j] = ' ';
                        return new int[] { i, j }; // winning move found
                    }
                    board[i][j] = ' ';
                }
            }
        }
        return new int[] { -1, -1 }; // winning move not found
    }

    // Prints feedback for player's move (nice or risky)
    private void evaluateMove(char currentPlayer) {
        if (isBadMove(currentPlayer)) {
            System.out.println(RED + "Hmm... risky move!" + RESET);
        } else if (hasDoubleWin(currentPlayer)) {
            System.out.println(GREEN + "Hmm... interesting choice. Nice move!" + RESET);
        }
    }

    // Counts how many winning moves the current player has after this move
    private boolean hasDoubleWin(char player) {
        int count = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    board[i][j] = player;

                    if (checkWin()) {
                        count++;
                    }

                    board[i][j] = ' ';

                    if (count >= 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

}