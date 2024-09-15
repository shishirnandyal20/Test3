package comp1110.ass2;

import comp1110.ass2.gui.Colour;
import java.util.HashMap;
import java.util.Map;

public class Game {
    private final Player[] players;  // Two players in the game
    private int currentPlayer;       // Keeps track of whose turn it is
    private final Dice[] dice;       // The dice we'll use for tile selection
    private final TileMarker tileMarker;
    // TileMarker instance

    // Constructor to set up the game for two players
    public Game() {
        players = new Player[2];
        players[0] = new Player(5, 9);  // Player 1's board (width 5, height 9)
        players[1] = new Player(5, 9);  // Player 2's board
          // Initialize TileMarker with player one's board state
        prefillPlayerOneBoard();        // Pre-fill Player 1's board with specified tiles
        currentPlayer = 0;              // Player 1 starts first
        dice = new Dice[5];             // Using 5 dice
        setInitialDice();
        tileMarker = new TileMarker();
        players[0].printBoard();// Set initial dice colors
    }

    // Manually set the dice to 3 red, 1 blue, and 1 white (wildcard)
    private void setInitialDice() {
        dice[0] = new Dice(Colour.RED);
        dice[1] = new Dice(Colour.RED);
        dice[2] = new Dice(Colour.RED);
        dice[3] = new Dice(Colour.BLUE);
        dice[4] = new Dice(Colour.WHITE);  // Wildcard
    }

    // Pre-fill Player 1's board with the tiles B3 and G4L
    private void prefillPlayerOneBoard() {
        // Place B3 tile at (0, 0), rotated 90°, horizontally flipped
        players[0].placeTile("B3", 0, 0, 0, 1);

        // Place G4L tile at (3, 0), no rotation, no flip
        players[0].placeTile("G4L", 3, 0, 0, 0);

    }

    // Place a tile on the current player's board
    public boolean placeTile(String tileName, int x, int y, int rotation, int flip) {
        return players[currentPlayer].placeTile(tileName, x, y, rotation, flip);
    }

    // **New Method**: Place a tile and mark one block as "X" and others as "O"
    public boolean placeTileWithMarker(String tileName, int x, int y, int rotation, int flip, int[] markerCoords) {
        // Place the tile first
        boolean placed = players[currentPlayer].placeTile(tileName, x, y, rotation, flip);

        // If tile placement is successful, mark the tile with X and O
        if (placed) {
            int[][] tileShape = TileDefinitions.tiles.get(tileName);
            int[][] flippedShape = players[currentPlayer].flipTileShape(tileShape, flip);
            int[][] rotatedShape = players[currentPlayer].rotateTileShape(flippedShape, rotation);

            // Call TileMarker to mark the blocks

        }
        players[currentPlayer].printBoard();
        return placed;
    }

    // Get the colors of the dice that were rolled (or set in this case)
    public Colour[] getRolledDiceColors() {
        Colour[] colors = new Colour[dice.length];
        for (int i = 0; i < dice.length; i++) {
            colors[i] = dice[i].getColor();
        }
        return colors;
    }


    // Check if the current player can select a tile based on the rolled dice
    public boolean canSelectTile(String tileName) {
        int requiredSize = TileDefinitions.tiles.get(tileName)[0].length; // Number of blocks in the tile
        int colorCount = 0;
        int wildcardCount = 0;

        // Count how many dice of the required color and wildcards are available
        Colour tileColour = getTileColour(tileName.charAt(0));

        for (Dice d : dice) {
            if (d.getColor() == tileColour) {
                colorCount++;
            } else if (d.getColor() == Colour.WHITE) {
                wildcardCount++;
            }
        }

        return (colorCount + wildcardCount) >= requiredSize;
    }

    // Get the Colour enum based on the tile's initial
    private Colour getTileColour(char tileInitial) {
        switch (tileInitial) {
            case 'R': return Colour.RED;
            case 'B': return Colour.BLUE;
            case 'G': return Colour.GREEN;
            case 'Y': return Colour.YELLOW;
            case 'P': return Colour.PURPLE;
            default: return null;
        }
    }


    // Get the player's board to check the board state
    public Map<String, TilePlacement> getPlayerBoard(int playerIndex) {
        return players[playerIndex].getPlacedTiles();
    }
    public void nextPlayer() {
        currentPlayer = (currentPlayer + 1) % 2;  // Switch between player 0 and 1
    }

    // Get the index of the current player (either 0 or 1)
    public int getCurrentPlayer() {
        return currentPlayer;
    }

    public char[][] getPlayerBoardState(int playerIndex) {
        return players[playerIndex].getBoardState();
    }
    // Inner class representing a Player
    private static class Player {
        private final int width;
        private final int height;
        private final Map<String, TilePlacement> placedTiles;  // Keep track of placed tiles
        private final char[][] boardState;  // 2D board state
        public void printBoard() {
            for (int y = height - 1; y >= 0; y--) {  // Iterate from top row to bottom
                for (int x = 0; x < width; x++) {
                    System.out.print(boardState[y][x] + " ");
                }
                System.out.println();  // New line after each row
            }
        }
        public Player(int width, int height) {
            this.width = width;
            this.height = height;
            this.placedTiles = new HashMap<>();
            this.boardState = new char[height][width];  // Initialize a 2D char array for the board

            // Fill the board with '.' to indicate empty spaces
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    boardState[y][x] = '.';
                }
            }
        }


        // Get the board state
        public char[][] getBoardState() {
            return boardState;
        }

        // Place a tile
        public boolean placeTile(String tileName, int x, int y, int rotation, int flip) {
            int[][] tileShape = TileDefinitions.tiles.get(tileName);
            if (tileShape == null) {
                return false;  // Invalid tile name
            }

            // Apply flipping and rotation
            int[][] flippedShape = flipTileShape(tileShape, flip);
            int[][] rotatedShape = rotateTileShape(flippedShape, rotation);

            // Ensure tile fits within bounds
            for (int i = 0; i < rotatedShape[0].length; i++) {
                int tileX = x + rotatedShape[0][i];
                int tileY = y + rotatedShape[1][i];

                if (tileX < 0 || tileX >= width || tileY < 0 || tileY >= height) {
                    return false;  // Tile is out of bounds
                }
            }

            // Ensure no overlap with existing tiles
            for (TilePlacement tp : placedTiles.values()) {
                for (int i = 0; i < rotatedShape[0].length; i++) {
                    int tileX = x + rotatedShape[0][i];
                    int tileY = y + rotatedShape[1][i];
                    if (tp.occupiesPosition(tileX, tileY)) {
                        return false;  // Overlaps with existing tile
                    }
                }
            }

            // Update the board state by marking the tile's position on the board
            for (int i = 0; i < rotatedShape[0].length; i++) {
                int tileX = x + rotatedShape[0][i];
                int tileY = y + rotatedShape[1][i];
                boardState[tileY][tileX] = 'O';  // Mark the board with 'O' for occupied tile spaces
            }

            // Optionally mark the first block of the tile as 'X'
            boardState[y][x] = 'X';  // Mark the first block of the tile

            // Place the tile
            TilePlacement placement = new TilePlacement(tileName, x, y, rotation, flip, rotatedShape);
            placedTiles.put(tileName, placement);
            return true;
        }

        // Flip the tile shape
        public int[][] flipTileShape(int[][] shape, int flip) {
            int[] xOffsets = shape[0].clone();
            int[] yOffsets = shape[1].clone();
            int length = xOffsets.length;

            int maxX = findMax(xOffsets);
            int maxY = findMax(yOffsets);

            for (int i = 0; i < length; i++) {
                if (flip == 1) { // Horizontal flip
                    xOffsets[i] = maxX - xOffsets[i];
                } else if (flip == 2) { // Vertical flip
                    yOffsets[i] = maxY - yOffsets[i];
                }
            }

            return new int[][]{xOffsets, yOffsets};
        }

        // Rotate the tile shape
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

            int minX = findMin(newXOffsets);
            int minY = findMin(newYOffsets);

            for (int i = 0; i < length; i++) {
                newXOffsets[i] -= minX;
                newYOffsets[i] -= minY;
            }

            return new int[][]{newXOffsets, newYOffsets};
        }

        // Helper methods for min/max
        private int findMin(int[] array) {
            int min = array[0];
            for (int val : array) {
                if (val < min) min = val;
            }
            return min;
        }

        private int findMax(int[] array) {
            int max = array[0];
            for (int val : array) {
                if (val > max) max = val;
            }
            return max;
        }

        // Get the placed tiles
        public Map<String, TilePlacement> getPlacedTiles() {
            return placedTiles;
        }
    }

    // Class to represent a tile placement on the board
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

        // Check if this tile occupies a given position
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
        public String getTileName() {
            return tileName;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }

        public int getRotation() {
            return rotation;
        }

        public int getFlip() {
            return flip;
        }

        public int[][] getShapeOffsets() {
            return shapeOffsets;
        }
    }
}
