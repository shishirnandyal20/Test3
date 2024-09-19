package comp1110.ass2;


public class Ability {
    public enum AbilityType {
        EXTRA_CARD,
        CHANGE_CARD_COLOR,
        DISCOUNT_SMALL_TILE,
        DISCOUNT_MEDIUM_TILE,
        DISCOUNT_LARGE_TILE,
        EXTRA_ACTION
    }

    private AbilityType type;
    private boolean used;

    public Ability(AbilityType type) {
        this.type = type;
        this.used = false;
    }

    public AbilityType getType() {
        return type;
    }

    public boolean isUsed() {
        return used;
    }
}