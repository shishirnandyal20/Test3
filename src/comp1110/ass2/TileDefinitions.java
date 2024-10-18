package comp1110.ass2;

import java.util.Map;

/**
 * This class defines a set of tile shapes for a game using a static map called tiles.
 * Each tile is represented as a grid of coordinates,The tiles are categorized by color with each color having several
 * predefined shapes and the number in the tile name
 * indicates the number of bricks that form the tile.
 * @author Shishir Nandyal
 */

public class TileDefinitions {
    public static final Map<String, int[][]> tiles = Map.ofEntries(
            // red tiles
            Map.entry("R2", new int[][]{{0, 0}, {0, 1}}),                         // R2: 2 bricks
            Map.entry("R3", new int[][]{{0, 1, 1}, {0, 0, 1}}),                   // R3: 3 bricks in a column
            Map.entry("R4", new int[][]{{0, 0, 1, 1}, {0, 1, 0, 1}}),             // R4: Square shape (2x2)
            Map.entry("R5", new int[][]{{1, 2, 0, 1, 2}, {0, 0, 1, 1, 1}})
            ,       // R5: Zigzag shape

            // blue
            Map.entry("B2", new int[][]{{0, 0}, {0, 1}}),                         // B2: Same as R2
            Map.entry("B3", new int[][]{{0, 1, 1}, {0, 0, 1}}),                   // B3: Same as R3
            Map.entry("B4L", new int[][]{{1, 1, 0, 1}, {0, 1, 2, 2}}),            // B4L: "L" shape
            Map.entry("B4R", new int[][]{{0, 0, 0, 1}, {0, 1, 2, 2}}),            // B4R: Mirrored "L"
            Map.entry("B5", new int[][]{{2, 1, 1, 1, 0}, {2, 2, 1, 0, 2}})
            ,       // B5: Zigzag, 5 blocks

            // purple
            Map.entry("P2", new int[][]{{0, 0}, {0, 1}}),                         // P2: 2 bricks
            Map.entry("P3", new int[][]{{0, 0, 0}, {0, 1, 2}}),                   // P3: 3 bricks
            Map.entry("P4", new int[][]{{0, 0, 0, 0}, {0, 1, 2, 3}}),             // P4: 4 bricks
            Map.entry("P5", new int[][]{{0, 1, 2, 3, 4}, {0, 0, 0, 0, 0}}),       // P5: 5 bricks in a row

            // green
            Map.entry("G2", new int[][]{{0, 0}, {0, 1}}),                         // G2: 2 bricks
            Map.entry("G3", new int[][]{{0, 0, 0}, {0, 1, 2}}),                   // G3: 3 bricks
            Map.entry("G4L", new int[][]{{0, 1, 1, 1}, {1, 0, 1, 2}}),            // G4L: "L" shape
            Map.entry("G4R", new int[][]{{0, 0, 0, 1}, {0, 1, 2, 1}}),            // G4R: Mirrored "L"
            Map.entry("G5", new int[][]{{0, 1, 1, 1, 2}, {1, 0, 1, 2, 1}}),       // G5: Plus shape

            // yellow
            Map.entry("Y2", new int[][]{{0, 0}, {0, 1}}),                         // Y2: Same as R2
            Map.entry("Y3", new int[][]{{0, 1, 1}, {0, 0, 1}}),                   // Y3: "L" shape
            Map.entry("Y4L", new int[][]{{0, 0, 1, 1}, {0, 1, 1, 2}}),            // Y4L: "L" shape, 4 bricks
            Map.entry("Y4R", new int[][]{{0, 0, 1, 1}, {1, 2, 0, 1}}),            // Y4R: Mirrored "L", 4 bricks
            Map.entry("Y5", new int[][]{{0, 0, 1, 2, 2}, {0, 1, 1, 1, 2}})        // Y5: Plus shape, 5 bricks
    );
}

