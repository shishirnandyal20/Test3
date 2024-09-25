package comp1110.ass2;

import org.junit.Test;
import static org.junit.Assert.*;

public class AbilityTest {

    @Test
    public void testAbilityConstructor() {
        Ability ability = new Ability(Ability.AbilityType.EXTRA_CARD);
        assertNotNull("Ability should not be null", ability);
        assertEquals("Ability type should be EXTRA_CARD", Ability.AbilityType.EXTRA_CARD, ability.getType());
        assertFalse("Ability should not be used upon instantiation", ability.isUsed());
    }

    @Test
    public void testGetType() {
        Ability ability = new Ability(Ability.AbilityType.CHANGE_CARD_COLOR);
        assertEquals("Ability type should be CHANGE_CARD_COLOR", Ability.AbilityType.CHANGE_CARD_COLOR, ability.getType());
    }

    @Test
    public void testIsUsed() {
        Ability ability = new Ability(Ability.AbilityType.DISCOUNT_SMALL_TILE);
        assertFalse("isUsed() should return false when ability is first created", ability.isUsed());
    }
}
