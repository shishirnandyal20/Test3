package comp1110.ass2;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import comp1110.ass2.Game;
import comp1110.ass2.Player;
import comp1110.ass2.TilePlacement;
import comp1110.ass2.Ability_Track;
import comp1110.ass2.gui.Colour;

/**
 * This class contains JUnit test cases for testing the Game, TilePlacement,
 * Ability_Track classes, and various functionalities like dice rolling,
 * tile placement, ability track updating, and turn-passing.
 *
 * @author Vrushabh Dhoke
 */
public class GameTest {

    private Game game;
    private Player player;
    private TilePlacement tilePlacement;
    private Ability_Track abilityTrack;

    /**
     * Initializes the objects required for testing before each test is run.
     *
     * @throws Exception if the setup fails.
     */
    @BeforeEach
    public void setUp() throws Exception {
        // Initialize objects for all test cases
        game = new Game(2); // Initializing game with 2 players
        player = new Player(5, 9); // Initializing player with board size 5x9
        tilePlacement = new TilePlacement(); // Initializing TilePlacement logic
        abilityTrack = new Ability_Track(); // Initializing AbilityTrack logic
        abilityTrack.initializeTrack(); // Set up ability track for testing
    }



    /**
     * Tests the initial dice roll to ensure it returns a valid set of colors.
     */
    @Test
    public void testInitialDiceRoll() {
        // Test that the dice roll produces valid colors
        Colour[] diceColors = game.rollDice();
        assertNotNull(diceColors); // Ensure diceColors array is not null
        assertEquals(5, diceColors.length); // Check that there are 5 dice
    }

    /**
     * Tests that the game prevents rerolling when the max reroll limit is reached.
     */
    @Test
    public void testMaxRerollsReached() {
        // Test that rerolling is blocked after the max reroll count is reached
        game.incrementRerollCounter();
        game.incrementRerollCounter(); // After two rerolls
        assertFalse(game.canReroll()); // Player should not be able to reroll
    }

    /**
     * Tests rerolling dice and ensuring rerolls are tracked correctly.
     */
    @Test
    public void testRerollDice() {
        // Test that dice can be rerolled before max rerolls are reached
        assertTrue(game.canReroll()); // Player should be allowed to reroll initially

        Colour[] rerolledDice = game.rollDice();
        assertNotNull(rerolledDice); // Ensure the rerolled dice are not null
        assertEquals(5, rerolledDice.length); // Check that there are 5 dice

        game.incrementRerollCounter(); // Increment reroll counter
        assertTrue(game.canReroll()); // Player should still be able to reroll once more
    }

    /**
     * Tests getting the current colors of rolled dice without rolling them.
     */
    @Test
    public void testGetRolledDiceColors() {
        Colour[] diceColors = game.getRolledDiceColors();
        assertNotNull(diceColors); // Ensure the dice colors are returned
        assertEquals(5, diceColors.length); // Ensure the array length is correct
    }



    /**
     * Tests placing a tile in a valid position on the board.
     */
    @Test
    public void testValidTilePlacement() {
        // Test placing a tile in a valid position on the player's board
        char[][] boardState = player.getBoardState();
        boolean result = tilePlacement.isValidPlacement(boardState, "R2", 0, 1, 0);
        assertTrue(result); // Tile should be placeable at (1, 1)
    }

    /**
     * Tests placing a tile outside the boundaries of the board.
     */
    @Test
    public void testInvalidTilePlacement_OutOfBounds() {
        // Test placing a tile outside the bounds of the board
        char[][] boardState = player.getBoardState();
        boolean result = tilePlacement.isValidPlacement(boardState, "R2", 5, 9, 0); // Out of bounds
        assertFalse(result); // Tile should not be placeable
    }

    /**
     * Tests placing a tile where another tile already exists (causing overlap).
     */
    @Test
    public void testTileOverlap() {
        // Test placing a tile in a location that causes overlap
        player.placeTile("R2", 1, 1, 0, new boolean[]{false, false}); // Place first tile
        char[][] boardState = player.getBoardState();
        boolean result = tilePlacement.isValidPlacement(boardState, "B2", 1, 1, 0); // Overlapping tile
        assertFalse(result); // Tile should not be placeable due to overlap
    }

    /**
     * Tests tile rotation to ensure that rotated shapes are handled properly.
     */
//    @Test
//    public void testTileRotation() {
//        char[][] boardState = player.getBoardState();
//        boolean result = tilePlacement.isValidPlacement(boardState, "R3", 2, 2, 1); // 90-degree rotation
//        assertTrue(result); // Tile should be placeable after rotation
//    }



    /**
     * Tests updating the ability track when a specific color is selected.
     */
    @Test
    public void testAbilityTrackUpdate() {
        // Test updating the ability track with a selected color
        abilityTrack.updateTrackOnDiceSelection(Colour.RED);
        int marked = abilityTrack.getMarked(Colour.RED);
        assertEquals(1, marked); // Check that the marked value for RED is 1
    }

    /**
     * Tests retrieving bonus availability for a specific color on the ability track.
     */
    @Test
    public void testBonusAvailable() {
        // Test the bonus available for a track after selection
        abilityTrack.updateTrackOnDiceSelection(Colour.BLUE);
        int bonusAvailable = abilityTrack.getBonusAvailable(Colour.BLUE);
        assertTrue(bonusAvailable >= 0); // Ensure bonus is available
    }

    /**
     * Tests the ability track's marked progress for a player after multiple updates.
     */
    @Test
    public void testAbilityTrackMultipleUpdates() {
        // Test marking multiple updates on the ability track
        abilityTrack.updateTrackOnDiceSelection(Colour.GREEN);
        abilityTrack.updateTrackOnDiceSelection(Colour.GREEN);
        int marked = abilityTrack.getMarked(Colour.GREEN);
        assertEquals(2, marked); // The marked count should be 2 after two updates
    }



    /**
     * Tests if the game correctly advances to the next player after passing the turn.
     */
    @Test
    public void testPassTurn() {
        // Test if the game correctly advances to the next player
        int currentPlayer = game.getCurrentPlayer(); // Get the current player
        game.nextPlayer(); // Move to the next player
        int nextPlayer = game.getCurrentPlayer();
        assertNotEquals(currentPlayer, nextPlayer); // Check that the player has changed
    }

    /**
     * Tests if the game loops back to the first player after all players have taken their turn.
     */
    @Test
    public void testTurnLoopBackToFirstPlayer() {
        // Ensure the game loops back to the first player after all players have taken a turn
        game.nextPlayer(); // Move to the next player
        game.nextPlayer(); // Move to the next player
        int firstPlayer = game.getCurrentPlayer(); // Should return to first player
        assertEquals(0, firstPlayer); // Should return to player 0
    }



    /**
     * Tests that the player's score can be retrieved correctly.
     */
    @Test
    public void testPlayerScore() {
        int score = game.getPlayerScore(0); // Get score for player 0
        assertEquals(0, score); // Initial score should be 0
    }

    /**
     * Tests if the game ends when a player reaches 12 points.
     */
//    @Test
//    public void testEndGameAt12Points() {
//        // Simulate score increment to 12 points
//        player.checkAllRowsForCompletion(player.getBoardState());
//        player.score = 12;
//
//        // Call the method that checks for game end
////        game.checkForEndGame();
//
//
//    }

    /**
     * Tests placing a tile at the very edge of the board.
     * Ensures the tile fits within bounds and respects the placement rules.
     */
    @Test
    public void testTilePlacementAtEdge() {
        boolean result = player.placeTile("R2", 3, 8, 0, new boolean[]{false, false});  // Place at top edge
        assertFalse(result);  // Tile should not be placed successfully at the edge
    }

    /**
     * Tests placing a tile that is not resting on the base or other tiles.
     * Ensures the game prevents such placements as per the rules.
     */
    @Test
    public void testTilePlacementWithoutSupport() {
        boolean result = player.placeTile("R2", 1, 5, 0, new boolean[]{false, false});  // Not resting on base or other tiles
        assertFalse(result);  // Tile should not be placed without base or tile support
    }

}
