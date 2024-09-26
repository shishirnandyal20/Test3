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

    public static void main(String[] args) {
        DiceRoller roller = new DiceRoller();
        System.out.println("Initial roll:");
        roller.displayDiceResults();  // Show initial results

        System.out.println("\nRolling all dice again:");
        roller.rollAllDice();  // Roll all dice again
        roller.displayDiceResults();  // Show the results after rolling again
    }
}
