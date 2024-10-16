package comp1110.ass2;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import comp1110.ass2.gui.Colour;


public class DiceTest {
    private Dice dice;

    @BeforeEach
    public void setUp() {
        dice = new Dice();
    }

    // Test initialized with a valid color (excluding GRAY)
    @Test
    public void testDiceInitialColorIsValid() {
        Colour color = dice.getColor();
        assertNotNull(color, "The dice color should not be null");
        assertNotEquals(Colour.GRAY, color, "The dice color should not be GRAY");
    }

    // Test to check if rolling returns a valid color
    @Test
    public void testRollGeneratesValidColor() {
        for (int i = 0; i < 100; i++) {
            Colour color = dice.roll();
            assertNotNull(color, "The dice color should not be null after rolling");
            assertNotEquals(Colour.GRAY, color, "The dice color should not be GRAY after rolling");
        }
    }

    // Test to ensure the roll generates different color
    @Test
    public void testDiceRollChangesColor() {
        Colour initialColor = dice.getColor();
        boolean Change = false;

        for (int i = 0; i < 100; i++) {
            dice.roll();  // Roll the dice
            if (!dice.getColor().equals(initialColor)) {
                Change = true;
                break;
            }
        }

        assertTrue(Change, "The dice color should change after multiple rolls");
    }

    // Test constructing dice with a specific color
    @Test
    public void testDiceConstructorWithColor() {
        Dice diceWithColor = new Dice(Colour.RED);
        assertEquals(Colour.RED, diceWithColor.getColor(), "The dice should be initialized with the color RED");
    }

    // Test the toString method
    @Test
    public void testToStringMethod() {
        dice = new Dice(Colour.BLUE);
        String expected = "Dice shows: Blue";
        assertEquals(expected, dice.toString(), "The toString method should return the correct format");
    }
}


