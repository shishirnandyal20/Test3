package comp1110.ass2;

import java.util.HashMap;
import java.util.Map;
import comp1110.ass2.gui.LibraryView.LibraryItem;

/**
 * Represents a player in the game, managing a board and the tiles placed by the player.
 *
 * The player has a board of a specified width and height, where tiles can be placed.
 * The class provides methods to place tiles, print the board state, and handle tile rotations.
 *
 * Author: Vrushabh Dhoke
 */
public class Player {
    private final int width;  // Width of the board
    private final int height; // Height of the board
    private final Map<String, TilePlacement> placedTiles; // Map to track placed tiles
    private final char[][] boardState; // 2D array representing the board

    /**
     * Constructs a Player with a specified board size and initializes the board state.
     *
     * @param width The width of the board.
     * @param height The height of the board.
     */
    public Player(int width, int height) {
        this.width = width;
        this.height = height;
        this.placedTiles = new HashMap<>();
        this.boardState = new char[height][width];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                boardState[y][x] = '.'; // Initialize board state with empty tiles
            }
        }
    }

    /**
     * Prints the current state of the board to the console.
     */
    public void printBoard() {
        for (int y = height - 1; y >= 0; y--) {
            for (int x = 0; x < width; x++) {
                System.out.print(boardState[y][x] + " "); // Print each tile
            }
            System.out.println();
        }
    }

    /**
     * Returns the current board state.
     *
     * @return A 2D array representing the board state.
     */
    public char[][] getBoardState() {
        return boardState;
    }

    /**
     * Places a tile on the board at a specified position and rotation.
     *
     * @param tileName The name of the tile to place.
     * @param x The x-coordinate to place the tile.
     * @param y The y-coordinate to place the tile.
     * @param rotation The rotation of the tile (0-3).
     * @param windows An array indicating whether each tile position is a window.
     * @return True if the tile was successfully placed, false otherwise.
     */
    public boolean placeTile(String tileName, int x, int y, int rotation, boolean[] windows) {
        int[][] tileShape = LibraryItem.tiles.get(tileName); // Retrieve the tile shape from the library
        if (tileShape == null) {
            return false; // Invalid tile name
        }


        int[][] rotatedShape = rotateTileShape(tileShape, rotation); // Rotate the tile shape

        // Check if the tile is within bounds
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            if (tileX < 0 || tileX >= width || tileY < 0 || tileY >= height) {
                return false; // Tile is out of bounds
            }
        }

        // Check if the tile overlaps with existing tiles
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            if (boardState[tileY][tileX] != '.') {
                return false; // Tile overlaps, cannot place
            }
        }

        // Check if the tile has at least one tile below it
        boolean hasTileBelow = false;
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            if (tileY == 0 || (tileY > 0 && boardState[tileY - 1][tileX] != '.')) {
                hasTileBelow = true;
                break; // At least one tile is below
            }
        }

        if (!hasTileBelow) {
            return false; // The tile is in the air, cannot place
        }

        // Place the new tile
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            boardState[tileY][tileX] = windows[i] ? 'W' : 'O'; // Use 'W' for windows, 'O' for regular tiles
        }

        TilePlacement placement = new TilePlacement(tileName, x, y, rotation, rotatedShape, windows);
        placedTiles.put(tileName, placement); // Store the placed tile
        return true;
    }

    /**
     * Checks if a new tile placement fully covers an existing tile.
     *
     * @param existingTile The existing tile placement.
     * @param newX The x-coordinate of the new tile.
     * @param newY The y-coordinate of the new tile.
     * @param newShape The shape offsets of the new tile.
     * @return True if the new tile fully covers the existing tile, false otherwise.
     */
    private boolean fullyCovers(TilePlacement existingTile, int newX, int newY, int[][] newShape) {
        for (int i = 0; i < existingTile.shapeOffsets[0].length; i++) {
            int existingX = existingTile.x + existingTile.shapeOffsets[0][i];
            int existingY = existingTile.y + existingTile.shapeOffsets[1][i];
            boolean covered = false;
            for (int j = 0; j < newShape[0].length; j++) {
                int newTileX = newX + newShape[0][j];
                int newTileY = newY + newShape[1][j];
                if (existingX == newTileX && existingY == newTileY) {
                    covered = true;
                    break;
                }
            }
            if (!covered) {
                return false; // Not fully covered
            }
        }
        return true;
    }

    /**
     * Clears a tile from the board.
     *
     * @param tile The tile placement to clear from the board.
     */
    private void clearTileFromBoard(TilePlacement tile) {
        for (int i = 0; i < tile.shapeOffsets[0].length; i++) {
            int tileX = tile.x + tile.shapeOffsets[0][i];
            int tileY = tile.y + tile.shapeOffsets[1][i];
            boardState[tileY][tileX] = '.'; // Reset the tile to empty
        }
    }

    /**
     * Rotates a tile shape by a given amount.
     *
     * @param shape The original tile shape offsets.
     * @param rotation The amount to rotate (0-3).
     * @return A new 2D array containing the rotated shape offsets.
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
        int minX = findMin(newXOffsets); // Normalize offsets
        int minY = findMin(newYOffsets);
        for (int i = 0; i < length; i++) {
            newXOffsets[i] -= minX;
            newYOffsets[i] -= minY;
        }
        return new int[][]{newXOffsets, newYOffsets}; // Return the rotated offsets
    }

    /**
     * Finds the minimum value in an array.
     *
     * @param array The array to search.
     * @return The minimum value found in the array.
     */
    public int findMin(int[] array) {
        int min = array[0];
        for (int val : array) {
            if (val < min) min = val;
        }
        return min;
    }

    /**
     * Returns the map of placed tiles.
     *
     * @return A map containing the placed tiles and their placements.
     */
    public Map<String, TilePlacement> getPlacedTiles() {
        return placedTiles;
    }

    /**
     * Represents the placement of a tile on the board.
     */
    public static class TilePlacement {
        public final String tileName; // Name of the tile
        public final int x; // X-coordinate of the tile
        public final int y; // Y-coordinate of the tile
        public final int rotation; // Rotation of the tile
        public final int[][] shapeOffsets; // Shape offsets of the tile
        public final boolean[] windows; // Indicate if each position is a window

        /**
         * Constructs a TilePlacement with the specified attributes.
         *
         * @param tileName The name of the tile.
         * @param x The x-coordinate of the tile.
         * @param y The y-coordinate of the tile.
         * @param rotation The rotation of the tile.
         * @param shapeOffsets The shape offsets of the tile.
         * @param windows An array indicating if each position is a window.
         */
        public TilePlacement(String tileName, int x, int y, int rotation, int[][] shapeOffsets, boolean[] windows) {
            this.tileName = tileName;
            this.x = x;
            this.y = y;
            this.rotation = rotation;
            this.shapeOffsets = shapeOffsets;
            this.windows = windows;
        }
    }
}
