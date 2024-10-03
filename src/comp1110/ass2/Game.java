package comp1110.ass2;

import comp1110.ass2.gui.Colour;

import java.util.Map;
import comp1110.ass2.gui.LibraryView.LibraryItem;

public class Game {
    protected final Player[] players;
    //    protected final AbilityManager[] abilityManagers;
    private int currentPlayer;
    private final Dice[] dice;
    private final TileMarker tileMarker;

    public Game(int numPlayers) {

        players = new Player[numPlayers];

        for (int i = 0; i < numPlayers; i++) {
            players[i] = new Player(5, 9);
        }
//        abilityManagers = new AbilityManager[2];
        players[0] = new Player(5, 9);
        players[1] = new Player(5, 9);
//        abilityManagers[0] = new AbilityManager(this, 0);
//        abilityManagers[1] = new AbilityManager(this, 1);
//        prefillPlayerOneBoard();
        currentPlayer = 0;

//        setInitialDice();
        tileMarker = new TileMarker();
        dice = new Dice[5];  // Initialize five dice

        initializeDice();  // Properly initialize each dice in the array
    }


//    private void setInitialDice() {
//        dice[0] = new Dice(Colour.RED);
//        dice[1] = new Dice(Colour.RED);
//        dice[2] = new Dice(Colour.RED);
//        dice[3] = new Dice(Colour.BLUE);
//        dice[4] = new Dice(Colour.WHITE);
//    }

//    private void prefillPlayerOneBoard() {
//        players[0].placeTile("B3", 0, 0, 1);
//        players[0].placeTile("G4L", 3, 0, 0);
//        players[1].placeTile("B3", 0, 0, 1);
//        players[1].placeTile("G4L", 3, 0, 0);
////        players[1].printBoard();
//    }


    public boolean placeTile(String tileName, int x, int y, int rotation, boolean[] windows) {
        return players[currentPlayer].placeTile(tileName, x, y, rotation, windows);
    }
    private void initializeDice() {
        for (int i = 0; i < dice.length; i++) {
            if (i == dice.length - 1) {
                dice[i] = new Dice(Colour.WHITE); // Last dice is always white (wildcard)
            } else {
                dice[i] = new Dice(); // Other dice are random colors
            }
        }
    }

    // Method to roll all dice and return their colors
    public Colour[] rollDice() {
        Colour[] diceColors = new Colour[dice.length];
        for (int i = 0; i < dice.length; i++) {
            diceColors[i] = dice[i].roll();  // Roll the dice and get the color
        }
        return diceColors;  // Return the new colors after rolling
    }

    // Method to get the current dice colors (without rolling)
    public Colour[] getRolledDiceColors() {
        Colour[] colors = new Colour[dice.length];
        for (int i = 0; i < dice.length; i++) {
            colors[i] = dice[i].getColor();  // Get the color of each dice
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
