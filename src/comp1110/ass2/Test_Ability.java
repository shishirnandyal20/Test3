//package comp1110.ass2;
//
//import comp1110.ass2.gui.Colour;
//import java.util.Arrays;
//import java.util.List;
//
//
//    public class Test_Ability {
//        public static void main(String[] args) {
//            // Initialize the Ability_Track instance and set it up
//            Ability_Track abilityTrack = new Ability_Track();
//            abilityTrack.initializeTrack();  // Initialize track values
//            // Initialize the DiceRoller instance
//
//
//            // Display initial track information for usable colors
//            System.out.println("Initial Ability Tracks:");
//            abilityTrack.displayTrackInfo( Colour.RED);
//            abilityTrack.displayTrackInfo( Colour.GREEN);
//            abilityTrack.displayTrackInfo( Colour.BLUE);
//            abilityTrack.displayTrackInfo(Colour.YELLOW);
//            abilityTrack.displayTrackInfo(Colour.PURPLE);
//
//            // Test updating the RED track with some example values
//            System.out.println("\nUpdating RED ability track:");
//            abilityTrack.setTrackInfo(Colour.RED, 0, 1, 2, 0, 2);  // Example values
//            abilityTrack.displayTrackInfo(Colour.RED);
//
//            // Test updating track on dice selection for RED
//            System.out.println("\nUpdating track after selecting RED track:");
//            abilityTrack.updateTrackOnDiceSelection(Colour.RED);
//            abilityTrack.displayTrackInfo( Colour.RED);  // Display updated RED track info
//
//            // Test updating track on dice selection for GREEN
//            System.out.println("\nUpdating track after selecting GREEN track:");
//            abilityTrack.updateTrackOnDiceSelection(Colour.GREEN);
//            abilityTrack.displayTrackInfo( Colour.GREEN);  // Display updated GREEN track info
//
//            // Test updating track on dice selection for BLUE
//            System.out.println("\nUpdating track after selecting BLUE track:");
//            abilityTrack.updateTrackOnDiceSelection(Colour.BLUE);
//            abilityTrack.displayTrackInfo(Colour.BLUE);  // Display updated BLUE track info
//
//            // Test availability checks
//            System.out.println("\nChecking availability:");
//            System.out.println("Is RED ability available? " + abilityTrack.isAbilityAvailable(Colour.RED));
//            System.out.println("Is GREEN bonus available? " + abilityTrack.isBonusAvailable(Colour.GREEN));
//
//            // Print all tracks for final check
//            System.out.println("\nFinal Ability Tracks:");
//            abilityTrack.displayTrackInfo( Colour.RED);
//            abilityTrack.displayTrackInfo(Colour.GREEN);
//            abilityTrack.displayTrackInfo( Colour.BLUE);
//            abilityTrack.displayTrackInfo(Colour.YELLOW);
//            abilityTrack.displayTrackInfo( Colour.PURPLE);
//
//            //test for abilities things
//
//            List<Colour> staticDiceColors = Arrays.asList(Colour.RED, Colour.BLUE, Colour.GREEN, Colour.YELLOW, Colour.PURPLE);
//
//            // Initialize the DiceRoller with the static list of colors
//            DiceRoller diceRoller = new DiceRoller();
//            diceRoller.setDices(staticDiceColors);
//            Player player = new Player(5,5);
//            // Initialize the Abilities instance
//            Abilities abilities = new Abilities(diceRoller, abilityTrack,player);
//
//            // Display initial track information for usable colors
//            System.out.println("Initial Ability Tracks:");
//            abilityTrack.displayTrackInfo( Colour.RED);
//            abilityTrack.displayTrackInfo( Colour.GREEN);
//            abilityTrack.displayTrackInfo( Colour.BLUE);
//            abilityTrack.displayTrackInfo( Colour.YELLOW);
//            abilityTrack.displayTrackInfo( Colour.PURPLE);
//
//            // Test the red ability to reroll some dice
//            System.out.println("\nTesting Red Ability:");
//            List<Integer> rerollIndices = Arrays.asList(0, 2);  // Indices of the dice to reroll
//            abilities.useAbility(Colour.RED, rerollIndices, null);  // Red ability does not require new color
//
//            // Display the results after rerolling
//            System.out.println("\nAfter using Red ability:");
//            diceRoller.displayDiceResults();
//
//            // Test the green ability to change color of some dice
//            System.out.println("\nTesting Green Ability:");
//            Colour newColor = Colour.YELLOW;  // The new color to change to
//            List<Integer> changeColorIndices = Arrays.asList(1, 3);  // Indices of the dice to change
//            abilities.useAbility(Colour.GREEN, changeColorIndices, newColor);
//
//            // Display the results after changing colors
//            System.out.println("\nAfter using Green ability:");
//            diceRoller.displayDiceResults();
//
//            // Print all tracks for final check
//            System.out.println("\nFinal Ability Tracks:");
//            abilityTrack.displayTrackInfo( Colour.RED);
//            abilityTrack.displayTrackInfo( Colour.GREEN);
//            abilityTrack.displayTrackInfo( Colour.BLUE);
//            abilityTrack.displayTrackInfo( Colour.YELLOW);
//            abilityTrack.displayTrackInfo( Colour.PURPLE);
//
//            // Test blue abilities
//
//            // Example tile data for a normal tile (not all windows)
//            String normalTileName = "B3"; // Replace with a valid tile name
//            int x = 0;
//            int y = 0;
//            int rotation = 0;
//            boolean[] normalWindows = {true, true, false};
//
//            player.placeTile(normalTileName,x,y,rotation,normalWindows);
//            player.printBoard();
//
//            //activate blue ability
//            abilities.useAbility(Colour.BLUE, null, null);
//            int k=2;
//            player.placeTile(normalTileName,k,y,rotation,normalWindows);
//            player.printBoard();
//
//            //check if the blue ability deactivate after being used
//            int l=2;
//            player.placeTile(normalTileName,x,l,rotation,normalWindows);
//            player.printBoard();
//
//            //check purple ability
//            abilityTrack.setTrackInfo(Colour.PURPLE, 0, 1, 2, 0, 3);
//            List<Integer> posistion =Arrays.asList(4,0);
//            abilities.useAbility(Colour.PURPLE,posistion,null);
//            player.printBoard();
//            //check use with blue together
//            abilityTrack.setTrackInfo(Colour.BLUE, 0, 1, 2, 0, 3);
//            List<Integer> posistion2 =Arrays.asList(4,1);
//            abilities.useAbility(Colour.BLUE,null,null);
//            abilities.useAbility(Colour.PURPLE,posistion2,null);
//            player.printBoard();
//            //check if blue reset
//            List<Integer> posistion3 =Arrays.asList(4,2);
//            abilities.useAbility(Colour.PURPLE,posistion3,null);
//            player.printBoard();
//
//
//
//        }
//
//
//    }
//
//
