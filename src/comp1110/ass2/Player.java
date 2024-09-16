package comp1110.ass2;

import java.util.HashMap;
import java.util.Map;
import comp1110.ass2.gui.LibraryView.LibraryItem;

public class Player {
    private final int width;
    private final int height;
    private final Map<String, TilePlacement> placedTiles;
    private final char[][] boardState;

    public Player(int width, int height) {
        this.width = width;
        this.height = height;
        this.placedTiles = new HashMap<>();
        this.boardState = new char[height][width];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                boardState[y][x] = '.';
            }
        }
    }


    public void printBoard() {
        for (int y = height - 1; y >= 0; y--) {
            for (int x = 0; x < width; x++) {
                System.out.print(boardState[y][x] + " ");
            }
            System.out.println();
        }
    }

    public char[][] getBoardState() {
        return boardState;
    }

    public boolean placeTile(String tileName, int x, int y, int rotation, int flip) {
        int[][] tileShape = LibraryItem.tiles.get(tileName);
        if (tileShape == null) {
            return false;
        }

        int[][] flippedShape = flipTileShape(tileShape, flip);
        int[][] rotatedShape = rotateTileShape(flippedShape, rotation);

        // Check if the tile is within bounds
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            if (tileX < 0 || tileX >= width || tileY < 0 || tileY >= height) {
                return false;
            }
        }

        // Check if the tile overlaps with existing tiles
        boolean isOverlapping = false;
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            if (boardState[tileY][tileX] != '.') {
                isOverlapping = true;
                break;
            }
        }

        // If overlapping, check if it's a valid replacement
        if (isOverlapping) {
            // Check if the new tile completely covers the existing tile
            for (TilePlacement existingTile : placedTiles.values()) {
                if (fullyCovers(existingTile, x, y, rotatedShape)) {
                    // Remove the existing tile
                    placedTiles.remove(existingTile.getTileName());
                    // Clear the board state for the existing tile
                    clearTileFromBoard(existingTile);
                    isOverlapping = false;
                    break;
                }
            }
            if (isOverlapping) {
                return false;
            }
        }

        // Place the new tile
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            boardState[tileY][tileX] = 'O';
        }


        TilePlacement placement = new TilePlacement(tileName, x, y, rotation, flip, rotatedShape);
        placedTiles.put(tileName, placement);
        return true;
    }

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
                return false;
            }
        }
        return true;
    }

    private void clearTileFromBoard(TilePlacement tile) {
        for (int i = 0; i < tile.shapeOffsets[0].length; i++) {
            int tileX = tile.x + tile.shapeOffsets[0][i];
            int tileY = tile.y + tile.shapeOffsets[1][i];
            boardState[tileY][tileX] = '.';
        }
    }

    public int[][] flipTileShape(int[][] shape, int flip) {
        int[] xOffsets = shape[0].clone();
        int[] yOffsets = shape[1].clone();
        int length = xOffsets.length;
        int maxX = findMax(xOffsets);
        int maxY = findMax(yOffsets);
        for (int i = 0; i < length; i++) {
            if (flip == 1) {
                xOffsets[i] = maxX - xOffsets[i];
            } else if (flip == 2) {
                yOffsets[i] = maxY - yOffsets[i];
            }
        }
        return new int[][]{xOffsets, yOffsets};
    }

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
        int minX = findMin(newXOffsets);
        int minY = findMin(newYOffsets);
        for (int i = 0; i < length; i++) {
            newXOffsets[i] -= minX;
            newYOffsets[i] -= minY;
        }
        return new int[][]{newXOffsets, newYOffsets};
    }

    public int findMin(int[] array) {
        int min = array[0];
        for (int val : array) {
            if (val < min) min = val;
        }
        return min;
    }

    public int findMax(int[] array) {
        int max = array[0];
        for (int val : array) {
            if (val > max) max = val;
        }
        return max;
    }

    public Map<String, TilePlacement> getPlacedTiles() {
        return placedTiles;
    }

    public static class TilePlacement {
        private final String tileName;
        private final int x;
        private final int y;
        private final int rotation;
        private final int flip;
        private final int[][] shapeOffsets;

        public TilePlacement(String tileName, int x, int y, int rotation, int flip, int[][] shapeOffsets) {
            this.tileName = tileName;
            this.x = x;
            this.y = y;
            this.rotation = rotation;
            this.flip = flip;
            this.shapeOffsets = shapeOffsets;
        }

        public boolean occupiesPosition(int posX, int posY) {
            for (int i = 0; i < shapeOffsets[0].length; i++) {
                int tileX = x + shapeOffsets[0][i];
                int tileY = y + shapeOffsets[1][i];
                if (tileX == posX && tileY == posY) {
                    return true;
                }
            }
            return false;
        }

        // Getters
        public String getTileName() { return tileName; }
        public int getX() { return x; }
        public int getY() { return y; }
        public int getRotation() { return rotation; }
        public int getFlip() { return flip; }
        public int[][] getShapeOffsets() { return shapeOffsets; }
    }
}