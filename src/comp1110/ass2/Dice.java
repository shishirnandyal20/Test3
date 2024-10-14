package comp1110.ass2;

import comp1110.ass2.gui.Colour;  // Import the Colour enum
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.Random;

public class Dice {
    private Colour color;

    // Get all colors from the Colour enum but exclude GRAYz
    private static final List<Colour> availableColours = Arrays.stream(Colour.values())
            .filter(c -> c != Colour.GRAY)  // Exclude GRAY color
            .collect(Collectors.toList());

    // Constructor that rolls a random color
    public Dice() {
        roll();  // Call the roll method to set a random color
    }

    // Constructor that sets a specific color
    public Dice(Colour color) {
        this.color = color;
    }

    // Method to roll the dice and return the new random color
    public Colour roll() {
        Random random = new Random();
        int randomIndex = random.nextInt(availableColours.size());  // Get a random index from available colours
        this.color = availableColours.get(randomIndex);  // Set the dice color to a random color
        return this.color;  // Return the color after rolling
    }

    // Method to get the current color of the dice
    public Colour getColor() {
        return color;
    }

    //Set color


    public void setColor(Colour color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Dice shows: " + color.toString();
    }
}
