**Test Plan D2D**

**Class: Ability**  
This class represents an ability in the game, including its type and whether it has been used.

**Methods to be tested:**

**Ability(AbilityType type):**  
Test Purpose: \- To ensure that an ability is appropriately instantiated with a specified type.  
Test Case: \- Check that the type is successfully set during instantiation.

**AbilityType getType()**  
Test Purpose: Ensure that the ability type can be accurately accessed.  
Test Case: After generating an Ability instance, ensure that getType() returns the correct AbilityType.

**boolean isUsed()**  
Test Purpose: The purpose of this test is to confirm that the initial state of used is false upon instantiation.  
Test Case: After establishing an Ability instance, ensure that isUsed() returns False.

**Conditions that Cannot Be Tested in Isolation**  
Condition**:** If the used property changes, it cannot be tested.

Example Test: "After creating an Ability and calling any method that would mark it as used (if implemented in the future), isUsed() should return true."

**Class: Dice**  
This class represents a die that can show a color. It can be rolled to get a random color or initialized with a specific color.

**Methods to be Tested**

**Dice() (Default Constructor)**  
Test Purpose:: Ensure that a Dice object is instantiated with a random color.  
Test Case: Create a Dice instance and ensure that the color is one of the available options (not GRAY).

**Dice(Colour color) (Parameterized Constructor)**  
Test Purpose: Confirm that a Dice object may be instantiated with a specific color.  
Test Case: Create a Dice instance with a given Color and ensure that getColor() gives the proper color.

**Colour roll()**  
Test Purpose: Confirm that rolling the dice updates the color to a new random color.  
Test Case: Store the current color, call roll(), and verify that the new color is different (if randomness allows).

**Colour getColor()**  
Test Purpose: Ensure that the current color of the dice can be retrieved correctly.  
Test Case: After creating a Dice instance, check that calling getColor() returns the expected color (for both constructors).

**String toString()**  
Test Purpose: Verify the string representation of the Dice object.  
Test Case: Create a Dice and check that toString() returns a string that includes the coloor.

**Conditions that Cannot Be Tested in Isolation**  
Condition: The randomness of the roll() method cannot be tested directly as it may produce the same output various times.   
Example Test: "After calling roll() on a Dice instance, calling getColor(), it should return a different colour which is making an assumption that the randomness works accurately"

**Class: Dice Roller**

**Methods to be tested:**  
**DiceRoller() (Constructor)**  
Test Purpose: Confirm that a DiceRoller instance is created with five dice, each displaying a different randomly chosen color.  
Test Case: Instantiate a DiceRoller and verify that there are precisely five Dice objects in the diceList. Ensure that every Dice is created with a color that is valid, excluding GRAY.

**void rollAllDice()**  
Test Purpose: Make sure that every dice present in the diceList is rolled whenever this method is executed.  
Test Case: Save the colors of every die before executing rollAllDice(), then run the function and verify that at least one die has a changed color afterwards.

**void displayDiceResults()**  
Test Purpose: Verify if the procedure shows the present color of each dice accurately.  
Test Case: When testing the method, make sure to verify that the colors of the dice after rolling them align with the expected colors obtained from getColor().

**Class: Game** 

**Game() (Constructor)**  
Test Purpose: Make sure the Game object is properly set up, including both players, dice, and the tile marker.  
Test Case:Confirm the creation of two Player objects, Validate the initialization of currentPlayer as 0, Verify that the dice are initialized correctly with three red, one blue, and one white, Make sure that Player 1's board has tiles in the correct locations.

**boolean placeTile(String tileName, int x, int y, int rotation)**  
Test Purpose: Make sure to place tiles correctly for the current player on the board.  
Test Case:Put a tile on a legal spot for the current player and confirm the method gives a true result. Try to place a tile on an illegal spot (like overlapping or outside boundaries) and check that the method gives a false result.

**Colour\[\] getRolledDiceColors()**  
Test Purpose: Make sure the function accurately provides the colors of the dice that were rolled.  
Test Case:Check that the array received is the same as the anticipated dice colors (from setup or following a roll action, if relevant).

**boolean canSelectTile(String tileName)**  
Test Purpose: Make sure that the method accurately determines if a tile is eligible for selection based on the colors shown on the dice.  
Test Cases:Specify dice colors (e.g., two reds and three whites) and verify that the method accurately determines the necessary colors and wildcards for various tiles (e.g., a red tile needing two red or white dice). Challenge scenarios where the required dice outnumber the available colors, with the expectation of the method returning false.

**Map\<String, Player.TilePlacement\> getPlayerBoard(int playerIndex)**  
Test Purpose: Make sure the player's board receives the accurate tile placements.

Test Case:Once the player has placed their tiles, make sure to get the board and confirm that the map shows the tiles accurately.

**void nextPlayer()**  
Test Purpose: Make sure that the currentPlayer variable switches properly between the two players.  
Test Case:Begin with currentPlayer equal to 0, invoke nextPlayer(), and confirm that currentPlayer is now 1.Invoke nextPlayer() once more and confirm that currentPlayer loops back to 0\.

**int getCurrentPlayer()**  
Test Purpose: Confirm that the accurate current player is provided.  
Test Case:Invoke getCurrentPlayer() and verify that it outputs the correct player (according to the order of turns and nextPlayer() invocations).

**char\[\]\[\] getPlayerBoardState(int playerIndex)**  
Test Purpose: Make sure the function accurately gives back the player's board state in a 2D array of characters.  
Test Case:Put tiles on the board and make sure the 2D array accurately shows the board's status, Confirm that the board's size and contents are correct.

**Conditions that Cannot Be Tested in Isolation**  
Condition: The players take turns in a sequence, with one player's turn ending when nextPlayer() is called and the next player's turn starting.  
Example Test :When nextPlayer() is called, the value returned by getCurrentPlayer() changes from 0 to 1, causing placeTile() to now impact the board of the second player.

**Class: GameTemplate.java**  
This class sets up and runs the graphical user interface (GUI) for the Copenhagen Roll & Write game. It manages callbacks for events like starting the game, placing tiles, selecting dice, selecting tracks, and performing game actions.

**Methods to be Tested**  
**start(Stage stage)**  
Test Purpose: Make sure that the GUI initializes properly and that callbacks are correctly configured for game events.  
Test Case: Make sure that the GameGUI object is created and that the scene is properly configured with the specified width and height (GameGUI.WINDOW\_WIDTH, GameGUI.WINDOW\_HEIGHT). Confirm that the window title reads "Copenhagen Roll & Write".

**setOnStartGame((np, isAI) \-\> {...})**  
Test Purpose: Make sure that the callback for initiating a new game functions properly.  
Test Case:Ensure that when starting a new game with a designated number of players (such as 2 players), the message "start new game with 2 players" is shown. Confirm that the available tiles and dice are properly configured after initiating the game.

**setOnTilePlaced((p) \-\> {...})**  
Test Purpose: Make sure that the callback for placing a tile functions properly.  
Test Case:Emulate the act of placing a tile (for example, "R5") and confirm the message "tile placed: R5" appears on screen. Make sure that the game stops when the tile "R5" is placed, according to the callback logic provided.

**setOnDiceSelectionChanged((i) \-\> {...})**  
Test Purpose: Make sure that the callback for updating the selected dice functions properly.  
Test Case:Simulate choosing dice and confirm that the message "dice selection: \[list of chosen dice\]" appears.

**setOnTrackSelectionChanged((i) \-\> {...})**  
Test Purpose: Make sure that the callback for updating track selections functions properly.  
Test Case:Simulate choosing a track and confirm that the message "track selection: \[list of selected tracks\]" appears on the screen.

**setOnGameAction((s) \-\> {...})**  
Test Purpose:Make sure that the game actions' callback functions are functioning properly.  
Test Case:Perform a game action (e.g., "Surrender") and confirm that the message "action: Surrender" appears. Make sure that the list of actions is updated accurately based on specific actions taken (for example, "Reroll" becomes the only available action after selecting "Give up").

**setOnConfirm((s) \-\> {...})**  
Test Purpose: Make sure the callback for validating actions functions properly.  
Test Case:Test by mimicking the verification of an action and ensure that the message "confirm: \[action\]" appears.

**setOnPass((s) \-\> {...})**  
Test Purpose: Make sure that the callback function for executing actions functions properly.  
Test Case:Simulate skipping a turn and confirm that the message "pass: \[action\]" appears.

**Conditions that Cannot Be Tested in Isolation**  
Condition:Interplay among various GUI events and alterations in the game's state. For example, when a tile is placed, it impacts the actions that can be taken and the order of turns.  
Example Test:: Make sure to update the available actions correctly and start the next player's turn after placing a tile.

**Class: Player.java**  
This class represents a player in the Copenhagen Roll & Write game. It handles the player's board state, manages tile placements, checks for tile overlaps, and rotates tile shapes.

**Methods to be Tested**

**Player(int width, int height)**  
Test Purpose: Make sure the Player object is initialized properly and the board state begins with empty tiles.  
Test Case: Create a player with a board of certain dimensions (such as 5x5). Confirm that all positions on the board are '.' (empty). Verify that the width and height are accurate.

**printBoard()**  
Test Purpose: Ensure the board state is printed correctly.  
Test Case:Put some tiles on the board and confirm that the result matches the anticipated board state. Make sure the display of the board is in the proper format and direction.

**getBoardState()**  
Test Purpose: Verify that the correct current board state is returned.  
Test Case:Put tiles on the board and check the board state retrieved from getBoardState() against the anticipated board layout.

**placeTile(String tileName, int x, int y, int rotation)**  
Test Purpose: Ensure that tiles are placed correctly according to the given coordinates and rotation.  
Test Case:Test placing a tile on the board to confirm correct positioning.Check placing a tile outside the board to confirm return of false.Check overlapping tiles and replacement scenarios.Check placing a tile without support to ensure rejection.

**rotateTileShape(int\[\]\[\] shape, int rotation)**  
Test Purpose: Ensure that the tile shapes are rotated correctly according to the specified rotation.  
Test Case:Evaluate a tile shape without any rotation (rotation \= 0\) and confirm that it stays unchanged.Confirm that the tile shape is correctly transformed when rotated by 90, 180, and 270 degrees and make sure it stays within the bounds after rotation.

**fullyCovers(TilePlacement existingTile, int newX, int newY, int\[\]\[\] newShape)**  
Test Purpose:Make sure the method accurately determines if a new tile completely overlaps with an existing tile.  
Test Case:Conduct a test with a new tile completely covering the existing tile and confirm the method returns true. Test scenarios where the new tile partially covers the existing tile and confirm the method returns false.

**clearTileFromBoard(TilePlacement tile)**  
Test Purpose: Make sure the tile is removed accurately from the board.  
Test Case:Put a tile on the board, clear it with this technique, and confirm the board is updated accurately (spots once taken by the tile should show as '.').Test clearing several tiles and verify the state after every operation.

**findMin(int\[\] array)**  
Test Purpose: Make sure that the lowest value in an array is accurately recognized.  
Test Case:Give an array of numbers and check if the function gives the accurate lowest number. Experiment with positive, negative, and a mix of values.

**getPlacedTiles()**  
Test Purpose: Confirm that the function yields the accurate set of positioned tiles.  
Test Case:Put several tiles on the game board and make sure that the map generated by getPlacedTiles() has the accurate tile names and positions. Experiment with scenarios where no tiles are placed.

Conditions That Cannot Be Tested in Isolation  
**Condition**:When tiles overlap or are placed in tight spaces, interactions between them can occur, such as being partially out of bounds, partially covered, or unsupported.  
Example Test :Make sure that correctly identifying the parts that can or cannot be placed is done when placing a tile with partial overlap.

**Class: ScoreSheet.java**  
This class is responsible for managing player scores, updating them, and determining if there is a winner in the game.

**Methods to be Tested**

**ScoreSheet()**  
Test Purpose: Confirm that a ScoreSheet object is created with a player scores map that is empty.  
Test Case:Instantiate a ScoreSheet object and verify that the playerScores is vacant. Confirm that there are no players initially present in the score sheet.

**addPlayer(String playerName)**  
Test Purpose: Make sure that players are properly added to the scorecard with a starting score of 0\.  
Test Case:Include a player (e.g., "Player1") and confirm their presence in the playerScores map with a starting score of 0\. Test adding multiple players to ensure each starts with a score of 0\. Verify that adding a player with the same name twice does not reset the score.

**updateScore(String playerName, int points)**  
Test Purpose: Verify that a player's score is correctly updated by the given number of points.  
Test Case:Include a new player, adjust their score, and confirm the accuracy of the updated score. Experiment with deducting points from the score to test the system's response. Also, try updating the score for a player not in the map to verify no alterations are made.

**getScore(String playerName)**  
Test Purpose: Ensure the correct score for a player is returned.  
Test Case:Include a player, ensure getScore shows 0 beforehand, update their score, confirm the updated score, and retrieve the score of an unadded player (returning 0 as expected).

**hasWinner()**  
Test Purpose: Verify that the method correctly identifies if there is a winner.  
Test Case:Include a player with a score lower than 12 and confirm that hasWinner is false. Raise the player's score to 12 or higher and check that hasWinner is true.

**getWinner()**  
Test Purpose: Ensure the method returns the correct winner based on the scores.  
Test Case:Include numerous players, increase one player's score to 12 or higher, and confirm that the getWinner function accurately identifies the player. Examine a scenario where there is no winner (all scores under 12\) and validate that getWinner returns null. Verify how the method deals with multiple players reaching a score of 12 or higher (confirm it selects the first player to reach that score).

**Edge Cases and Special Conditions**  
**Case**: Player not in the score sheet.  
Test: Attempt to update or retrieve the score of a player who has not yet been added and verify that the result is as expected, i.e., no change in score or a default score of 0\.

**Case**: Negative scores.  
Test: Evaluate the situation in which points are removed (e.g., adjusting score with negative points) to confirm the score is updated accurately and does not drop below 0 unless permitted by the rules of the game.

**Case**: Multiple players winning simultaneously.  
Test: Update multiple players' scores to 12 or more and ensure that getWinner() behaves correctly (returns the first winner or as defined by the game rules).

**Class: TileDefinatons.java**  
This class defines a map of tiles with different configurations for various colors and shapes. Each tile is represented by a unique identifier and a 2D array describing the tile's shape and layout.

**Methods/Elements to be Tested**  
**tiles Static Map**  
Test Purpose: Make sure the map has the accurate entries, with each one showing a tile's specific ID and the 2D array defining its shape.  
Test Case:Ensure all anticipated tile keys are included in the map. Confirm that the 2D arrays for each tile accurately display the intended shape and structure.

**Edge Cases**  
**Case**: Missing or invalid tile key  
Test: Try to access a tile that is not present (for example, tiles.get("Z5")) and confirm that it either returns null or functions as predicted.

**Case**: Consistency in dimensions  
Test: Ensure that all sets of tiles maintain the specified dimensions for every shape (e.g., each entry should consist of two rows for x and y coordinates).

**Case**: Tile uniqueness  
Test: Make sure there are no repeated tile definitions (each key should correspond to a distinct tile shape).

**Class: TileMarker.java**  
This class is responsible for marking a tile's position on the board. Given a board's current state, the method `markTile` updates the board with markers 'X' for the specified tile's marker coordinate and 'O' for other tile parts.

**Methods/Elements to be Tested**

**markTile Method**  
Test Purpose: Ensure that the markTile method correctly updates the board based on the tile's shape and the marker coordinate.  
Test Case:Confirm that the tile is positioned accurately on the board, with 'X' at the designated spot and 'O' at all other spots within the shape. Make sure no modifications are made beyond the tile's boundaries or the board's limits.

**Edge Cases**  
**Case**: Marker Coordinate Outside the Tile  
Test: If the marker coordinate does not correspond to any section of the tile, the tile will only display 'O's. This might happen if the marker's position is not within the defined tile boundaries.

**Case**: Empty Board  
Test: Make sure that the method functions properly when the board is empty, such as when boardState is null or has zero size.

**Case**: Non-square Board  
Test: Check how the method handles a non-square board, e.g., a 3x5 board.

