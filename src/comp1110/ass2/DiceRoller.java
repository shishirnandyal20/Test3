package comp1110.ass2;

import comp1110.ass2.gui.Colour;
import java.util.ArrayList;
import java.util.List;

/**
 * A class that simulates rolling a set of dice.
 * It initializes five dice, allows for rolling them, and displays their results.
 *
 * @author Vrushabh Dhoke
 */
public class DiceRoller {
    private List<Dice> diceList;  // List to hold the dice

    /**
     * Constructor to initialize 5 dice with random colors.
     */
    public DiceRoller() {
        diceList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            diceList.add(new Dice());  // Create 5 dice, each using a random color from Colour.java
        }
    }

    /**
     * Rolls all 5 dice, updating their values.
     */
    public void rollAllDice() {
        for (Dice dice : diceList) {
            dice.roll();  // Roll each dice
        }
    }

    /**
     * Displays the results of all rolled dice in the console.
     */
    public void displayDiceResults() {
        for (int i = 0; i < diceList.size(); i++) {
            System.out.println("Dice " + (i + 1) + " shows: " + diceList.get(i).getColor());
        }
    }

    /**
     * Returns the list of dice.
     *
     * @return A list containing the dice objects.
     */
    public List<Dice> getDiceList() {
        return diceList;  // Return the list of dice
    }

    /**
     * Main method to demonstrate the functionality of the DiceRoller class.
     * It initializes the DiceRoller, displays the initial roll results,
     * rolls the dice again, and displays the new results.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        DiceRoller roller = new DiceRoller();
        System.out.println("Initial roll:");
        roller.displayDiceResults();  // Show initial results

        System.out.println("\nRolling all dice again:");
        roller.rollAllDice();  // Roll all dice again
        roller.displayDiceResults();  // Show the results after rolling again
    }
}
