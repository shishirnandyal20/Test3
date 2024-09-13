package comp1110.ass2;

import java.util.ArrayList;
import java.util.List;

public class DiceRoller {
    private final List<DieColor> dice;  // List to store the result of the dice roll

    public DiceRoller() {
        dice = new ArrayList<>();
    }

    // Roll 5 dice and assign a random color to each die
    public void rollDice() {
        dice.clear();  // Clear previous results
        for (int i = 0; i < 5; i++) {
            dice.add(DieColor.getRandomColor());
        }
    }

    // Get the list of rolled dice
    public List<DieColor> getDice() {
        return dice;
    }

    // Programmatically replace white dice with a chosen color
    public void replaceWhiteDice(DieColor replacementColor) {
        for (int i = 0; i < dice.size(); i++) {
            if (dice.get(i) == DieColor.WHITE) {
                dice.set(i, replacementColor);  // Replace WHITE with the provided color
            }
        }
    }

    // Print the result of the dice roll
    public void printDice() {
        System.out.println("Dice roll results:");
        for (int i = 0; i < dice.size(); i++) {
            System.out.println("Die " + (i + 1) + ": " + dice.get(i));
        }
    }
}
