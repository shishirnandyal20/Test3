package comp1110.ass2;

import java.util.Random;

public enum DieColor {
    RED, BLUE, PURPLE, GREEN, YELLOW, WHITE;

    // Method to get a random color
    public static DieColor getRandomColor() {
        Random random = new Random();
        return values()[random.nextInt(values().length)];
    }
}
