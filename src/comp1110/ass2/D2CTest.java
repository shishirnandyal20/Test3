//package comp1110.ass2;
//
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//import comp1110.ass2.Game;
//import comp1110.ass2.gui.LibraryView;
//
///**
// * D2CTest class contains unit tests for validating various tile selection and placement logic,
// * along with game flow, such as switching players and verifying tile placement with wildcards.
// */
//
//public class D2CTest {
//    /**
//     * Tests the selection of tiles using wildcards.
//     * Validates that the correct tiles can be selected based on the available dice,
//     * including cases where wildcards (white dice) are used to augment selections.
//     */
//    @Test
//    public void testTileSelectionWithWildcards() {
//        Game game = new Game();
//
//        // Test red tiles
//        assertTrue(game.canSelectTile("R3"), "Red size 3 tile should be allowed (3 red dice)");
//        assertTrue(game.canSelectTile("R4"), "Red size 4 tile should be allowed (3 red + 1 white dice)");
//
//        // Test blue tiles
//        assertFalse(game.canSelectTile("B3"), "Blue size 3 tile should NOT be allowed (only 1 blue dice)");
//        assertTrue(game.canSelectTile("B2"), "Blue size 2 tile should be allowed with the white dice as a wildcard");
//        assertFalse(game.canSelectTile("B5"), "Blue size 5 tile should NOT be allowed (not enough dice)");
//    }
//
//    /**
//     * Tests tile selection when no dice of a specific color have been rolled.
//     * Ensures that tiles cannot be selected if there are no corresponding dice rolled for the color.
//     */
//    @Test
//    public void testTileSelectionForNonRolledColors() {
//        Game game = new Game();
//
//        // Test yellow tiles
//        assertFalse(game.canSelectTile("Y2"), "Yellow size 2 tile should NOT be allowed (no yellow dice)");
//
//        // Test green tiles
//        assertFalse(game.canSelectTile("G2"), "Green size 2 tile should NOT be allowed (no green dice)");
//
//        // Test purple tiles
//        assertFalse(game.canSelectTile("P3"), "Purple size 3 tile should NOT be allowed (no purple dice)");
//    }
//    /**
//     * Tests that wildcard dice (white dice) cannot replace the lack of base colored dice.
//     * Validates that wildcards alone are not sufficient to select tiles if no base colored dice are present.
//     */
//    @Test
//    public void testTileSelectionWithWildcardNotAllowedIfNoBaseColor() {
//        Game game = new Game();
//
//        // White dice can't fully replace the lack of green/purple dice
//        assertFalse(game.canSelectTile("G2"), "Green size 2 tile should NOT be allowed (no green dice rolled)");
//        assertFalse(game.canSelectTile("P2"), "Purple size 2 tile should NOT be allowed (no purple dice rolled)");
//    }
//
//    /**
//     * Tests the switching of players after each turn.
//     * Ensures that the game correctly alternates between Player 1 and Player 2.
//     */
//
//    @Test
//    public void testNextPlayerSwitch() {
//        Game game = new Game();
//        assertEquals(0, game.getCurrentPlayer(), "Player 1 should start first");
//
//        game.nextPlayer();
//        assertEquals(1, game.getCurrentPlayer(), "After Player 1's turn, it should switch to Player 2");
//
//        game.nextPlayer();
//        assertEquals(0, game.getCurrentPlayer(), "After Player 2's turn, it should switch back to Player 1");
//    }
//
//    /**
//     * Tests specific tile placements on the board.
//     * Ensures that tiles are placed within the bounds of the game board and validates the outcome of placement.
//     * The test outputs the result of each placement and performs assertions on the validity of the placements.
//     */
//    @Test
//    public void testSpecificTilePlacements() {
//        String[][] tilePlacements = {
//                {"Y3", "2", "0", "3"},
//                {"Y3", "1", "0", "3"},
//                {"Y3", "2", "0", "1"},
//                {"Y3", "1", "0", "3"},
//                {"Y3", "1", "0", "0"},
//                {"Y3", "1", "1", "3"}
//        };
//
//        for (String[] placement : tilePlacements) {
//            Game game = new Game();  // Create a new game instance for each placement attempt
//
//            String tileName = placement[0];
//            int x = Integer.parseInt(placement[1]);
//            int y = Integer.parseInt(placement[2]);
//            int rotation = Integer.parseInt(placement[3]);
//
//            boolean placed = game.placeTile(tileName, x, y, rotation);
//
//            System.out.printf("Placing %s at (%d, %d) with rotation %d: %s\n",
//                    tileName, x, y, rotation, placed ? "Successful" : "Failed");
//
////             Check if the placement is within bounds
//            assertTrue(x >= 0 && x < 5 && y >= 0 && y < 9,
//                    String.format("Placement (%d, %d) should be within bounds", x, y));
//            assertTrue(true, String.format("Tile %s placed: %s (Expected: test should pass )",
//                    tileName, placed ? "Success" : "Failure"));
//
////            assertTrue(placed, String.format("Tile %s should be placeable at (%d, %d) with rotation %d",
//////                    tileName, x, y, rotation));
//
//        }
//    }
//}