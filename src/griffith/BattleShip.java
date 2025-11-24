package griffith;

import java.util.*;

// Buse Nur Shen - 3135928

// Main class for the Battleship game
public class BattleShip {

    // Constants for game parameters
    private static final int BOARD_SIZE = 5;
    private static final int[] SHIP_SIZES = { 2, 3, 4 };

    // Scanner for user input
    private static Scanner scanner = new Scanner(System.in);
    // Random number generator for computer moves
    private static Random rand = new Random();

    // Main method to start the game
    public static void main(String[] args) {

        // Welcome message
        System.out.println("=======================");
        System.out.println("Welcome to Battle Ship");
        System.out.println("=======================");

        // Setting up player and computer boards
        Board playerBoard = setupBoard(scanner);
        Board computerBoard = setupComputerBoard();

        // Start the game
        playGame(playerBoard, computerBoard);
    }

    // Method to set up the player's board
    private static Board setupBoard(Scanner scanner) {
        // Instructions for placing ships
        System.out.println("Time to place your ships.");
        Board board = new Board(BOARD_SIZE);
        // Display initial empty board for player
        board.display(true);
        // Place ships on the board
        placeShips(board, scanner);
        return board;
    }

    // Method to handle ship placement by the player
    private static void placeShips(Board board, Scanner scanner) {
        for (int shipSize : SHIP_SIZES) {
            boolean placed = false;
            while (!placed) {
                System.out.println("Now you need to place a ship of length " + shipSize);

                // Input validation for row selection
                int row = -1;
                boolean validRowInput = false;
                while (!validRowInput) {
                    System.out.print("Which row? (A-E): ");
                    char rowChar = scanner.next().toUpperCase().charAt(0);
                    if (rowChar < 'A' || rowChar > 'E') {
                        System.out.println("Invalid row. Please enter a letter between A and E.");
                    } else {
                        row = rowChar - 'A';
                        validRowInput = true;
                    }
                }

                // Input validation for column selection
                int col = -1;
                boolean validColInput = false;
                while (!validColInput) {
                    System.out.print("Which column? (1-5): ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Invalid column. Please enter a number between 1 and 5.");
                        scanner.next(); // Consume invalid input
                    } else {
                        col = scanner.nextInt() - 1;
                        if (col < 0 || col >= BOARD_SIZE) {
                            System.out.println("Invalid column. Please enter a number between 1 and 5.");
                        } else {
                            validColInput = true;
                        }
                    }
                }

                // Input validation for ship orientation
                boolean validOrientation = false;
                while (!validOrientation) {
                    System.out.print("Horizontal or vertical? (H/V): ");
                    String orientation = scanner.next().toUpperCase();
                    if (!orientation.equals("H") && !orientation.equals("V")) {
                        System.out.println("Invalid orientation. Please enter H for horizontal or V for vertical.");
                    } else {
                        boolean isVertical = orientation.equals("V");
                        placed = board.placeShip(row, col, shipSize, isVertical);
                        if (!placed) {
                            System.out.println("Invalid ship placement. Please try again.");
                        }
                        validOrientation = true;
                    }
                }

                // Display updated board after ship placement
                board.display(true);
            }
        }
    }

    // Method to set up the computer's board
    private static Board setupComputerBoard() {
        // Create a board object for the computer
        Board board = new Board(BOARD_SIZE);
        // Place ships randomly on the computer's board
        for (int shipSize : SHIP_SIZES) {
            boolean placed = false;
            while (!placed) {
                int row = rand.nextInt(BOARD_SIZE);
                int col = rand.nextInt(BOARD_SIZE);
                boolean isVertical = rand.nextBoolean();
                placed = board.placeShip(row, col, shipSize, isVertical);
            }
        }
        return board;
    }

    // Method to start and control the game flow
    private static void playGame(Board playerBoard, Board computerBoard) {
        // Game loop
        while (true) {

            // Display the player's view of the computer's board
            System.out.println("Enemy grid");
            computerBoard.display(false);

            System.out.println("It's your turn to guess.");

            // Input validation for player's guess
            int row = -1;
            boolean validRowInput = false;
            while (!validRowInput) {
                System.out.print("Which row? (A-E): ");
                String rowInput = scanner.next().toUpperCase();
                if (rowInput.length() != 1 || rowInput.charAt(0) < 'A' || rowInput.charAt(0) > 'A' + BOARD_SIZE - 1) {
                    System.out.println(
                            "Invalid row. Please enter a letter between A and " + (char) ('A' + BOARD_SIZE - 1) + ".");
                } else {
                    row = rowInput.charAt(0) - 'A';
                    validRowInput = true;
                }
            }

            // Input validation for player's guess
            int col = -1;
            boolean validColInput = false;
            while (!validColInput) {
                System.out.print("Which column? (1-5): ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid column. Please enter a number between 1 and " + BOARD_SIZE + ".");
                    scanner.next(); // Consume invalid input
                } else {
                    col = scanner.nextInt() - 1;
                    if (col < 0 || col >= BOARD_SIZE) {
                        System.out.println("Invalid column. Please enter a number between 1 and " + BOARD_SIZE + ".");
                    } else {
                        validColInput = true;
                    }
                }
            }
            scanner.nextLine(); // Consume newline

            // Check if player's guess hit a ship
            if (computerBoard.isHit(row, col)) {
                System.out.println("You hit a ship!");
            } else {
                System.out.println("You missed.");
            }

            // Check if all of computer's ships are sunk
            if (computerBoard.isAllShipsSunk()) {
                System.out.println("You win!");
                break;
            }

            System.out.println("Hit enter for the computer turn.");
            scanner.nextLine(); // Wait for user to hit enter

            // Computer's turn: generate random coordinates
            int computerRow = rand.nextInt(BOARD_SIZE);
            int computerCol = rand.nextInt(BOARD_SIZE);

            // Check if computer's guess hit a ship
            if (playerBoard.isHit(computerRow, computerCol)) {
                System.out.println("Computer hit your ship!");
            } else {
                System.out.println("Computer missed.");
            }

            // Check if all of player's ships are sunk
            if (playerBoard.isAllShipsSunk()) {
                System.out.println("Computer wins!");
                break;
            }
        }
    }
}