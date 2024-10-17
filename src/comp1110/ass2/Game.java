package comp1110.ass2;

import comp1110.ass2.gui.Colour;

import java.util.*;

import comp1110.ass2.gui.LibraryView.LibraryItem;

/**
 * This class manages the game logic, including players, dice, tile placement, and turns.
 * Author: Vrushabh Dhoke
 */
public class Game {
    protected final Player[] players;

    Set<String> tilee = new HashSet<>();
    //    protected final AbilityManager[] abilityManagers;
    private Ability_Track[] ability_tracks;
    private int currentPlayer;
    private final Dice[] dice;
    private int[] rerollCounters;  // Array to track rerolls for each player
    private static final int MAX_REROLLS = 2;  // Maximum rerolls allowed per player

    private int[] scoresheet;  // Array to store the scores for each player
    private boolean[] playersUsedDice;
    int np;  // Number of players

    Character selectedColour;

    int tile_length;
    /**
     * Constructs a new {@code Game} instance with the specified number of players.
     * This constructor initializes the player array and sets up the game state, including
     * the current player, the tile marker, and the dice.
     *
     * @param numPlayers The number of players participating in the game. Must be at least 2.
     * @author Vrushabh Dhoke
     */
    public Game(int numPlayers) {
        this.np = numPlayers;
        rerollCounters = new int[numPlayers];
        // Initialize the player array with the specified number of players
        players = new Player[numPlayers];

        ability_tracks = new Ability_Track[numPlayers];
        scoresheet = new int[numPlayers];  // Initialize scoresheet to track scores for each player

        // Create player instances with initial parameters
        for (int i = 0; i < numPlayers; i++) {
            players[i] = new Player(5, 9);
            ability_tracks[i] =new Ability_Track();
            ability_tracks[i].initializeTrack();
            rerollCounters[i] = 0;  // Start with 0 rerolls for each player
        }
        playersUsedDice = new boolean[numPlayers];  // Initialize to false for all players
        for (int i = 0; i < numPlayers; i++) {
            players[i] = new Player(5, 9);
            playersUsedDice[i] = false;
            scoresheet[i] = 0;  // No player has used dice yet
        }
        // Set the current player to the first player
        currentPlayer = 0;
        // Initialize an array for five dice
        dice = new Dice[5];
        initializeDice();  // Properly initialize each die in the array
    }

//    /** Not Used Code
//     * Marks that a player has used their dice in the current round.
//     *
//     * @param playerIndex The index of the player who has used their dice.
//     * @author Vrushabh Dhoke
//     */
//    private void markPlayerDiceUsed(int playerIndex) {
//        playersUsedDice[playerIndex] = true;
//    }

//    /**
//     * Checks if all players have used their dice in the current round.
//     *
//     * @return {@code true} if all players have used their dice, {@code false} otherwise.
//     * @author Vrushabh Dhoke
//     */
//    private boolean haveAllPlayersUsedDice() {
//        for (boolean used : playersUsedDice) {
//            if (!used) return false;
//        }
//        return true;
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
     * @author Vrushabh Dhoke
     */
    public boolean placeTile(String tileName, int x, int y, int rotation, boolean[] windows) {
        boolean success = players[currentPlayer].placeTile(tileName, x, y, rotation, windows);

        if (success) {
            selectedColour = tileName.charAt(0);
            tile_length = tileName.charAt(1);
            // Print the current player's board if the tile was placed successfully
            System.out.println("Player " + (currentPlayer + 1) + "'s Board:");
            players[currentPlayer].printBoard();
            if(tileName.charAt(1) - '0' >3 )
            {tilee.add(tileName);}
        } else {
            System.out.println("Failed to place tile for Player " + (currentPlayer + 1));
        }

        return success;

    }

    /**
     * Initializes the dice array with the appropriate colors. The last dice is always set to white
     * (acting as a wildcard), while all other dice are assigned random colors.
     * This method ensures that each die in the array is properly instantiated.
     *
     * @author Vrushabh Dhoke
     */
    public void initializeDice() {
        // Loop through each die in the dice array and set to white
        for (int i = 0; i < dice.length; i++) {
            dice[i] = new Dice(Colour.WHITE);  // All dice set to white (wildcard)

        }
    }

    /**
     * Rolls all the dice and returns an array of the resulting colors. Each die is rolled
     * individually, and the color obtained from the roll is stored in the returned array.
     *
     * @return An array of {@code Colour} representing the colors of the dice after rolling.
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
     * Retrieves the score of a specified player.
     *
     * @param playerIndex The index of the player.
     * @return The player's current score.
     * @author Vrushabh Dhoke
     */
    public int getPlayerScore(int playerIndex) {
        return players[playerIndex].getScore();
    }

    /**
     * Determines if the player can select a tile based on the current dice colors.
     * The method checks if there are enough dice of the required color or wildcard dice (white)
     * to meet the size requirement of the specified tile.
     *
     * @param tileName The name of the tile to check for selection eligibility.
     * @return {@code true} if the tile can be selected based on the available dice, {@code false} otherwise.
     * @author Vrushabh Dhoke
     */
    public boolean canSelectTile(String tileName) {
        if(!tilee.contains(tileName))
        {
//        if(!tilee.contains(tileName)){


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
        return (colorCount + wildcardCount) >= requiredSize;}

        return false;
    }

    /**
     * Retrieves the corresponding {@code Colour} based on the initial character of the tile name.
     * This method maps tile initials to their respective colors.
     *
     * @param tileInitial The initial character of the tile name (e.g., 'R' for red).
     * @return The corresponding {@code Colour} for the given tile initial, or {@code null} if the initial is not recognized.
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

    /**
     * Retrieves the player's placed tiles.
     *
     * @param playerIndex The index of the player.
     * @return A map of the player's placed tiles.
     * @author Vrushabh Dhoke
     */
    public Map<String, TilePlacement> getPlayerBoard(int playerIndex) {
        return players[playerIndex].placedTiles;
    }

    /**
     * Advances the turn to the next player.
     * @author Vrushabh Dhoke
     */
    public void nextPlayer() {
        currentPlayer = (currentPlayer + 1) % np;
    }

    /**
     * Retrieves the index of the current player.
     *
     * @return The index of the current player.
     * @author Vrushabh Dhoke
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Retrieves the current board state for a specified player.
     *
     * @param playerIndex The index of the player.
     * @return A 2D array representing the player's board state.
     * @author Vrushabh Dhoke
     */
    public char[][] getPlayerBoardState(int playerIndex) {
        return players[playerIndex].getBoardState();
    }

    /**
     * Retrieves the total number of players in the game.
     *
     * @return The total number of players.
     * @author Vrushabh Dhoke
     */
    public int getNumPlayers() {
        return players.length;  // Assuming 'players' is an array or list that holds the players
    }

    /**
     * Checks if the current player can reroll the dice.
     *
     * @return {@code true} if the player can reroll, {@code false} otherwise.
     * @author Vrushabh Dhoke
     */
    public boolean canReroll() {
        return rerollCounters[currentPlayer] < MAX_REROLLS;
    }

    /**
     * Increments the reroll counter for the current player.
     * @author Vrushabh Dhoke
     */
    public void incrementRerollCounter() {
        rerollCounters[currentPlayer]++;
    }

    /**
     * Resets the reroll counter for the current player.
     * @author Vrushabh Dhoke
     */
    public void resetRerollCounter() {
        rerollCounters[currentPlayer] = 0;
    }

    /**
     * A method to update the ability track for selected colour that takes in
     * player index and selected color as parameters
     * @author Jingyu
     */
    // updateability_track
    public void updateAbilityTrackForPlayer(int playerIndex, Colour colour) {
        Ability_Track playerTrack = ability_tracks[playerIndex];
        playerTrack.updateTrackOnDiceSelection(colour);
    }

    /**
     *A getter for code in gametemplate to get the selected players' ability track
     * @author Jingyu
     */
    public Ability_Track getPlayerAbilityTrack(int playerIndex) {
        return ability_tracks[playerIndex];
    }

    /**
     *a method to help the ability track update to determine whether the player selected the usable dices.
     * @author Jingyu
     */
    public List<Colour> canSelectedDice() {
        List<Colour> remainingDice = new ArrayList<>();
        int removedCount = 0;
        Colour selectColour = getTileColourFromChar(selectedColour);
        // Iterate through the original dicelist
        for (Colour die : getRolledDiceColors()) {
            // Check if the die matches the selected color and we haven't removed enough
            if (die == selectColour && removedCount < tile_length) {
                removedCount++;  // Increment the count of removed dice
            } else {
                remainingDice.add(die);  // Keep the die in the remaining list
            }
        }

        // Return the remaining dice after removing the specified number of selected color dice
        return remainingDice;
    }

    /**
     *Code for red ability
     * @author Jingyu
     */
    public Colour[] rollDiceSpecific(List<Integer> diceIndicesToRoll) {
        Colour[] diceColors = new Colour[dice.length];

        // Roll only the dice specified in the diceIndicesToRoll list
        for (int i = 0; i < dice.length; i++) {
            if (diceIndicesToRoll.contains(i)) {
                diceColors[i] = dice[i].roll();  // Roll the dice at this index
            }
        }

        // Return the array of colors after the specified dice have been rolled
        return diceColors;
    }

    /**
     *A type transformer for colour and char
     * @author Jingyu
     */
    private Colour getTileColourFromChar(char colorChar) {
        switch (colorChar) {
            case 'R':
                return Colour.RED;
            case 'B':
                return Colour.BLUE;
            case 'P':
                return Colour.PURPLE;
            case 'G':
                return Colour.GREEN;
            case 'Y':
                return Colour.YELLOW;
            default:
                throw new IllegalArgumentException("Invalid color character: " + colorChar);
        }
    }


//    public Colour[] rollDiceSpecific(List<Integer> diceIndicesToRoll) {
//        Colour[] diceColors = new Colour[dice.length];
//
//        // Roll only the dice specified in the diceIndicesToRoll list
//        for (int i = 0; i < dice.length; i++) {
//            if (diceIndicesToRoll.contains(i)) {
//                diceColors[i] = dice[i].roll();  // Roll the dice at this index
//            }
//        }
//
//        // Return the array of colors after the specified dice have been rolled
//        return diceColors;
//    }

    public boolean checkForEndGame() {
        for (Player player : players) {
            if (player.getScore() >= 12) {
              System.out.println("Player has reached 12 points. Ending the game.");
              return true;

            }
        }
        return false;
    }


}
