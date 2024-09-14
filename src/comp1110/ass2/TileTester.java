package comp1110.ass2;

import comp1110.ass2.TileDefinitions;
import comp1110.ass2.gui.Colour;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.ScrollPane;
import javafx.stage.Stage;
import javafx.scene.text.Text;
import java.util.Map;

public class TileTester extends Application {

    static final int TILE_SIZE = 30;  // Size of each block in a tile

    @Override
    public void start(Stage stage) {
        VBox root = new VBox(20);  // Use VBox to display tiles vertically, add 20px spacing

        // Iterate over all the tiles in TileDefinitions
        for (Map.Entry<String, int[][]> entry : TileDefinitions.tiles.entrySet()) {
            String tileName = entry.getKey();
            int[][] coordinates = entry.getValue();

            // Create a label to show the tile name
            Text tileLabel = new Text(tileName);

            // Create a new GridPane to display the tile blocks
            GridPane tileGrid = new GridPane();

            // Get the color based on the first letter of the tile name
            Color tileColor = Colour.getColour(tileName.substring(0, 1)).getFXColor();

            // Find the lowest y value to adjust the y-coordinates to avoid negative indices
            int minY = Integer.MAX_VALUE;
            for (int i = 0; i < coordinates[1].length; i++) {
                minY = Math.min(minY, coordinates[1][i]);
            }

            // Display each block of the tile based on its coordinates
            for (int i = 0; i < coordinates[0].length; i++) {
                int x = coordinates[0][i];
                int y = coordinates[1][i] - minY;  // Adjust the y-coordinate to ensure non-negative values
                Rectangle rect = new Rectangle(TILE_SIZE, TILE_SIZE);
                rect.setFill(tileColor);
                rect.setStroke(Color.BLACK);  // Optional: add border to each block
                tileGrid.add(rect, x, y);  // Add each block to the GridPane
            }

            // Add the label and tile to the root layout
            root.getChildren().addAll(tileLabel, tileGrid);
        }

        // Wrap root VBox in a ScrollPane to allow scrolling
        ScrollPane scrollPane = new ScrollPane(root);
        Scene scene = new Scene(scrollPane, 300, 800);  // Adjust size as needed
        stage.setScene(scene);
        stage.setTitle("Tile Tester");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);  // Launch the JavaFX application
    }
}
