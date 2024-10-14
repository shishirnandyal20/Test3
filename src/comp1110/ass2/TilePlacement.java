package comp1110.ass2;

public class TilePlacement {


    private final int boardWidth = 5;
    private final int boardHeight = 9;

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

    private int findMin(int[] array) {
        int min = array[0];
        for (int val : array) {
            if (val < min) min = val;
        }
        return min;
    }
}