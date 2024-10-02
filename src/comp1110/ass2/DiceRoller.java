package comp1110.ass2;

import comp1110.ass2.gui.Colour;
import java.util.ArrayList;
import java.util.List;

public class DiceRoller {
    private List<Dice> diceList;

    // Constructor to initialize 5 dice
    public DiceRoller() {
        diceList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            diceList.add(new Dice());  // Create 5 dice, each using a random color from Colour.java
        }
    }

    // Method to roll all 5 dice
    public void rollAllDice() {
        for (Dice dice : diceList) {
            dice.roll();  // Roll each dice
        }
    }

    // Method to display the result of all 5 dice
    public void displayDiceResults() {
        for (int i = 0; i < diceList.size(); i++) {
            System.out.println("Dice " + (i + 1) + " shows: " + diceList.get(i).getColor());
        }
    }

    public List<Dice> getDiceList() {
        return diceList;  // Return the list of dice
    }

    //Reroll selected dices, this is implemented for red ability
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

    // Change the color of specific dice, this is for green ability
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

    //Used for test purpose
    public void setDices(List<Colour> colors) {
        diceList.clear();  // Clear any existing dice
        for (Colour color : colors) {
            diceList.add(new Dice(color));  // Create dice with specified colors
        }
    }

    public static void main(String[] args) {
        DiceRoller roller = new DiceRoller();
        System.out.println("Initial roll:");
        roller.displayDiceResults();  // Show initial results

        System.out.println("\nRolling all dice again:");
        roller.rollAllDice();  // Roll all dice again
        roller.displayDiceResults();  // Show the results after rolling again
    }
}
