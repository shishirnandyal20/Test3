package comp1110.ass2;

import comp1110.ass2.gui.Colour;
import java.util.ArrayList;
import java.util.List;

/**
 * This class manages the logic for rolling dice, displaying results, and
 * performing special abilities like rerolling or changing the dice color.
 * It supports five dice by default and includes methods for handling specific game abilities.
 *
 * @author Vrushabh Dhoke
 */
public class DiceRoller {
    private List<Dice> diceList;

    /**
     * Constructor to initialize 5 dice. Each die is initialized with a random color
     * from the Colour.java enum.
     *
     * @author Vrushabh Dhoke
     */
    public DiceRoller() {
        diceList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            diceList.add(new Dice());  // Create 5 dice, each using a random color from Colour.java
        }
    }

    /**
     * Rolls all 5 dice. Each die in the list is rolled, updating its color based on the roll.
     *
     * @author Vrushabh Dhoke
     */
    public void rollAllDice() {
        for (Dice dice : diceList) {
            dice.roll();  // Roll each dice
        }
    }

    /**
     * Displays the result of all 5 dice. The method prints the color of each die
     * after the roll to the console.
     *
     * @author Vrushabh Dhoke
     */
    public void displayDiceResults() {
        for (int i = 0; i < diceList.size(); i++) {
            System.out.println("Dice " + (i + 1) + " shows: " + diceList.get(i).getColor());
        }
    }

    /**
     * Retrieves the list of dice currently in the game. This method returns the list
     * of dice objects, which can be used for further operations.
     *
     * @return List of dice currently being used in the game.
     * @author Vrushabh Dhoke
     */
    public List<Dice> getDiceList() {
        return diceList;  // Return the list of dice
    }

    /**
     * Rerolls selected dice, typically used for the red ability in the game. The method
     * takes a list of indices that represent the dice to be rerolled.
     *
     * @param indices The indices of the dice to be rerolled.
     * @author Vrushabh Dhoke
     */
    public void rerollDice(List<Integer> indices) {
        for (Integer index : indices) {
            if (index >= 0 && index < diceList.size()) {
                diceList.get(index).roll();
            } else {
                System.out.println("Invalid index: " + index);
            }
        }
        System.out.println("Rerolled dice at indices: " + indices);
    }

    /**
     * Changes the color of specific dice, typically used for the green ability. The method
     * sets the specified color to the dice at the given indices.
     *
     * @param newColor The new color to set for the dice.
     * @param indices The indices of the dice to change color.
     * @author Vrushabh Dhoke
     */
    public void changeDiceColor(Colour newColor, List<Integer> indices) {
        for (Integer index : indices) {
            if (index >= 0 && index < diceList.size()) {
                // Set the color of the specific dice to the new color
                diceList.get(index).setColor(newColor);
            } else {
                System.out.println("Invalid index: " + index);  // Handle invalid index
            }
        }
        System.out.println("Changed dice color to " + newColor + " at indices: " + indices);
    }

    /**
     * For testing purposes, this method sets the dice to specific colors.
     * It clears the existing dice and sets new dice with the given colors.
     *
     * @param colors A list of colors to set for the dice.
     * @author Vrushabh Dhoke
     */
    public void setDices(List<Colour> colors) {
        diceList.clear();  // Clear any existing dice
        for (Colour color : colors) {
            diceList.add(new Dice(color));  // Create dice with specified colors
        }
    }

    /**
     * Main method for testing the DiceRoller class. It demonstrates the initial roll,
     * rolling all dice again, and displaying the results.
     *
     * @param args Command-line arguments (not used).
     * @author Vrushabh Dhoke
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
