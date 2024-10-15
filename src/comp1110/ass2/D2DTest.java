//package comp1110.ass2;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//
//public class D2DTest {
//
//    private ScoreSheet scoreSheet;
//
//    // This method runs before each test, setting up a new ScoreSheet instance with two players.
//    @BeforeEach
//    public void setUp() {
//        scoreSheet = new ScoreSheet();
//        scoreSheet.addPlayer("Player1");  // Adding Player1 to the game
//        scoreSheet.addPlayer("Player2");  // Adding Player2 to the game
//    }
//
//    // This test checks if Player1 wins when their score hits exactly 12 points.
//    @Test
//    public void testPlayerWinsAtScore12() {
//        // Adding 10 points to Player1
//        scoreSheet.updateScore("Player1", 10);
//        // Adding 2 more points to Player1, making their total score 12
//        scoreSheet.updateScore("Player1", 2);
//
//        // We expect that Player1 should win since their score is now exactly 12
//        assertTrue(scoreSheet.hasWinner(), "Player1 should win when the score is 12");
//        // Verify that Player1 is declared the winner
//        assertEquals("Player1", scoreSheet.getWinner());
//    }
//
//    // This test makes sure that there's no winner if no one reaches 12 points.
//    @Test
//    public void testNoWinnerBefore12() {
//        // Player1 gets 10 points, still not enough to win
//        scoreSheet.updateScore("Player1", 10);
//        // Player2 gets 11 points, also not enough to win
//        scoreSheet.updateScore("Player2", 11);
//
//        // There should be no winner yet since neither player has 12 points
//        assertFalse(scoreSheet.hasWinner(),"There should be no winner if no one has reached 12" );
//        // We also expect no one to be declared a winner at this point
//        assertNull("No player should be declared a winner yet", scoreSheet.getWinner());
//    }
//
//    // This test checks if Player2 wins when their score goes above 12.
//    @Test
//    public void testPlayerWinsAbove12() {
//        // Player2 gets 15 points, which is more than enough to win
//        scoreSheet.updateScore("Player2", 15);
//
//        // We expect Player2 to be declared the winner since their score is greater than 12
//        assertTrue(scoreSheet.hasWinner(), "Player2 should win when the score exceeds 12");
//        // Verify that Player2 is the winner
//        assertEquals("Player2", scoreSheet.getWinner());
//    }
//}
