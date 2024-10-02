package comp1110.ass2;

import java.util.HashMap;
import java.util.Map;
import comp1110.ass2.gui.LibraryView.LibraryItem;

public class Player {
    private final int width;
    private final int height;
    private final Map<String, TilePlacement> placedTiles;
    private final char[][] boardState;

    private boolean blueAbilityActivated;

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

    public boolean placeTile(String tileName, int x, int y, int rotation, boolean[] windows) {
        int[][] tileShape = LibraryItem.tiles.get(tileName);
        if (tileShape == null) {
            return false;
        }

        int[][] rotatedShape = rotateTileShape(tileShape, rotation);

        // Check if the tile is within bounds
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            if (tileX < 0 || tileX >= width || tileY < 0 || tileY >= height) {
                return false;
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
                break;
            }
        }

        if (!hasTileBelow) {
            return false; // The tile is in the air, so we can't place it
        }

        // Place the new tile
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];
            //The original code//boardState[tileY][tileX] = windows[i] ? 'W' : 'O'; // Use 'W' for windows, 'O' for regular tiles
            // Check if blue ability is active, and place windows (W) in all cases if true
            if (blueAbilityActivated) {
                boardState[tileY][tileX] = 'W'; // All tiles will be windows
            } else {
                boardState[tileY][tileX] = windows[i] ? 'W' : 'O'; // Use 'W' for windows, 'O' for regular tiles
            }
            //The above part is an update
        }

        //reset the blue ability after used
        blueAbilityActivated = false;

        TilePlacement placement = new TilePlacement(tileName, x, y, rotation, rotatedShape, windows);
        placedTiles.put(tileName, placement);
        return true;
    }

    public void setBlueAbilityActivated(boolean activated) {
        this.blueAbilityActivated = activated;
    }

    //This method is implemented for purple ability
    public boolean placeSingleSquareTile(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return false; // Out of bounds
        }

        if (boardState[y][x] != '.') {
            return false; // Overlapping with existing tile
        }

        // Place the tile as a window or regular tile based on isWindow
        if (blueAbilityActivated) {
            boardState[y][x] = 'W';
        } else {
            boardState[y][x] = 'O';
        }

        //reset the blue ability after used
        blueAbilityActivated = false;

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

    public Map<String, TilePlacement> getPlacedTiles() {
        return placedTiles;
    }



        public class TilePlacement {
            private String tileName;
            private int x;
            private int y;
            private int rotation;
            private int[][] shapeOffsets;
            private boolean[] windows;

            public TilePlacement(String tileName, int x, int y, int rotation, int[][] shapeOffsets, boolean[] windows) {
                this.tileName = tileName;
                this.x = x;
                this.y = y;
                this.rotation = rotation;
                this.shapeOffsets = shapeOffsets;
                this.windows = windows;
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

//        public boolean occupiesPosition(int posX, int posY) {
//            for (int i = 0; i < shapeOffsets[0].length; i++) {
//                int tileX = x + shapeOffsets[0][i];
//                int tileY = y + shapeOffsets[1][i];
//                if (tileX == posX && tileY == posY) {
//                    return true;
//                }
//            }
//            return false;
//        }

            public boolean isWindow(int posX, int posY) {
                for (int i = 0; i < shapeOffsets[0].length; i++) {
                    int tileX = x + shapeOffsets[0][i];
                    int tileY = y + shapeOffsets[1][i];
                    if (tileX == posX && tileY == posY) {
                        return windows[i];
                    }
                }
                return false;
            }

            public boolean[] getWindows() {
                return windows;
            }
        // Getters
        public String getTileName() { return tileName; }
        public int getX() { return x; }
        public int getY() { return y; }
        public int getRotation() { return rotation; }
        public int[][] getShapeOffsets() { return shapeOffsets; }
    }
}