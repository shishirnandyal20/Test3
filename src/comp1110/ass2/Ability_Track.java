package comp1110.ass2;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;
import comp1110.ass2.gui.Colour;

public class Ability_Track {

    private Map<Colour, List<Integer>> abilityTrack;

    private final int RESET_BONUS = 2;     // Reset value for "Next/+"
    private final int RESET_ABILITY = 4;   // Reset value for "Next/Ability"

    public Ability_Track() {
        abilityTrack = new HashMap<>();
    }

    public Ability_Track(int[] initVals){
        int nMarked = initVals[0];
        //int ,,, replace the setTrackInfo

    }
    /**
     *This step is to initialize the ability_track. The red will initialize with two available abilities. Other will
     *Initialize will zero available plus sign and ability.
     * the List<Integer> has 5 values, int nMarked, int nBonusToNext, int nAbilityToNext, int nBonusAvailable, int nAbilityAvailable
     * @author JingyuChen
     */
    public void initializeTrack() {
        List<Integer> initialValues = Arrays.asList(0, 0, 0, 1, 2);

        abilityTrack.put(Colour.RED, new ArrayList<>(Arrays.asList(0,0,2,1,2)));    // Initialize RED track, since it will automatically have two available ability
        abilityTrack.put(Colour.BLUE, new ArrayList<>(initialValues));
        abilityTrack.put(Colour.PURPLE, new ArrayList<>(initialValues));
        abilityTrack.put(Colour.GREEN, new ArrayList<>(initialValues));
        abilityTrack.put(Colour.YELLOW, new ArrayList<>(initialValues));
    }

    // Method to set/update a player's ability track with the provided values
    /**
     *Method to set/update a player's ability track with the provided values
     * @author JingyuChen
     */
    public void setTrackInfo(Colour colour, int nMarked, int nBonusToNext, int nAbilityToNext, int nBonusAvailable, int nAbilityAvailable) {
        List<Integer> trackInfo = Arrays.asList(nMarked,  nBonusToNext,  nAbilityToNext,  nBonusAvailable,  nAbilityAvailable);
        abilityTrack.put(colour, new ArrayList<>(trackInfo));
    }

    // Method to update the track when a colour of dice is selected
    /**
     *Method to update the track when a colour of dice is selected
     * @author JingyuChen
     */
    public void updateTrackOnDiceSelection(Colour colour) {
        List<Integer> track = abilityTrack.get(colour);


        int nMarked = track.get(0) + 1;


        int nBonusToNext = track.get(3) - 1;
        int nAbilityToNext = track.get(4) - 1;

        // Update bonus availability
        int nBonusAvailable = track.get(1);
        if (nBonusToNext == 0) {
            nBonusAvailable += 1;      // Unlock bonus
            nBonusToNext = RESET_BONUS; // Reset bonus tracker
        }

        // Update ability availability
        int nAbilityAvailable = track.get(2);
        if (nAbilityToNext == 0) {
            nAbilityAvailable += 1;     // Unlock ability
            nAbilityToNext = RESET_ABILITY; // Reset ability tracker
        }

        // Update the track with new values
        abilityTrack.put(colour, Arrays.asList(nMarked, nBonusAvailable, nAbilityAvailable, nBonusToNext, nAbilityToNext));
    }

    // A bunch of getters
    /**
     *getters
     * @author JingyuChen
     */
    public Map<Colour, List<Integer>> getAbilityTrack() {
        return abilityTrack;
    }

    // Get all track data for only a specific color
    public List<Integer> getTrackData(Colour colour) {
        return abilityTrack.get(colour);
    }

    public int getMarked(Colour colour) {
        return abilityTrack.get(colour).get(0);
    }

    public int getBonusAvailable(Colour colour) {
        return abilityTrack.get(colour).get(1);
    }

    public int getAbilityAvailable(Colour colour) {
        return abilityTrack.get(colour).get(2);
    }

    public int getBonusToNext(Colour colour) {
        return abilityTrack.get(colour).get(3);
    }

    public int getAbilityToNext(Colour colour) {
        return abilityTrack.get(colour).get(4);
    }

    // Check if an ability is available for a specific color
    /**
     *Check if an ability is available for a specific color
     * @author JingyuChen
     */
    public boolean isAbilityAvailable(Colour colour) {
        return abilityTrack.get(colour).get(2) > 0;
    }
    // Check if a bonus is available for a specific color
    public boolean isBonusAvailable(Colour colour) {
        return abilityTrack.get(colour).get(1) > 0;
    }

    // Print track information for a specific color, this is mainly for internal testings 、、、
    /**
     *Print track information for a specific color, this is mainly for internal testings 、、、
     * @author JingyuChen
     */
    public void displayTrackInfo(Colour colour) {
        List<Integer> track = abilityTrack.get(colour);
        System.out.println("Track for " + colour.toString() + ":");
        System.out.println("Marked (X): " + track.get(0));
        System.out.println("Bonuses Available: " + track.get(1));
        System.out.println("Abilities Available: " + track.get(2));
        System.out.println("Steps to Next Bonus: " + track.get(3));
        System.out.println("Steps to Next Ability: " + track.get(4));
    }
}
