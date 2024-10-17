package comp1110.ass2;

/**
 * This class represents the logic for tile placement on a board.
 * It checks the validity of tile placement based on factors like
 * board boundaries, overlapping, adjacency, and rotation.
 *
 * @author Vrushabh Dhoke
 */
public class TilePlacement {

    // The width and height of the board
    private final int boardWidth = 5;
    private final int boardHeight = 9;

    /**
     * Determines if a tile can be placed on the board based on its position,
     * shape, and rotation, ensuring it fits within the board boundaries,
     * does not overlap, and is adjacent to an existing tile.
     *
     * @param boardState The current state of the board.
     * @param tileName The name of the tile being placed.
     * @param x The x-coordinate for placement.
     * @param y The y-coordinate for placement.
     * @param rotation The rotation of the tile (0, 90, 180, or 270 degrees).
     * @return {@code true} if the placement is valid, {@code false} otherwise.
     * @author Vrushabh Dhoke
     */
    public boolean isValidPlacement(char[][] boardState, String tileName, int x, int y, int rotation) {
        int[][] tileShape = TileDefinitions.tiles.get(tileName);
        if (tileShape == null) {
            return false; // Invalid tile name
        }

        int[][] rotatedShape = rotateTileShape(tileShape, rotation);

        // Check if the tile is within bounds and doesn't overlap
        if (!isWithinBoundsAndNoOverlap(boardState, rotatedShape, x, y)) {
            return false;
        }

        // Check if the tile is adjacent to an existing tile or at the bottom of the board
        return isAdjacentOrAtBottom(boardState, rotatedShape, x, y);
    }

    /**
     * Checks if the tile fits within the board boundaries and doesn't overlap with existing tiles.
     *
     * @param boardState The current state of the board.
     * @param tileShape The shape of the tile being placed.
     * @param x The x-coordinate for placement.
     * @param y The y-coordinate for placement.
     * @return {@code true} if the tile is within bounds and does not overlap, {@code false} otherwise.
     * @author Vrushabh Dhoke
     */
    private boolean isWithinBoundsAndNoOverlap(char[][] boardState, int[][] tileShape, int x, int y) {
        for (int i = 0; i < tileShape[0].length; i++) {
            int tileX = x + tileShape[0][i];
            int tileY = y + tileShape[1][i];

            if (tileX < 0 || tileX >= boardWidth || tileY < 0 || tileY >= boardHeight) {
                return false; // Tile is out of bounds
            }

            if (boardState[tileY][tileX] != '.') {
                return false; // Tile overlaps with an existing tile
            }
        }
        return true;
    }

    /**
     * Checks if the tile is adjacent to an existing tile or positioned at the bottom of the board.
     *
     * @param boardState The current state of the board.
     * @param tileShape The shape of the tile being placed.
     * @param x The x-coordinate for placement.
     * @param y The y-coordinate for placement.
     * @return {@code true} if the tile is adjacent to an existing tile or at the bottom, {@code false} otherwise.
     * @author Vrushabh Dhoke
     */
    private boolean isAdjacentOrAtBottom(char[][] boardState, int[][] tileShape, int x, int y) {
        boolean isAdjacent = false;
        for (int i = 0; i < tileShape[0].length; i++) {
            int tileX = x + tileShape[0][i];
            int tileY = y + tileShape[1][i];

            // Check if the tile is at the bottom of the board
            if (tileY == 0) {
                isAdjacent = true;
                break;
            }

            // Check adjacent positions
            if (hasAdjacentTile(boardState, tileX, tileY)) {
                isAdjacent = true;
                break;
            }
        }
        return isAdjacent;
    }

    /**
     * Checks if there is an adjacent tile to the specified position.
     *
     * @param boardState The current state of the board.
     * @param x The x-coordinate of the tile.
     * @param y The y-coordinate of the tile.
     * @return {@code true} if an adjacent tile exists, {@code false} otherwise.
     * @author Vrushabh Dhoke
     */
    private boolean hasAdjacentTile(char[][] boardState, int x, int y) {
        int[][] adjacentOffsets = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int[] offset : adjacentOffsets) {
            int adjX = x + offset[0];
            int adjY = y + offset[1];
            if (adjX >= 0 && adjX < boardWidth && adjY >= 0 && adjY < boardHeight) {
                if (boardState[adjY][adjX] != '.') {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Rotates the tile shape based on the specified rotation (0, 90, 180, or 270 degrees).
     * The shape is normalized to ensure the tile stays within valid bounds after rotation.
     *
     * @param shape The original shape of the tile.
     * @param rotation The degree of rotation (0, 90, 180, or 270).
     * @return The rotated shape of the tile.
     * @author Vrushabh Dhoke
     */
    private int[][] rotateTileShape(int[][] shape, int rotation) {
        int[] xOffsets = shape[0];
        int[] yOffsets = shape[1];
        int length = xOffsets.length;
        int[] newXOffsets = new int[length];
        int[] newYOffsets = new int[length];

        for (int i = 0; i < length; i++) {
            int x = xOffsets[i];
            int y = yOffsets[i];
            switch (rotation % 4) {
                case 1: // 90° clockwise
                    newXOffsets[i] = y;
                    newYOffsets[i] = -x;
                    break;
                case 2: // 180°
                    newXOffsets[i] = -x;
                    newYOffsets[i] = -y;
                    break;
                case 3: // 270° clockwise
                    newXOffsets[i] = -y;
                    newYOffsets[i] = x;
                    break;
                default: // 0° rotation
                    newXOffsets[i] = x;
                    newYOffsets[i] = y;
                    break;
            }
        }

        // Normalize the rotated shape
        int minX = findMin(newXOffsets);
        int minY = findMin(newYOffsets);
        for (int i = 0; i < length; i++) {
            newXOffsets[i] -= minX;
            newYOffsets[i] -= minY;
        }

        return new int[][]{newXOffsets, newYOffsets};
    }

    /**
     * Finds the minimum value in an array of integers.
     *
     * @param array The array of integers.
     * @return The minimum value found in the array.
     * @author Vrushabh Dhoke
     */
    private int findMin(int[] array) {
        int min = array[0];
        for (int val : array) {
            if (val < min) min = val;
        }
        return min;
    }
}
