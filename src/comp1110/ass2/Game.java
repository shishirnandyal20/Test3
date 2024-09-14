package comp1110.ass2;

import comp1110.ass2.gui.Colour;  // We're importing Colour from the GUI package
import java.util.Map;

public class Game {
    private final Player[] players;  // We'll have two players in the game
    private int currentPlayer;  // Keeps track of whose turn it is
    private final Dice[] dice;  // The dice we'll use for tile selection

    // Constructor to set up the game for two players
    public Game() {
        players = new Player[2];  // Yup, just two players here
        players[0] = new Player(5, 9);  // Player 1 gets a 5x9 grid (building space)
        players[1] = new Player(5, 9);  // Player 2 also gets a 5x9 grid
        currentPlayer = 0;  // Player 1 starts first
        dice = new Dice[5];  // We're using 5 dice
        setInitialDice();  // Manually setting the dice to 3 red, 1 blue, and 1 white
    }

    // Manually set the dice to 3 red, 1 blue, and 1 white (wildcard)
    private void setInitialDice() {
        dice[0] = new Dice(Colour.RED);  // First dice is red
        dice[1] = new Dice(Colour.RED);  // Second dice is also red
        dice[2] = new Dice(Colour.RED);  // Third dice? Red again
        dice[3] = new Dice(Colour.BLUE);  // Fourth dice is blue
        dice[4] = new Dice(Colour.WHITE);  // Last dice is white, which can be used as any color
    }

    // Get the colors of the dice that were rolled (or set in this case)
    public Colour[] getRolledDiceColors() {
        Colour[] colors = new Colour[5];  // We'll store the dice colors here
        for (int i = 0; i < dice.length; i++) {
            colors[i] = dice[i].getColor();  // Just grab the color of each dice
        }
        return colors;  // Return the array of colors
    }

    // Check if the current player can select a tile based on the rolled dice
    public boolean canSelectTile(String tileName) {
        int requiredSize = TileDefinitions.tiles.get(tileName)[0].length; // Get the number of blocks in the tile
        int redCount = 0, blueCount = 0, whiteCount = 0;

        // Let's count how many red, blue, and white dice we have
        for (Dice d : dice) {
            if (d.getColor() == Colour.RED) redCount++;  // Count the red dice
            else if (d.getColor() == Colour.BLUE) blueCount++;  // Count the blue dice
            else if (d.getColor() == Colour.WHITE) whiteCount++;  // Count the white (wildcard) dice
        }

        // Figure out which color the tile is by looking at the first letter of its name
        char tileColor = tileName.charAt(0);

        // If it's a red tile...
        if (tileColor == 'R') {
            return canPlaceWithWildcards(redCount, whiteCount, requiredSize);  // See if we can place it using red + white dice
        }
        // If it's a blue tile...
        else if (tileColor == 'B') {
            return canPlaceWithWildcards(blueCount, whiteCount, requiredSize);  // Check if blue + white dice are enough
        }
        // If it's a yellow tile (or others, if needed)...
        else if (tileColor == 'Y') {
            return canPlaceWithWildcards(0, whiteCount, requiredSize);  // Only white dice can be used for yellow
        }
        return false;  // If the tile color doesn't match, we can't place it
    }

    // This method checks if we can place a tile using color dice + white dice (wildcards)
    private boolean canPlaceWithWildcards(int colorCount, int wildcardCount, int requiredSize) {
        // Can we place the tile? Yes, if the color dice + white dice >= required size of the tile
        return (colorCount + wildcardCount) >= requiredSize;
    }

    // Move on to the next player's turn
    public void nextPlayer() {
        currentPlayer = (currentPlayer + 1) % 2;  // If currentPlayer is 0, it switches to 1, and vice versa
    }

    // Get the index of the current player (either 0 or 1)
    public int getCurrentPlayer() {
        return currentPlayer;
    }
}
