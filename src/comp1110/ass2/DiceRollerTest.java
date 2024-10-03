//package comp1110.ass2;
//
//import static org.junit.jupiter.api.Assertions.*;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import comp1110.ass2.gui.Colour;
//import java.util.List;
//
//public class DiceRollerTest {
//
//
//    private DiceRoller diceRoller;
//
//
//    @BeforeEach
//    public void setUp() {
//        diceRoller = new DiceRoller();
//    }
//
//    // Test initializes with exactly 5 dice
//    @Test
//    public void testDiceRollerInitializesWithFiveDice() {
//        assertEquals(5, diceRoller.getDiceList().size(), "DiceRoller should initialize with exactly 5 dice");
//    }
//
//    // Test to ensure all dice have valid colors (not GRAY)
//    @Test
//    public void testAllDiceHaveValidInitialColor() {
//        List<Dice> diceList = diceRoller.getDiceList();
//        for (Dice dice : diceList) {
//            assertNotNull(dice.getColor(), "Dice color should not be null");
//            assertNotEquals(Colour.GRAY, dice.getColor(), "Dice color should not be GRAY");
//        }
//    }
//
//    // Test that all dice changes the colors
//    @Test
//    public void testRollAllDiceChangesColors() {
//        List<Dice> diceList = diceRoller.getDiceList();
//        Colour[] initialColors = new Colour[5];
//
//        for (int i = 0; i < 5; i++) {
//            initialColors[i] = diceList.get(i).getColor();
//        }
//
//        diceRoller.rollAllDice();
//
//        boolean Change = false;
//        for (int i = 0; i < 5; i++) {
//            if (!initialColors[i].equals(diceList.get(i).getColor())) {
//                Change = true;
//                break;
//            }
//        }
//
//        assertTrue(Change, "At least one dice color should change after rolling all dice");
//    }
//
//    // Test dice have valid colors
//    @Test
//    public void testAllDiceHaveValidColorAfterRolling() {
//        diceRoller.rollAllDice();  // Roll all dice
//
//        List<Dice> diceList = diceRoller.getDiceList();
//        for (Dice dice : diceList) {
//            assertNotNull(dice.getColor(), "Dice color should not be null after rolling");
//            assertNotEquals(Colour.GRAY, dice.getColor(), "Dice color should not be GRAY after rolling");
//        }
//    }
//
//}
