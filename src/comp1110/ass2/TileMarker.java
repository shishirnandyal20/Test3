package comp1110.ass2;
import java.util.*;
import comp1110.ass2.gui.LibraryView.LibraryItem;

public class TileMarker {
    public void markTile(char[][] boardState, int x, int y, int[][] rotatedShape, int[] markerCoords) {

        // Iterate through the tile shape and update the boardState with 'X' and 'O'
        for (int i = 0; i < rotatedShape[0].length; i++) {
            int tileX = x + rotatedShape[0][i];
            int tileY = y + rotatedShape[1][i];

            // Ensure the tile is within the bounds of the board
            if (tileX >= 0 && tileX < boardState[0].length && tileY >= 0 && tileY < boardState.length) {
                if (tileX == markerCoords[0] && tileY == markerCoords[1]) {
                    boardState[tileY][tileX] = 'X';  // Mark this block as 'X'
                } else {
                    boardState[tileY][tileX] = 'O';  // Mark all others as 'O'
                }
            }
        }
    }
}
