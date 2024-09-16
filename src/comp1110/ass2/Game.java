package comp1110.ass2;

import comp1110.ass2.gui.Colour;

import java.util.Map;
import comp1110.ass2.gui.LibraryView.LibraryItem;

public class Game {
    protected final Player[] players; // Changed to protected for testing
    private int currentPlayer;
    private final Dice[] dice;
    private final TileMarker tileMarker;

    public Game() {
        players = new Player[2];
        players[0] = new Player(5, 9);
        players[1] = new Player(5, 9);
        prefillPlayerOneBoard();
        currentPlayer = 0;
        dice = new Dice[5];
        setInitialDice();
        tileMarker = new TileMarker();

    }

    private void setInitialDice() {
        dice[0] = new Dice(Colour.RED);
        dice[1] = new Dice(Colour.RED);
        dice[2] = new Dice(Colour.RED);
        dice[3] = new Dice(Colour.BLUE);
        dice[4] = new Dice(Colour.WHITE);
    }

    private void prefillPlayerOneBoard() {
        players[0].placeTile("B3", 0, 0, 0, 1);
        players[0].placeTile("G4L", 3, 0, 0, 0);
//        players[0].placeTile("Y3", 2, 0, 0, 1);
//        BoardPrinter.printBoard(this, 0);
        players[0].printBoard();

    }

    public boolean placeTile(String tileName, int x, int y, int rotation, int flip) {
        boolean placed = players[currentPlayer].placeTile(tileName, x, y, rotation, flip);

        return placed;
    }

//    public boolean placeTileWithMarker(String tileName, int x, int y, int rotation, int flip, int[] markerCoords) {
//        boolean placed = players[currentPlayer].placeTile(tileName, x, y, rotation, flip);
//        if (placed) {
//            int[][] tileShape = LibraryItem.tiles.get(tileName);
//            int[][] flippedShape = players[currentPlayer].flipTileShape(tileShape, flip);
//            int[][] rotatedShape = players[currentPlayer].rotateTileShape(flippedShape, rotation);
//            // Call TileMarker to mark the blocks
//            players[currentPlayer].printBoard();
//        }
//        return placed;
//    }

    public Colour[] getRolledDiceColors() {
        Colour[] colors = new Colour[dice.length];
        for (int i = 0; i < dice.length; i++) {
            colors[i] = dice[i].getColor();
        }
        return colors;
    }

    public boolean canSelectTile(String tileName) {
        int requiredSize = LibraryItem.tiles.get(tileName)[0].length;
        int colorCount = 0;
        int wildcardCount = 0;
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

    public Map<String, Player.TilePlacement> getPlayerBoard(int playerIndex) {
        return players[playerIndex].getPlacedTiles();
    }

    public void nextPlayer() {
        currentPlayer = (currentPlayer + 1) % 2;
    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }

    public char[][] getPlayerBoardState(int playerIndex) {
        return players[playerIndex].getBoardState();
    }
}