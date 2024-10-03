package comp1110.ass2;

import comp1110.ass2.gui.Colour;

import java.util.Map;
import comp1110.ass2.gui.LibraryView.LibraryItem;

public class Game {
    protected final Player[] players;
    //    protected final AbilityManager[] abilityManagers;
    private int currentPlayer;
    private final Dice[] dice;
    private final TileMarker tileMarker;

    /**
     * Constructs a new {@code Game} instance with the specified number of players.
     * This constructor initializes the player array and sets up the game state, including
     * the current player, the tile marker, and the dice.
     *
     * @param numPlayers The number of players participating in the game. Must be at least 2.
     *
     * @author Vrushabh Dhoke
     */
    public Game(int numPlayers) {
        // Initialize the player array with the specified number of players
        players = new Player[numPlayers];

        // Create player instances with initial parameters
        for (int i = 0; i < numPlayers; i++) {
            players[i] = new Player(5, 9);
        }

        // Set the current player to the first player
        currentPlayer = 0;

        // Initialize the tile marker for the game
        tileMarker = new TileMarker();

        // Initialize an array for five dice
        dice = new Dice[5];
        initializeDice();  // Properly initialize each die in the array
    }


//    private void setInitialDice() {
//        dice[0] = new Dice(Colour.RED);
//        dice[1] = new Dice(Colour.RED);
//        dice[2] = new Dice(Colour.RED);
//        dice[3] = new Dice(Colour.BLUE);
//        dice[4] = new Dice(Colour.WHITE);
//    }

//    private void prefillPlayerOneBoard() {
//        players[0].placeTile("B3", 0, 0, 1);
//        players[0].placeTile("G4L", 3, 0, 0);
//        players[1].placeTile("B3", 0, 0, 1);
//        players[1].placeTile("G4L", 3, 0, 0);
////        players[1].printBoard();
//    }


    /**
     * Attempts to place a tile for the current player at the specified position, with the given rotation and window configuration.
     * This method delegates the tile placement to the current player's `placeTile` method.
     *
     * @param tileName The name of the tile to be placed.
     * @param x The x-coordinate where the tile will be placed.
     * @param y The y-coordinate where the tile will be placed.
     * @param rotation The rotation of the tile (in degrees or another defined unit).
     * @param windows A boolean array representing the configuration of windows on the tile.
     * @return true if the tile was placed successfully, false otherwise.
     *
     * @author Vrushabh Dhoke
     */
    public boolean placeTile(String tileName, int x, int y, int rotation, boolean[] windows) {
        return players[currentPlayer].placeTile(tileName, x, y, rotation, windows);
    }

    /**
     * Initializes the dice array with the appropriate colors. The last dice is always set to white
     * (acting as a wildcard), while all other dice are assigned random colors.
     * This method ensures that each die in the array is properly instantiated.
     *
     * @author Vrushabh Dhoke
     */
    private void initializeDice() {
        // Loop through each die in the dice array
        for (int i = 0; i < dice.length; i++) {
            if (i == dice.length - 1) {
                // The last dice is always white, serving as a wildcard
                dice[i] = new Dice(Colour.WHITE);
            } else {
                // Other dice are assigned random colors
                dice[i] = new Dice();
            }
        }
    }

    // Method to roll all dice and return their colors
    /**
     * Rolls all the dice and returns an array of the resulting colors. Each die is rolled
     * individually, and the color obtained from the roll is stored in the returned array.
     *
     * @return An array of {@code Colour} representing the colors of the dice after rolling.
     *
     * @author Vrushabh Dhoke
     */
    public Colour[] rollDice() {
        Colour[] diceColors = new Colour[dice.length];

        // Roll each die and store the resulting color in the array
        for (int i = 0; i < dice.length; i++) {
            diceColors[i] = dice[i].roll();  // Roll the dice and get the color
        }

        // Return the array of colors after all dice have been rolled
        return diceColors;
    }

    /**
     * Retrieves the current colors of all dice without rolling them.
     * This method returns the color each die currently shows.
     *
     * @return An array of {@code Colour} representing the current colors of the dice.
     *
     * @author Vrushabh Dhoke
     */
    public Colour[] getRolledDiceColors() {
        Colour[] colors = new Colour[dice.length];

        // Get the current color of each die
        for (int i = 0; i < dice.length; i++) {
            colors[i] = dice[i].getColor();  // Retrieve the color of each die
        }

        // Return the array of current dice colors
        return colors;
    }


    /**
     * Determines if the player can select a tile based on the current dice colors.
     * The method checks if there are enough dice of the required color or wildcard dice (white)
     * to meet the size requirement of the specified tile.
     *
     * @param tileName The name of the tile to check for selection eligibility.
     * @return {@code true} if the tile can be selected based on the available dice, {@code false} otherwise.
     *
     * @author Vrushabh Dhoke
     */
    public boolean canSelectTile(String tileName) {
        // Get the required number of dice for the tile
        int requiredSize = LibraryItem.tiles.get(tileName)[0].length;

        // Initialize counters for matching dice colors and wildcards
        int colorCount = 0;
        int wildcardCount = 0;

        // Determine the required color for the tile
        Colour tileColour = getTileColour(tileName.charAt(0));

        // Count the number of dice with the required color or wildcards
        for (Dice d : dice) {
            if (d.getColor() == tileColour) {
                colorCount++;  // Increment the count for matching color dice
            } else if (d.getColor() == Colour.WHITE) {
                wildcardCount++;  // Increment the count for wildcard dice (white)
            }
        }

        // Return true if the total matching dice and wildcards meet or exceed the required size
        return (colorCount + wildcardCount) >= requiredSize;
    }


    /**
     * Retrieves the corresponding {@code Colour} based on the initial character of the tile name.
     * This method maps tile initials to their respective colors.
     *
     * @param tileInitial The initial character of the tile name (e.g., 'R' for red).
     * @return The corresponding {@code Colour} for the given tile initial, or {@code null} if the initial is not recognized.
     *
     * @author Vrushabh Dhoke
     */
    private Colour getTileColour(char tileInitial) {
        // Determine the color based on the tile's initial character
        switch (tileInitial) {
            case 'R': return Colour.RED;     // 'R' corresponds to red
            case 'B': return Colour.BLUE;    // 'B' corresponds to blue
            case 'G': return Colour.GREEN;   // 'G' corresponds to green
            case 'Y': return Colour.YELLOW;  // 'Y' corresponds to yellow
            case 'P': return Colour.PURPLE;  // 'P' corresponds to purple
            default: return null;            // Return null for unrecognized initials
        }
    }


    public Map<String, Player.TilePlacement> getPlayerBoard(int playerIndex) {
        return players[playerIndex].getPlacedTiles();
    }

    public void nextPlayer() {
        currentPlayer = (currentPlayer + 1) % 2;
    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }

    public char[][] getPlayerBoardState(int playerIndex) {
        return players[playerIndex].getBoardState();
    }



}
