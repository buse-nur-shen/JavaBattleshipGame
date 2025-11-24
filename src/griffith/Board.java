package griffith;

import java.util.*;

// Class representing the game board
public class Board {
    private char[][] grid;
    private ArrayList<Ship> ships;
    private int size;

    // Constructor to initialize the board with given size
    public Board(int size) {
        this.size = size;
        grid = new char[size][size];
        // Initialize grid with empty cells
        for (char[] row : grid) {
            for (int i = 0; i < row.length; i++) {
                row[i] = '-';
            }
        }
        ships = new ArrayList<>();
    }

    // Getter method for board size
    public int getSize() {
        return size;
    }

    // Method to display the board
    public void display(boolean showShips) {
        // Display grid with or without ships depending on showShips parameter
        if (showShips) {
            System.out.println("Your current grid of ships.");
        } else {
            System.out.println("Current grid of enemy ships.");
        }
        System.out.println();

        // Display column numbers
        System.out.print("  ");
        for (int i = 1; i <= grid.length; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Display grid rows
        char rowLabel = 'A';
        for (char[] row : grid) {
            System.out.print(rowLabel + " ");
            rowLabel++;
            for (char cell : row) {
                if (cell == 'X' && !showShips) { // If it's a ship and it's the enemy's board
                    System.out.print("- "); // Hide the ship
                } else {
                    System.out.print(cell + " ");
                }
            }
            System.out.println();
        }
    }

    // Method to place a ship on the board
    public boolean placeShip(int startX, int startY, int size, boolean isVertical) {
        // Check if ship can be placed without going out of bounds or overlapping with another ship
        if (isVertical) {
            if (startX + size > grid.length) {
                return false;
            }
            for (int i = startX; i < startX + size; i++) {
                if (grid[i][startY] != '-') {
                    return false;
                }
            }
            // Place ship
            for (int i = startX; i < startX + size; i++) {
                grid[i][startY] = 'X';
            }
        } else {
            if (startY + size > grid.length) {
                return false;
            }
            for (int j = startY; j < startY + size; j++) {
                if (grid[startX][j] != '-') {
                    return false;
                }
            }
            // Place ship
            for (int j = startY; j < startY + size; j++) {
                grid[startX][j] = 'X';
            }
        }
        // Add ship to the list of ships on the board
        ships.add(new Ship("Ship", size));
        return true;
    }

    // Method to check if given coordinates are valid
    public boolean isValidCoordinate(int x, int y) {
        return x >= 0 && x < grid.length && y >= 0 && y < grid.length;
    }

    // Method to check if a cell has been hit
    public boolean isHit(int x, int y) {
        if (isValidCoordinate(x, y)) {
            if (grid[x][y] == 'X') {
                grid[x][y] = 'O'; // Mark hit on the grid
                return true;
            } else {
                grid[x][y] = '~'; // Mark miss on the grid
            }
        }
        return false;
    }

    // Method to check if all ships on the board are sunk
    public boolean isAllShipsSunk() {
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }
        return true;
    }
}