package comp1110.ass2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import comp1110.ass2.Game;

public class D2CTest {

    /**
     * Test case: We're rolling 3 red dice, 1 blue dice, and 1 white dice (which can be any color).
     * - The player should be able to pick a red size 3 tile (R3).
     * - The player should also be able to pick a red size 4 tile (R4) since the white dice can fill in as a red one.
     * - The player should NOT be able to pick a blue size 3 tile (B3) because there's only 1 blue dice.
     * - The player should be able to pick a blue size 2 tile (B2) since the white dice can help out.
     * - The player should NOT be able to pick a blue size 5 tile (B5) because we don't have enough dice.
     */
    @Test
    public void testTileSelectionWithWildcards() {
        Game game = new Game();

        // Test red tiles
        assertTrue(game.canSelectTile("R3"), "Red size 3 tile should be allowed (3 red dice)");
        assertTrue(game.canSelectTile("R4"), "Red size 4 tile should be allowed (3 red + 1 white dice)");

        // Test blue tiles
        assertFalse(game.canSelectTile("B3"), "Blue size 3 tile should NOT be allowed (only 1 blue dice)");
        assertTrue(game.canSelectTile("B2"), "Blue size 2 tile should be allowed with the white dice as a wildcard");
        assertFalse(game.canSelectTile("B5"), "Blue size 5 tile should NOT be allowed (not enough dice)");
    }

    /**
     * Test case: Trying to pick tiles that don't match any of the rolled dice.
     * - There are no yellow dice, so picking a yellow tile should NOT work.
     * - There are no green dice, so green tiles shouldn't be allowed either.
     * - Same goes for purple tiles – no purple dice, so can't pick those.
     */
    @Test
    public void testTileSelectionForNonRolledColors() {
        Game game = new Game();

        // Test yellow tiles
        assertFalse(game.canSelectTile("Y2"), "Yellow size 2 tile should NOT be allowed (no yellow dice)");

        // Test green tiles
        assertFalse(game.canSelectTile("G2"), "Green size 2 tile should NOT be allowed (no green dice)");

        // Test purple tiles
        assertFalse(game.canSelectTile("P3"), "Purple size 3 tile should NOT be allowed (no purple dice)");
    }

    /**
     * Test case: White dice is a wildcard, but we shouldn't be able to select tiles without at least one actual color dice.
     * - Even though we have a white dice, green tiles should NOT be allowed (no green dice were rolled).
     * - Same for purple – can't pick purple tiles if no purple dice were rolled.
     */
    @Test
    public void testTileSelectionWithWildcardNotAllowedIfNoBaseColor() {
        Game game = new Game();

        // White dice can't fully replace the lack of green/purple dice
        assertFalse(game.canSelectTile("G2"), "Green size 2 tile should NOT be allowed (no green dice rolled)");
        assertFalse(game.canSelectTile("P2"), "Purple size 2 tile should NOT be allowed (no purple dice rolled)");
    }

    /**
     * Test case: Switching players after each turn.
     * - Player 1 should go first, and after calling nextPlayer(), it should switch to Player 2.
     * - After Player 2's turn, calling nextPlayer() should switch it back to Player 1.
     */
    @Test
    public void testNextPlayerSwitch() {
        Game game = new Game();
        assertEquals(0, game.getCurrentPlayer(), "Player 1 should start first");

        game.nextPlayer();
        assertEquals(1, game.getCurrentPlayer(), "After Player 1's turn, it should switch to Player 2");

        game.nextPlayer();
        assertEquals(0, game.getCurrentPlayer(), "After Player 2's turn, it should switch back to Player 1");
    }
}
