package comp1110.ass2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import comp1110.ass2.Game;
import comp1110.ass2.gui.LibraryView;

/**
 *checks that when an Ability object is instantiated with a specific ability type the
 * object is not null and that its type matches the expected value,
 * confirming successful object creation, the second test verifies that the ability's
 * type can correctly be set to another value.
 * @author Shishir Nandyal
 */


public class AbilityTest {

    @Test
    public void abilityinitilizationtest() {
        Ability ability = new Ability(Ability.AbilityType.EXTRA_CARD);


        assertNotNull(ability, "Ability should not be null");


        assertEquals(Ability.AbilityType.EXTRA_CARD, ability.getType(), "Ability type should be EXTRA_CARD");

        // making sure initial used state is false.
        assertFalse(ability.isUsed(), "Ability should not be marked as used upon initialization");
    }

    @Test
    public void abilitytypetest() {
        Ability ability = new Ability(Ability.AbilityType.CHANGE_CARD_COLOR); // another ability instance with different type

        assertEquals(Ability.AbilityType.CHANGE_CARD_COLOR, ability.getType(), "Ability type should be Change_Card_Color");
    }
}