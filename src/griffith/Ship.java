package griffith;

// Class representing a ship in the game
public class Ship {
    private String type;
    private int size;
    private int hits;

    // Constructor to initialize a ship with type and size
    public Ship(String type, int size) {
        this.type = type;
        this.size = size;
        this.hits = 0;
    }

    // Getter method for ship type
    public String getType() {
        return type;
    }

    // Getter method for ship size
    public int getSize() {
        return size;
    }

    // Getter method for number of hits on the ship
    public int getHits() {
        return hits;
    }

    // Method to increase the hit count on the ship
    public void increaseHits() {
        hits++;
    }

    // Method to check if the ship is sunk
    public boolean isSunk() {
        return hits >= size;
    }
}