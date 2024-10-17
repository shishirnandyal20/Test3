package comp1110.ass2;

import comp1110.ass2.gui.GameGUI;
import comp1110.ass2.gui.LibraryView;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Represents a player's facade in the game, responsible for tile placement, board state management,
 * and scoring mechanisms. Includes special abilities that can alter tile placement behavior.
 *
 * Author: Vrushabh Dhoke
 */
public class Player {
    private final int width;   // Width of the player's board
    private final int height;  // Height of the player's board
    public final Map<String, TilePlacement> placedTiles;  // Tracks tiles placed on the board
    private final char[][] boardState;  // Stores the current state of the board
    final boolean[][] tilePlacementTracker;  // Tracks where tiles are placed on the board
    private int score = 0;  // Player's current score
    private GameGUI gui;  // Reference to the graphical user interface

    private Set<String> tilee = new HashSet<>();  // Set to store tile names

    private boolean blueAbilityActivated;  // Tracks if the blue ability is activated

    private boolean[] rowsScored = new boolean[9];  // Tracks which rows have been scored
    private boolean[] columnsScored = new boolean[5];  // Tracks which columns have been scored

    private boolean[] rowsCompleted = {false, false, false};  // Tracks completion of rows 2, 4, and 6
    private boolean[] columnsCompleted = {false, false};  // Tracks completion of columns 2 and 4

    private boolean[] activatedRows = new boolean[9];  // Flags to track row activations
    private boolean[] activatedColumns = new boolean[5];  // Flags to track column activations


    /**
     * Initializes a player's board with the specified width and height.
     * Also sets up the initial board state and tile placement tracker.
     *
     * @param width  The width of the player's board.
     * @param height The height of the player's board.
     * Author: Vrushabh Dhoke
     */
    public Player(int width, int height) {
        this.width = width;
        this.height = height;
        this.placedTiles = new HashMap<>();
        this.boardState = new char[height][width];
        this.tilePlacementTracker = new boolean[height][width];
        this.gui = gui;

        // Initialize the board and tracker
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                boardState[y][x] = '.';  // Empty cell
                tilePlacementTracker[y][x] = false;  // No tile placed initially
            }
        }
    }

    /**
     * Places a tile on the player's board if it meets the placement criteria.
     * The tile must not overlap existing tiles and must rest on the base or another tile.
     *
     * @param tileName The name of the tile to be placed.
     * @param x The x-coordinate where the tile is placed.
     * @param y The y-coordinate where the tile is placed.
     * @param rotation The rotation applied to the tile.
     * @param windows A boolean array indicating which parts of the tile are windows.
     * @return true if the tile is successfully placed, false otherwise.
     * Author: Vrushabh Dhoke
     */
    public boolean placeTile(String tileName, int x, int y, int rotation, boolean[] windows) {
        int[][] tileShape = LibraryView.LibraryItem.tiles.get(tileName);
        if (tileShape == null) {
            return false;  // Invalid tile shape
        }

        int[][] rotatedShape = rotateTileShape(tileShape, rotation);

        // Ensure the tile is within bounds and does not overlap
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            if (tileX < 0 || tileX >= width || tileY < 0 || tileY >= height || boardState[tileY][tileX] != '.') {
                return false;  // Out of bounds or overlaps existing tiles
            }
        }

        // Ensure at least one square rests on the base or another tile
        boolean restsOnBaseOrTile = false;
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];

            if (tileY == 0 || boardState[tileY - 1][tileX] != '.') {
                restsOnBaseOrTile = true;
                break;
            }
        }

        if (!restsOnBaseOrTile) {
            return false;  // Tile must rest on the base or another tile
        }

        // Place the tile on the board and update the placement tracker
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            boardState[tileY][tileX] = blueAbilityActivated ? 'W' : (windows[i] ? 'W' : 'O');
            tilePlacementTracker[tileY][tileX] = true;
        }

        blueAbilityActivated = false;  // Reset the blue ability

        // Check for row/column completions after tile placement
        checkCoatOfArmsForColumns(boardState);
        checkAllRowsForCompletion(boardState);
        checkAllColumnsForCompletion(boardState);

        return true;
    }

    /**
     * Activates the blue ability, which causes all placed tiles to become windows.
     *
     * @param activated Whether the blue ability is activated.
     * Author: Vrushabh Dhoke
     */
    public void setBlueAbilityActivated(boolean activated) {
        this.blueAbilityActivated = activated;
    }

    /**
     * Places a single square tile on the board, following the same placement rules.
     * This is used when the purple ability is activated.
     *
     * @param x The x-coordinate where the tile is placed.
     * @param y The y-coordinate where the tile is placed.
     * @return true if the tile is successfully placed, false otherwise.
     * Author: Vrushabh Dhoke
     */
    public boolean placeSingleSquareTile(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return false;  // Out of bounds
        }
        if (boardState[y][x] != '.') {
            return false;  // Overlapping tile
        }

        // Ensure the tile rests on the base or another tile
        boolean restsOnBaseOrTile = y == 0 || boardState[y - 1][x] != '.';
        if (!restsOnBaseOrTile) {
            return false;  // Tile must rest on base or another tile
        }

        boardState[y][x] = blueAbilityActivated ? 'W' : 'O';
        tilePlacementTracker[y][x] = true;
        blueAbilityActivated = false;  // Reset the blue ability

        return true;
    }

    /**
     * Checks if specific rows (2, 4, 6) are fully filled with tiles and activates
     * the "coat of arms" when a row is completed.
     *
     * @param boardState The current state of the board.
     * Author: Vrushabh Dhoke
     */
    public void checkCoatOfArms(GameGUI gui) {
        int[] rowsToCheck = {2, 4, 6};  // Rows to check
        int columns = 5;  // Number of columns

        for (int i = 0; i < rowsToCheck.length; i++) {
            int row = rowsToCheck[i];

            if (rowsCompleted[i]) {
                continue;  // Skip completed rows
            }

            boolean rowFilled = true;

            // Check each column in the row
            for (int col = 0; col < columns; col++) {
                if (boardState[7 - row][col] == '.') {
                    rowFilled = false;  // Row not fully filled
                    break;
                }
            }

            if (rowFilled) {
                System.out.println("Coat of arms activated on row " + row + " from the bottom");
                gui.setRowCoA(row, true);  // Mark the row as completed in the GUI
                rowsCompleted[i] = true;  // Mark this row as completed
            }
        }
    }

    /**
     * Checks if specific columns (2 and 4) are fully filled with tiles and activates
     * the "coat of arms" when a column is completed.
     *
     * @param boardState The current state of the board.
     * Author: Vrushabh Dhoke
     */
    public void checkCoatOfArmsForColumns(char[][] boardState) {
        int[] columnsToCheck = {2, 4};  // Columns to check
        int rows = boardState.length;  // Number of rows

        for (int i = 0; i < columnsToCheck.length; i++) {
            int col = columnsToCheck[i];

            if (columnsCompleted[i]) {
                continue;  // Skip completed columns
            }

            boolean columnFilled = true;

            // Check each row in the column
            for (int row = 0; row < rows; row++) {
                if (boardState[row][col] == '.') {
                    columnFilled = false;  // Column not fully filled
                    break;
                }
            }

            if (columnFilled) {
                System.out.println("Coat of arms activated on column " + col);
                gui.setRowCoA(col, true);  // Mark the column as completed in the GUI
                columnsCompleted[i] = true;  // Mark this column as completed
            }
        }
    }

    /**
     * Checks if a specific row is completely filled with tiles ('W' or 'O').
     *
     * @param rowIndex The index of the row to check.
     * @return true if the row is filled, false otherwise.
     * Author: Vrushabh Dhoke
     */
    private boolean isRowFilled(int rowIndex) {
        for (int col = 0; col < boardState[0].length; col++) {
            char cell = boardState[rowIndex][col];
            if (cell != 'W' && cell != 'O') {
                System.out.println("Row " + rowIndex + " is not filled (invalid cell at column " + col + ").");
                return false;  // Row is not fully filled
            }
        }
        return true;
    }

    /**
     * Prints the current state of the player's board for debugging purposes.
     * Author: Vrushabh Dhoke
     */
    public void printBoard() {
        for (int y = height - 1; y >= 0; y--) {  // Print from top to bottom
            for (int x = 0; x < width; x++) {
                System.out.print(boardState[y][x] + " ");
            }
            System.out.println();  // Newline after each row
        }
    }

    /**
     * Returns the current state of the player's board.
     *
     * @return The current board state as a 2D char array.
     * Author: Vrushabh Dhoke
     */
    public char[][] getBoardState() {
        return boardState;
    }

    /**
     * Returns the tile placement tracker, which indicates where tiles have been placed.
     *
     * @return A 2D boolean array tracking tile placements.
     * Author: Vrushabh Dhoke
     */
    public boolean[][] getTilePlacementTracker() {
        return tilePlacementTracker;
    }

    /**
     * Rotates the given tile shape by the specified rotation value (90-degree steps).
     *
     * @param shape The shape of the tile as x and y offsets.
     * @param rotation The rotation value (0, 90, 180, or 270 degrees).
     * @return The new rotated tile shape.
     * Author: Vrushabh Dhoke
     */
    public int[][] rotateTileShape(int[][] shape, int rotation) {
        int[] xOffsets = shape[0];
        int[] yOffsets = shape[1];
        int length = xOffsets.length;
        int[] newXOffsets = new int[length];
        int[] newYOffsets = new int[length];

        for (int i = 0; i < length; i++) {
            int x = xOffsets[i];
            int y = yOffsets[i];
            switch (rotation % 4) {
                case 1:
                    newXOffsets[i] = y;
                    newYOffsets[i] = -x;
                    break;
                case 2:
                    newXOffsets[i] = -x;
                    newYOffsets[i] = -y;
                    break;
                case 3:
                    newXOffsets[i] = -y;
                    newYOffsets[i] = x;
                    break;
                default:
                    newXOffsets[i] = x;
                    newYOffsets[i] = y;
                    break;
            }
        }

        // Adjust to ensure the tile is in bounds
        int minX = findMin(newXOffsets);
        int minY = findMin(newYOffsets);
        for (int i = 0; i < length; i++) {
            newXOffsets[i] -= minX;
            newYOffsets[i] -= minY;
        }

        return new int[][]{newXOffsets, newYOffsets};
    }

    /**
     * Finds the minimum value in an integer array.
     *
     * @param array The array to search.
     * @return The smallest value in the array.
     * Author: Vrushabh Dhoke
     */
    public int findMin(int[] array) {
        int min = array[0];
        for (int val : array) {
            if (val < min) min = val;
        }
        return min;
    }

    /**
     * Checks if all columns are filled and updates the player's score accordingly.
     *
     * @param boardState The current state of the board.
     * Author: Vrushabh Dhoke
     */
    public void checkAllColumnsForCompletion(char[][] boardState) {
        int rows = boardState.length;
        int columns = 5;

        for (int col = 0; col < columns; col++) {
            if (columnsScored[col]) {
                continue;  // Skip already scored columns
            }

            boolean columnFilled = true;
            boolean allWindows = true;  // Assume all windows at first

            for (int row = 0; row < rows; row++) {
                if (boardState[row][col] == '.') {
                    columnFilled = false;
                    break;
                }
                if (boardState[row][col] != 'O') {
                    allWindows = false;  // Not all windows
                }
            }

            if (columnFilled) {
                score += allWindows ? 4 : 2;  // Update score based on tile type
                System.out.println("Column " + col + " completed. Current Score: " + score);
                columnsScored[col] = true;
            }
        }
    }

    /**
     * Checks if all rows are filled and updates the player's score accordingly.
     *
     * @param boardState The current state of the board.
     * Author: Vrushabh Dhoke
     */
    public void checkAllRowsForCompletion(char[][] boardState) {
        int columns = 5;

        for (int row = 0; row < boardState.length; row++) {
            if (rowsScored[row]) {
                continue;  // Skip already scored rows
            }

            boolean rowFilled = true;
            boolean allWindows = true;  // Assume all windows at first

            for (int col = 0; col < columns; col++) {
                if (boardState[row][col] == '.') {
                    rowFilled = false;
                    break;
                }
                if (boardState[row][col] != 'O') {
                    allWindows = false;  // Not all windows
                }
            }

            if (rowFilled) {
                score += allWindows ? 2 : 1;  // Update score based on tile type
                System.out.println("Row " + row + " completed. Current Score: " + score);
                rowsScored[row] = true;
            }
        }
    }

    /**
     * Activates a specific row, marking it as activated in the game logic.
     *
     * @param rowIndex The index of the row to activate.
     * Author: Vrushabh Dhoke
     */
    public void activateRow(int rowIndex) {
        activatedRows[rowIndex] = true;
    }

    /**
     * Activates a specific column, marking it as activated in the game logic.
     *
     * @param colIndex The index of the column to activate.
     * Author: Vrushabh Dhoke
     */
    public void activateColumn(int colIndex) {
        activatedColumns[colIndex] = true;
    }

    /**
     * Checks if a row is activated.
     *
     * @param rowIndex The index of the row.
     * @return true if the row is activated, false otherwise.
     * Author: Vrushabh Dhoke
     */
    public boolean isRowActivated(int rowIndex) {
        return activatedRows[rowIndex];
    }

    /**
     * Checks if a column is activated.
     *
     * @param colIndex The index of the column.
     * @return true if the column is activated, false otherwise.
     * Author: Vrushabh Dhoke
     */
    public boolean isColumnActivated(int colIndex) {
        return activatedColumns[colIndex];
    }

    /**
     * Returns the player's current score.
     *
     * @return The player's score.
     * Author: Vrushabh Dhoke
     */
    public int getScore() {
        return score;
    }
}
