package comp1110.ass2;

import java.util.HashMap;
import java.util.Map;

public class ScoreSheet {
    // Instance variables
    private char[][] boardState;
    private int score;
    private Map<String, Integer> abilityTracks; // Map to track abilities
    private Map<String, Integer> bonuses; // Map to track bonuses that the player can use
    private final int ROWS = 9; // 9 rows
    private final int COLS = 5; // 5 columns
    private boolean[][] windows; // check where windows are placed.

    // Constructor to initialize the game board and tracking variables
    public ScoreSheet() {
        this.boardState = new char[ROWS][COLS]; // initialse 9x5 game boar
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                boardState[i][j] = '.'; // cell as empty = '.'
            }
        }
        this.score = 0; // Start the game with a score of 0
        this.abilityTracks = new HashMap<>(); // hash map to track abilities
        this.bonuses = new HashMap<>(); // hasmap to track bonus
        this.windows = new boolean[ROWS][COLS]; // window for tracking the grid.
    }

    // Method to mark a tile on the board at the given coordinates (x, y) with the given shape
    public void markTile(String tileId, int x, int y, int[][] tileShape, boolean useBonus) {
        // Debugging info to check when the method is called
        System.out.println("markTile called with tileId: " + tileId);

        // Coordinates of the marker (x, y) for placing the tile
        int[] markerCoords = {x, y};

        // Use the TileMarker class to place the tile on the board
        TileMarker tileMarker = new TileMarker();
        tileMarker.markTile(boardState, x, y, tileShape, markerCoords);

        // Update the window positions on the board based on the placed tile
        placeWindows(tileShape, x, y);

        // Recalculate the score after placing the tile
        calculateScore();

        // If the player chose to use a bonus, apply it
        if (useBonus) {
            useBonus(tileId); // Apply the bonus corresponding to the tileId
        }

        // Debugging info to display the updated score after marking the tile
        System.out.println("Score after marking tile: " + score);
    }

    // Method to update the windows array based on the placed tile shape
    private void placeWindows(int[][] shape, int x, int y) {
        for (int i = 0; i < shape[0].length; i++) { // looop through each part of shape
            int tileX = x + shape[0][i]; // Calculate the x-coordinate of the tile part
            int tileY = y + shape[1][i]; // Calculate the y-coordinate of the tile part

            // Ensure the tile coordinates are within the bounds of the board
            if (tileX >= 0 && tileX < ROWS && tileY >= 0 && tileY < COLS) {
                if (boardState[tileY][tileX] == 'X') { // Check if 'X' (window) is placed
                    windows[tileY][tileX] = true; // Mark the spot as having a window
                } else {
                    windows[tileY][tileX] = false; // Mark the spot as not having a window
                }
            }
        }
    }

    // Method to calculate and update the player's score based on the current board state
    public void calculateScore() {
        score = 0; // Reset the score before recalculating

        // Score rows
        for (int i = 0; i < ROWS; i++) {
            boolean completeRow = true; // Assume the row is complete initially
            boolean completeRowWithWindows = true; // Assume the row has all windows initially

            for (int j = 0; j < COLS; j++) { // Loop through each column
                if (boardState[i][j] == '.') {
                    completeRow = false; // Row isn't complete
                    completeRowWithWindows = false; // Row doesn't have all windows
                } else if (!windows[i][j]) { // If there's no window in the space
                    completeRowWithWindows = false; // Row isn't complete with all windows
                }
            }


            if (completeRowWithWindows) {
                score += 2; // score increment 2
            } else if (completeRow) {
                score += 1; // score increment 1
            }
        }

        // Score columns
        for (int j = 0; j < COLS; j++) {
            boolean completeCol = true; // Assume the column is complete initially
            boolean completeColWithWindows = true; // Assume the column has all windows initially

            for (int i = 0; i < ROWS; i++) { //loop through column
                if (boardState[i][j] == '.') { // check if empty space .
                    completeCol = false; // Column isn't complete
                    completeColWithWindows = false;
                } else if (!windows[i][j]) {
                    completeColWithWindows = false; // Column isn't complete with all windows
                }
            }

            // Add points based on the completeness of the column
            if (completeColWithWindows) {
                score += 4; // increment 4 points
            } else if (completeCol) {
                score += 2; // increment 2 points
            }
        }

        // Add points for completing ability tracks
        for (String ability : abilityTracks.keySet()) { // Loop through all abilities
            if (abilityTracks.get(ability) == 0) { // If the ability is completed
                score += 2; // Add 2 points for completing an ability track
            }
        }
    }

    // Method to apply bonuses based on the tile used
    private void useBonus(String tileId) {
        // Debugging info to indicate when a bonus is used
        System.out.println("Using bonus for tileId: " + tileId);

        // If the tileId matches a bonus, apply the bonus to the score
        if (bonuses.containsKey(tileId)) {
            int bonusValue = bonuses.get(tileId); // Get the bonus value
            score += bonusValue; // Add the bonus value to the score
            System.out.println("Bonus applied! Adding " + bonusValue + " points.");
            bonuses.put(tileId, 0); // Mark the bonus as used by setting its value to 0
        }
    }

    // Getter method to return the current score
    public int getScore() {
        return score; // Return the current score
    }

    // Getter method to return the current state of the board
    public char[][] getBoardState() {
        return boardState; // Return the board state (2D array of tiles)
    }

    // Method to check if the game has ended (when a player's score reaches 12 or more)
    public boolean isGameEnded() {
        return score >= 12; // Return true if the score is 12 or more, indicating game end
    }
}
