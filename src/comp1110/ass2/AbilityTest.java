package comp1110.ass2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import comp1110.ass2.Game;
import comp1110.ass2.gui.LibraryView;

public class AbilityTest {

    @Test
    public void testAbilityInitialization() {
        // Create an Ability instance with a specific type
        Ability ability = new Ability(Ability.AbilityType.EXTRA_CARD);

        // Check that the Ability object is not null
        assertNotNull(ability, "Ability should not be null");

        // Verify that the Ability type is correctly set
        assertEquals(Ability.AbilityType.EXTRA_CARD, ability.getType(), "Ability type should be EXTRA_CARD");

        // Ensure the initial 'used' state is false
        assertFalse(ability.isUsed(), "Ability should not be marked as used upon initialization");
    }

    @Test
    public void testDifferentAbilityType() {
        // Create another Ability instance with a different type
        Ability ability = new Ability(Ability.AbilityType.CHANGE_CARD_COLOR);

        // Verify that the Ability type is correctly set
        assertEquals(Ability.AbilityType.CHANGE_CARD_COLOR, ability.getType(), "Ability type should be CHANGE_CARD_COLOR");
    }
}