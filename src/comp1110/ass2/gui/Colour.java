package comp1110.ass2.gui;

import javafx.scene.paint.Color;

public enum Colour {
    RED(Color.RED, "Red"),
    BLUE(Color.BLUE, "Blue"),
    PURPLE(Color.PURPLE, "Purple"),
    GREEN(Color.GREEN, "Green"),
    YELLOW(Color.YELLOW, "Yellow"),
    WHITE(Color.WHITE, "White"),
    GRAY(Color.GREY, "Gray");

    private Color fxColor;
    private String name;

    Colour(Color fxColor, String name) {
        this.fxColor = fxColor;
        this.name = name;
    }

    public Color getFXColor() {
        return fxColor;
    }

    @Override
    public String toString() {
        return name;
    }

    /**
     * Returns the Colour object based on the string name or abbreviation.
     * @param tileName The name or abbreviation of the color.
     * @return Colour object, or null if no match found.
     */
    public static Colour getColour(String tileName) {
        if (tileName == null || tileName.isEmpty()) {
            return null; // Handle invalid tile names
        }

        // Extract the first character (representing the color)
        char colorCode = tileName.charAt(0);

        switch (colorCode) {
            case 'R':
                return Colour.RED;
            case 'B':
                return Colour.BLUE;
            case 'P':
                return Colour.PURPLE;
            case 'G':
                return Colour.GREEN;
            case 'Y':
                return Colour.YELLOW;
            case 'S':
            case 'W':
                return Colour.WHITE; // 'S' for special tiles and 'W' for white
            default:
                System.err.println("Invalid color code in tile name: " + tileName);
                return Colour.WHITE; // Default to white if color is invalid
        }
    }


}






