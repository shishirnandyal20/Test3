package comp1110.ass2;

import comp1110.ass2.gui.GameGUI;
import comp1110.ass2.gui.LibraryView;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * This class represents a Player's building facade.
 * It handles tile placements, tracking the board state, and scoring based on rows and columns filled.
 * Author: Vrushabh Dhoke
 */
public class Player {
    private final int width;
    private final int height;
    public final Map<String, TilePlacement> placedTiles;
    private final char[][] boardState;
    final boolean[][] tilePlacementTracker;
    private int score = 0;
    private GameGUI gui;

    private Set<String> tilee = new HashSet<>();

    private boolean blueAbilityActivated;

    private boolean[] rowsScored = new boolean[9];  // To track if rows have been scored
    private boolean[] columnsScored = new boolean[5];  // To track if columns have been scored (assuming 5 columns)

    private boolean[] rowsCompleted = {false, false, false};  // Flags for specific rows (2, 4, 6)
    private boolean[] columnsCompleted = {false, false};  // Flags for specific columns (2 and 4)

    private boolean[] activatedRows = new boolean[9];  // Flags for all rows
    private boolean[] activatedColumns = new boolean[5];  // Flags for all columns


    /**
     * Constructor to initialize a player's board of given width and height.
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

        // Initialize the board and tracker
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                boardState[y][x] = '.';
                tilePlacementTracker[y][x] = false;
            }
        }
    }


    /**
     * Places a tile on the player's board if it does not overlap with existing tiles
     * and at least one square "rests on" either the base or another placed tile.
     *
     * @param tileName The name of the tile to be placed.
     * @param x        The x-coordinate of where the tile is placed.
     * @param y        The y-coordinate of where the tile is placed.
     * @param rotation The rotation of the tile.
     * @param windows  A boolean array indicating which parts of the tile are windows.
     * @return true if the tile is successfully placed, false otherwise.
     * Author: Vrushabh Dhoke
     */
    public boolean placeTile(String tileName, int x, int y, int rotation, boolean[] windows) {

        int[][] tileShape = LibraryView.LibraryItem.tiles.get(tileName);
        if (tileShape == null) {
            return false;  // Invalid tile shape
        }

        int[][] rotatedShape = rotateTileShape(tileShape, rotation);

        // Check bounds and overlapping tiles
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            if (tileX < 0 || tileX >= width || tileY < 0 || tileY >= height || boardState[tileY][tileX] != '.') {
                return false;  // Tile is out of bounds or overlaps an existing tile
            }
        }

        // Check if at least one square "rests on" either the base or another tile
        boolean restsOnBaseOrTile = false;
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];

            // Ensure the tile rests on the base (y == 0) or another placed tile
            if (tileY == 0 || boardState[tileY - 1][tileX] != '.') {
                restsOnBaseOrTile = true;
                break;
            }
        }

        if (!restsOnBaseOrTile) {
            return false;  // Tile must rest on the base or another tile
        }

        // Place the tile and mark the placement tracker
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            if (blueAbilityActivated){
                boardState[tileY][tileX] = 'W'; // All tiles will be windows when ability activated
            }else {
                boardState[tileY][tileX] = windows[i] ? 'W' : 'O';
            }
            tilePlacementTracker[tileY][tileX] = true;
        }

        blueAbilityActivated = false; // Reset the blue ability

        // Check for row/column completions after tile placement
        checkCoatOfArms(boardState);
        checkCoatOfArmsForColumns(boardState);
        checkAllRowsForCompletion(boardState);
        checkAllColumnsForCompletion(boardState);


        return true;
    }
    //for blue ability
    public void setBlueAbilityActivated(boolean activated){this.blueAbilityActivated = activated;}

    //for purple ability
    public boolean placeSingleSquareTile(int x,int y){
        if (x<0|| x >= width || y<0||y>=height){
            return false; // check out of bound
        }
        if(boardState[y][x]!='.'){
            return false; //check overlapping
        }

        // Check if the square "rests on" either the base or another tile
        boolean restsOnBaseOrTile = false;
        if (y == 0 || boardState[y - 1][x] != '.') {
            restsOnBaseOrTile = true;
        }
        if (!restsOnBaseOrTile) {
            return false;  // Tile must rest on the base or another tile
        }

        //Place the square
        if (blueAbilityActivated){
            boardState[y][x] = 'W'; // All tiles will be windows when blue ability activated
        }else {
            boardState[y][x]  = 'O';
        }
            tilePlacementTracker[y][x] = true;


        blueAbilityActivated = false; // Reset the blue ability

        //Check for row/column completions after tile placement
//        checkCoatOfArms(boardState);
//        checkCoatOfArmsForColumns(boardState);
//        checkAllRowsForCompletion(boardState);
//        checkAllColumnsForCompletion(boardState);


        return true;
    }

    /**
     * Checks if specific rows (2, 4, 6 from the bottom) are fully filled with tiles.
     * This method prints a message when a "coat of arms" is activated.
     *
     * @param boardState The current state of the board.
     * Author: Vrushabh Dhoke
     */
    public void checkCoatOfArms(char[][] boardState) {
        int[] rowsToCheck = {2, 4, 6};  // Rows to check from the bottom
        int columns = 5;  // Number of columns on the board

        for (int i = 0; i < rowsToCheck.length; i++) {
            int row = rowsToCheck[i];

            if (rowsCompleted[i]) {
                continue;  // Skip rows that have already been completed
            }

            boolean rowFilled = true;

            // Check each column of the row
            for (int col = 0; col < columns; col++) {
                if (boardState[7 - row][col] == '.') {
                    rowFilled = false;  // The row is not fully filled
                    break;
                }
            }

            if (rowFilled) {
                System.out.println("Coat of arms activated on row " + row + " from the bottom");
                gui.setRowCoA(row,true);
                rowsCompleted[i] = true;  // Mark this row as completed
            }
        }
    }

    /**
     * Checks if specific columns (2 and 4) are fully filled with tiles.
     * Activates a "coat of arms" if the columns are filled.
     *
     * @param boardState The current state of the board.
     * Author: Vrushabh Dhoke
     */
    public void checkCoatOfArmsForColumns(char[][] boardState) {
        int[] columnsToCheck = {2, 4};  // Columns to check
        int rows = boardState.length;  // Number of rows in the board

        for (int i = 0; i < columnsToCheck.length; i++) {
            int col = columnsToCheck[i];

            if (columnsCompleted[i]) {
                continue;  // Skip columns that have already been completed
            }

            boolean columnFilled = true;

            // Check each row of the column
            for (int row = 0; row < rows; row++) {
                if (boardState[row][col] == '.') {
                    columnFilled = false;  // Column is not fully filled
                    break;
                }
            }

            if (columnFilled) {
                System.out.println("Coat of arms activated on column " + col);
                gui.setRowCoA(col,true);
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
            if (cell == 'W' || cell == 'O') {
                continue;  // Valid cell
            } else {
                System.out.println("Row " + rowIndex + " is not filled (invalid cell at column " + col + ").");
                return false;  // Row is not fully filled
            }
        }
        return true;
    }

    /**
     * Prints the current state of the player's board for debugging.
     * Author: Vrushabh Dhoke
     */
    public void printBoard() {
        for (int y = height - 1; y >= 0; y--) {
            for (int x = 0; x < width; x++) {
                System.out.print(boardState[y][x] + " ");
            }
            System.out.println();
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
     * @param shape    The shape of the tile as x and y offsets.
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
                if (allWindows) {
                    score += 4;  // Column filled with windows
                } else {
                    score += 2;  // Mixed column
                }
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
                if (allWindows) {
                    score += 2;  // Row filled with windows
                } else {
                    score += 1;  // Mixed row
                }
                System.out.println("Row " + row + " completed. Current Score: " + score);
                rowsScored[row] = true;
            }
        }
    }

    /**
     * Activates a specific row.
     *
     * @param rowIndex The index of the row to activate.
     * Author: Vrushabh Dhoke
     */
    public void activateRow(int rowIndex) {
        activatedRows[rowIndex] = true;
    }

    /**
     * Activates a specific column.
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
