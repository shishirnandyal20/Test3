package comp1110.ass2;

import comp1110.ass2.gui.Colour;
import java.util.List;

public class Abilities {

    private DiceRoller diceRoller;
    private Ability_Track abilityTrack;
    private Player player;

    public Abilities(DiceRoller diceRoller, Ability_Track abilityTrack, Player player) {
        this.diceRoller = diceRoller;
        this.abilityTrack = abilityTrack;
        this.player = player;
    }

    /**
     *Integrate usage of different abilities into a universe method
     * @author JingyuChen
     */
    public void useAbility(Colour colour, List<Integer> indices, Colour newColor) {
        switch (colour) {
            case RED:
                useRedAbility(indices);
                break;
            case BLUE:
                useBlueAbility();
                System.out.println("Blue ability activated, all upcoming tiles will be windows.");
                break;
            case PURPLE:
                usePurpleAbility(indices);
                break;
            case GREEN:
                useGreenAbility(newColor, indices);
                break;
            case YELLOW:
                useYellowAbility();
                break;
        }
    }

    // Red ability: Re-roll any dice
    /**
     *Red ability: Re-roll any dice
     * @author JingyuChen
     */
    private void useRedAbility(List<Integer> indices) {
        // Logic for re-rolling dice
        if (abilityTrack.isAbilityAvailable(Colour.RED)) {
            diceRoller.rerollDice(indices);
            abilityTrack.setTrackInfo(Colour.RED,
                    abilityTrack.getMarked(Colour.RED) ,
                    abilityTrack.getBonusAvailable(Colour.RED),
                    abilityTrack.getAbilityAvailable(Colour.RED) - 1, // Need to reduce the number of used ability
                    abilityTrack.getBonusToNext(Colour.RED),
                    abilityTrack.getAbilityToNext(Colour.RED));
            System.out.println("Red ability used to re-roll dice at indices: " + indices);
        } else {
            System.out.println("Red ability is not available.");
        }
    }

    // Blue ability: Replace X with O on the shape
    /**
     *Blue ability: Replace X with O on the shape
     * @author JingyuChen
     */
    private  void useBlueAbility() {
        // Logic for replacing X with O
        // Activate blue ability logic
        if (abilityTrack.isAbilityAvailable(Colour.BLUE)) {
            // Set the player's blue ability flag to true
            player.setBlueAbilityActivated(true);
            abilityTrack.setTrackInfo(Colour.BLUE,
                    abilityTrack.getMarked(Colour.BLUE),
                    abilityTrack.getBonusAvailable(Colour.BLUE),
                    abilityTrack.getAbilityAvailable(Colour.BLUE) - 1, // Reduce ability count
                    abilityTrack.getBonusToNext(Colour.BLUE),
                    abilityTrack.getAbilityToNext(Colour.BLUE));
            System.out.println("Blue ability used.");
            // Ability was activated
        } else {
            System.out.println("Blue ability is not available.");
            // Ability could not be activated
        }
    }

    // Purple ability: Draw one more X adjacent to the shape
    /**
     *Purple ability: Draw one more X adjacent to the shape
     * @author JingyuChen
     */
    private void usePurpleAbility(List<Integer> position) {
        // Logic for adding an adjacent X
        if (abilityTrack.isAbilityAvailable(Colour.PURPLE)) {
            if (position.size() == 2) {
                int x = position.get(0);
                int y = position.get(1);
                boolean isWindow = false;
                // Attempt to place the single-square tile at the specified position
                boolean success = player.placeSingleSquareTile(x, y); // Place without a window
                if (success) {
                    System.out.println("Purple ability used to place a single-square tile at (" + x + ", " + y + ")" +
                            (isWindow ? " with a window." : "."));
                } else {
                    System.out.println("Failed to place the single-square tile at (" + x + ", " + y + ").");
                }

                // Mark the ability as used
                abilityTrack.setTrackInfo(Colour.PURPLE,
                        abilityTrack.getMarked(Colour.PURPLE),
                        abilityTrack.getBonusAvailable(Colour.PURPLE),
                        abilityTrack.getAbilityAvailable(Colour.PURPLE) - 1, // Reduce ability count
                        abilityTrack.getBonusToNext(Colour.PURPLE),
                        abilityTrack.getAbilityToNext(Colour.PURPLE));
            } else {
                System.out.println("Invalid position for Purple ability. Expected 2 coordinates (x, y).");
            }
        } else {
            System.out.println("Purple ability is not available.");
        }
    }

    // Green ability: Change the color of a dice 、、、
    /**
     *Green ability: Change the color of a dice 、、、
     * @author JingyuChen
     */
    private void useGreenAbility(Colour newColor, List<Integer> indices) {
        // Logic for changing the color of a dice
        if (abilityTrack.isAbilityAvailable(Colour.GREEN)) {
            diceRoller.changeDiceColor(newColor, indices);
            abilityTrack.setTrackInfo(Colour.GREEN,
                    abilityTrack.getMarked(Colour.GREEN) ,
                    abilityTrack.getBonusAvailable(Colour.GREEN),
                    abilityTrack.getAbilityAvailable(Colour.GREEN) - 1, // Need to reduce the number of used ability
                    abilityTrack.getBonusToNext(Colour.GREEN),
                    abilityTrack.getAbilityToNext(Colour.GREEN));
            System.out.println("Green ability used to change dice color to " + newColor + " at indices: " + indices);
        } else {
            System.out.println("Green ability is not available.");
        }
    }

    // Yellow ability: Reuse a shape that has already been used
    /**
     *Yellow ability: Reuse a shape that has already been used
     * @author JingyuChen
     */
    private void useYellowAbility() {
        // Logic for reusing a shape
        //Will be implemented once we have our facade done
        System.out.println("Reusing shape for Yellow ability");
    }
}
