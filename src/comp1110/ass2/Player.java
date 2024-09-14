package comp1110.ass2;

public class Player {
    private final boolean[][] building;

    public Player(int width, int height) {
        building = new boolean[width][height]; // Initialize the 5x9 building grid
    }

    // Get the current state of the player's building
    public boolean[][] getBuildingState() {
        return building;
    }

    // Check if the tile can be placed on the player's building
    public boolean placeTile(String tileName, int x, int y, int rotation, boolean[] windows) {
        int[][] coords = TileDefinitions.tiles.get(tileName);

        // Check if tile fits within the grid and obeys placement rules
        for (int i = 0; i < coords[0].length; i++) {
            int tx = coords[0][i] + x;
            int ty = coords[1][i] + y;

            if (tx < 0 || tx >= building.length || ty < 0 || ty >= building[0].length || building[tx][ty]) {
                return false; // Invalid placement: out of bounds or overlapping
            }
        }

        // Ensure tile is either on the bottom row or has support (at least one space below is filled)
        boolean validPlacement = false;
        for (int i = 0; i < coords[0].length; i++) {
            int tx = coords[0][i] + x;
            int ty = coords[1][i] + y;

            // If the tile is on the bottom row (y == 0), it is valid
            if (ty == 0) {
                validPlacement = true;
                break;
            }

            // Otherwise, check if there's a tile directly below
            if (ty > 0 && building[tx][ty - 1]) {
                validPlacement = true;
            }
        }

        // If no valid placement found, return false
        if (!validPlacement) {
            return false;
        }

        // Place the tile
        for (int i = 0; i < coords[0].length; i++) {
            int tx = coords[0][i] + x;
            int ty = coords[1][i] + y;
            building[tx][ty] = true;
        }
        return true;
    }
}
