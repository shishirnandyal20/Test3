package comp1110.ass2.gui;

import comp1110.ass2.Ability_Track;
import comp1110.ass2.Game;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.TabPane;
import javafx.scene.control.Tab;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.geometry.Pos;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.input.MouseButton;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.List;
import java.util.stream.Collectors;

public class GameGUI extends BorderPane {

    public static final int BUILDING_WIDTH = 5;
    public static final int BUILDING_HEIGHT = 9;
    private int playersKeyPressCounter = 0;  // To track how many players have pressed a key
    private int totalPlayersToPress;  // Number of players who need to press a key

    static final int TITLE_FONT_SIZE = 24;
    static final int LARGE_FONT_SIZE = 20;
    static final int MEDIUM_FONT_SIZE = 18;
    static final int SMALL_FONT_SIZE = 12;

    private static final Border boxBorder = new Border(new BorderStroke(Color.GREY, BorderStrokeStyle.SOLID, new CornerRadii(5), BorderStroke.MEDIUM));

    // GUI components
    private Label current_player_view;
    private Game game;
    private TabPane player_selector;
    private PlayerStateView player_view;
    private BuildingView building_view;
    private LibraryView library_view;
    private FlowPane price_view;
    private DiceView dice_view;
    private StackPane control_view;
    private Node game_setup_controls;
    private Node current_player_controls;
    private Button b_reroll;
    private Button b_confirm;
    private Button b_pass;
    private MenuButton b_colour_change;

    private BiConsumer<Integer, boolean[]> onStartGame;
    private Consumer<String> onTileSelected;
    private Consumer<Placement> onTilePlaced;
    private Consumer<String> onConfirm;
    private Consumer<String> onPass;
    private Consumer<String> onGameAction;
    private Consumer<String> onReroll;
    private Consumer<String> onColourChange;



    private Placement candidate = null;
    private int candidate_index = -1;
    public void setGame(Game game) {
        this.game = game;
    }

    private void makeSetupControls() {
        VBox controls = new VBox();
        controls.setSpacing(4);
        // controls.setAlignment(Pos.CENTER);
        ToggleGroup np = new ToggleGroup();
        FlowPane npPane = new FlowPane();
        npPane.setHgap(2);
        npPane.getChildren().add(new Text("Number of players:"));
        for (int i = 2; i <= 4; i++) {
            RadioButton b = new RadioButton(Integer.toString(i));
            b.setToggleGroup(np);
            b.setUserData(i);
            npPane.getChildren().add(b);
        }
        controls.getChildren().add(npPane);
        FlowPane aiPane = new FlowPane();
        aiPane.setHgap(2);
        aiPane.getChildren().add(new Text("AI:"));
        for (int i = 0; i < 4; i++) {
            CheckBox b = new CheckBox(Integer.toString(i + 1));
            aiPane.getChildren().add(b);
        }
        controls.getChildren().add(aiPane);
        FlowPane gsPane = new FlowPane();
        gsPane.setHgap(2);
        gsPane.getChildren().add(new Text("Init state:"));
        TextField initStateString = new TextField();
        // initStateString.setPrefWidth(800);
        gsPane.getChildren().add(initStateString);
        controls.getChildren().add(gsPane);
        Button b_start = new Button("Start");
        b_start.setOnAction(e -> {
            Toggle np_selected = np.getSelectedToggle();
            boolean[] isAI = new boolean[4];
            for (int i = 0; i < 4; i++)
                isAI[i] = ((CheckBox) (aiPane.getChildren().get(i + 1))).isSelected();
            String gameString = initStateString.getText();
            if (gameString.length() > 0) {
                doStart(0, gameString, isAI);
            }
            else if (np_selected != null) {
                int n = (Integer) np_selected.getUserData();
                //System.out.println("selected " + n + " players");
                doStart(n, null, isAI);
            }
        });
        controls.getChildren().add(b_start);
        game_setup_controls = controls;
    }

    private void doStart(int nPlayers, String gameString, boolean[] isAI) {
        player_selector.getTabs().clear();
        for (int i = 0; i < nPlayers; i++) {
            Tab t = new Tab("Player " + Integer.toString(i));
            player_selector.getTabs().add(t);
        }
        control_view.getChildren().clear();
        control_view.getChildren().add(current_player_controls);
        player_selector.getSelectionModel().select(0);
        player_selector.getSelectionModel().selectedIndexProperty().addListener(
                (property, old_value, new_value) -> {
                    showState();
                });
        if (onStartGame != null)
            onStartGame.accept(nPlayers, isAI);
        showState();
        setAvailableDice(Arrays.stream(game.getRolledDiceColors())
                .map(Colour::toString)
                .collect(Collectors.toList()));
    }

    private Pane makeGameOverControls(int[] finalScores) {
        GridPane controls = new GridPane();
        controls.setAlignment(Pos.CENTER);
        controls.setHgap(10);
        controls.setVgap(4);
        Text header = new Text("Final scores");
        header.setFont(Font.font(TITLE_FONT_SIZE));
        // header.setAlignment(Pos.CENTER);
        controls.add(header, 0, 0, 2, 1);
        GridPane.setHalignment(header, HPos.CENTER);
        Button b_again = new Button("Play again");
        b_again.setOnAction(e -> {
            control_view.getChildren().clear();
            control_view.getChildren().add(game_setup_controls);
            showState();
        });
        controls.add(b_again, 0, 1, 2, 1);
        GridPane.setHalignment(b_again, HPos.CENTER);
        Button b_quit = new Button("Quit");
        b_quit.setOnAction(e -> Platform.exit());
        controls.add(b_quit, 0, 2, 2, 1);
        GridPane.setHalignment(b_quit, HPos.CENTER);
        return controls;
    }

    private void makePlayerControls() {
        GridPane controls = new GridPane();
        controls.setHgap(3);
        controls.setVgap(3);

        controls.setPadding(new Insets(3, 3, 3, 3));
        // b_reroll = new Button("Reroll");
        // controls.add(b_reroll, 0, 0);
        // b_reroll.setOnAction((e) -> {
        // 	if (onReroll != null)
        // 	    onReroll.accept(b_reroll.getText());
        //     });

        // Adding new button select tile

        b_confirm = new Button("Confirm (Player " + (getCurrentPlayerIndex() + 1) + ")");
        controls.add(b_confirm, 0, 1);
//        b_reroll = new Button("Reroll");
//        control_view.getChildren().add(b_reroll);
//        b_reroll.setOnAction((e) -> {
//            if (game.canReroll()) {
//                // Roll the dice using the game's rollDice method
//                Colour[] rerolledDice = game.rollDice();
//
//                // Update the GUI with the rerolled dice
//                setAvailableDice(Arrays.stream(rerolledDice)
//                        .map(Colour::toString)
//                        .collect(Collectors.toList()));
//
//                // Increment the reroll counter for the current player
//                game.incrementRerollCounter();
//                setMessage("Dice rerolled: " + Arrays.toString(rerolledDice));
//            } else {
//                // If the player has already rerolled twice, show a message
//                setMessage("No more rerolls allowed.");
//                b_reroll.setDisable(true);  // Disable the reroll button after 2 rerolls
//            }
//        });
        /**
         * Handles the action for the confirm button when clicked. This method checks if a tile candidate
         * is available, retrieves its properties, and attempts to place the tile in the game. If the tile
         * is placed successfully, it updates the game state, switches the player, and updates the
         * building view accordingly. If the tile cannot be placed or selected, appropriate messages are displayed.
         *
         * @author Vrushabh Dhoke
         */
        b_confirm.setOnAction((e) -> {
            if (candidate != null) {
                // Retrieve properties of the selected tile candidate
                String tileName = candidate.getTileName();
                int x = candidate.getX();
                int y = candidate.getY();
                int rotation = candidate.getRotation();
                int size = getTileSize(tileName);
                boolean[] windows = new boolean[size];

                // Get window configuration of the tile
                for (int i = 0; i < size; i++) {
                    windows[i] = candidate.getWindow(i);
                }

                // Check if the tile can be selected and placed on the game board
                if (game.canSelectTile(tileName)) {
                    if (game.placeTile(tileName, x, y, rotation, windows)) {
                        setMessage("Tile " + tileName + " placed successfully at (" + x + ", " + y + ")");

                        // Notify that the tile has been placed
                        if (onTilePlaced != null) {
                            onTilePlaced.accept(candidate);
                        }

                        // Get the current player and update the view
//                        int currentPlayer = player_selector.getSelectionModel().getSelectedIndex();
//                        building_view.show(currentPlayer); // Update the current player's building view

                        // Clear the current candidate and deselect the library view
                        candidate = null;
                        library_view.clearSelection();

                        // Circular queue implementation: iterate over other players (np-1)
//                        int np = player_selector.getTabs().size(); // Number of players
//                        int remainingPlayers = np - 1; // We skip the current player

//                        int nextPlayer = (currentPlayer + 1) % np; // Start with the next player
//                        while (remainingPlayers > 0) {
//                            // Move to the next player
//                            player_selector.getSelectionModel().select(nextPlayer);
//
//                            // Simulate checkbox selection for the next player
//                            // Assuming you have a method like `checkbox.getSelection()` to get the selection
//                            List<Integer> selections = checkbox.getSelection(); // Replace with actual method
//                            System.out.println("Player " + (nextPlayer + 1) + " selected checkbox: " + selections);
//
//                            // Clear the checkbox selection for this player
//                            checkbox.clearSelection(); // Clear selection (replace with actual method)
//
//                            // Move to the next player in a circular fashion
//                            nextPlayer = (nextPlayer + 1) % np;
//                            remainingPlayers--;
//
//                            // Optionally, you can add a delay here if you want players to select manually
//                            // Thread.sleep(1000); // Example for adding a delay if necessary
//                        }

//                        // Update the building view for the final next player
//                        building_view.show(nextPlayer);

                        // Display the updated game state
//                        showState();

                    } else {
                        // Handle failure to place the tile
                        setMessage("Failed to place tile " + tileName + " at (" + x + ", " + y + ")");
                    }
                } else {
                    // Handle case when tile cannot be selected
                    setMessage("Cannot select tile " + tileName);
                }
            } else if (onConfirm != null) {
                // If no tile is selected, trigger confirm action with button text
                onConfirm.accept(b_confirm.getText());
            }
        });









        b_pass = new Button("Pass (player #)");
        controls.add(b_pass, 0, 2);

        final int[] startingPlayer = {-1};  // To store the starting player index only once
        final Set<Integer> playersWhoPassed = new HashSet<>();  // To track players who have passed

// Handler for "Pass" button action
        b_pass.setOnAction((e) -> {
            game.nextPlayer();
            showState();

        });









        b_colour_change = new MenuButton("Action...");
        for (int i = 0; i < 5; i++) {
            Colour c = Colour.values()[i];
            MenuItem toC = new MenuItem("to " + c.toString());
            toC.setOnAction((e) -> {
                if (onColourChange != null)
                    onColourChange.accept(toC.getText());
            });
            // coa_XX.setTextFill(c.getFXColor());
            b_colour_change.getItems().add(toC);
        }
        controls.add(b_colour_change, 0, 0);
        current_player_controls = controls;

    }

    public void showState() {

        // Get the current player index from the game logic, not the UI
        int currentPlayerIndex = game.getCurrentPlayer();  // Retrieve the current player from the game

        // Update the player selector to reflect the current player's turn
        player_selector.getSelectionModel().select(currentPlayerIndex);

        // Show the current player's building view
        if (candidate != null && (currentPlayerIndex == candidate_index)) {
            building_view.show(currentPlayerIndex, candidate, false);  // Show building view with candidate
        } else {
            building_view.show(currentPlayerIndex);  // Show the building view for the current player
        }

        // Show the player state (e.g., scores, resources, etc.)
        if (currentPlayerIndex >= 0) {
            player_view.show(currentPlayerIndex);  // Update the player view for the current player
        }

        // Update the button text to reflect the current player’s turn
        b_confirm.setText("Confirm (Player " + (currentPlayerIndex + 1) + ")");
        b_pass.setText("Pass (Player " + (currentPlayerIndex + 1) + ")");
    }


    /**
     * Retrieves the index of the currently selected player from the player selector.
     *
     * @return The index of the currently selected player.
     *
     * @author Vrushabh Dhoke
     */
    private int getCurrentPlayerIndex() {
        return player_selector.getSelectionModel().getSelectedIndex();
    }

    /**
     * Determines the size of a tile based on its name.
     * The size is defined as follows:
     * - If the tile name starts with 'S', it is considered a special tile of size 1.
     * - Otherwise, the size is inferred from the second character of the tile name.
     *
     * @param tileName The name of the tile for which to determine the size.
     * @return The size of the tile, represented as an integer.
     *
     * @author Vrushabh Dhoke
     */
    private int getTileSize(String tileName) {
        // Implement logic to determine the size of the tile based on its name
        if (tileName.startsWith("S")) {
            return 1; // Special tiles are size 1
        } else {
            return Character.getNumericValue(tileName.charAt(1)); // Assumes the second character is the size
        }
    }

    private void makeMainLayout() {
        current_player_view = new Label("                 ");
        current_player_view.setFont(Font.font(24));
        this.setTop(current_player_view);

        VBox left = new VBox();
        left.setBorder(boxBorder);
        left.setAlignment(Pos.CENTER);
        left.setFillWidth(true);

        player_selector = new TabPane();
        player_selector.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        left.getChildren().add(player_selector);
        GridPane player_pane = new GridPane();
        //player_pane.setBorder(boxBorder);
        //player_pane.setSpacing(4);
        player_pane.setHgap(10);
        player_pane.setVgap(4);
        player_pane.setPadding(new Insets(2, 2, 2, 2));
        player_pane.setAlignment(Pos.CENTER);

        player_view = new PlayerStateView();
        player_pane.add(player_view, 0, 0);
        //player_pane.setHgrow(player_view, Priority.ALWAYS);
        building_view = new BuildingView(BUILDING_WIDTH, BUILDING_HEIGHT);
        building_view.setFocusTraversable(true);
        player_pane.add(building_view, 1, 0, 1, 2);
        //player_pane.setHgrow(building_view, Priority.ALWAYS);
        for (int x = 0; x < BUILDING_WIDTH; x++)
            for (int y = 0; y < BUILDING_HEIGHT; y++) {
                final int fx = x;
                final int fy = y;
                building_view.getSquare(x, y).setOnMouseClicked(e -> {
                    if (candidate != null) {
                        if (e.getButton() == MouseButton.SECONDARY) {
                            // interaction_state.setBrick(fx, fy);
                        }
                        else {
                            candidate.setPosition(fx, fy);
                        }
                        showState();
                    }
                    building_view.requestFocus();
                });
            }

        building_view.setOnKeyPressed(e -> {
            if (candidate == null) {
                e.consume();
                return;
            }
            switch (e.getCode()) {
                case RIGHT -> {
                    candidate.movePosition(1, 0);
                    showState();
                }
                case LEFT -> {
                    candidate.movePosition(-1, 0);
                    showState();
                }
                case UP -> {
                    candidate.movePosition(0, 1);
                    showState();
                }
                case DOWN -> {
                    candidate.movePosition(0, -1);
                    showState();
                }
                case SPACE, R -> {
                    candidate.rotateClockwise();
                    showState();
                }
                case DIGIT0, NUMPAD0 -> { candidate.setNoBrick(); showState(); }
                case DIGIT1, NUMPAD1 -> { candidate.setBrick(0); showState(); }
                case DIGIT2, NUMPAD2 -> { candidate.setBrick(1); showState(); }
                case DIGIT3, NUMPAD3 -> { candidate.setBrick(2); showState(); }
                case DIGIT4, NUMPAD4 -> { candidate.setBrick(3); showState(); }
                case DIGIT5, NUMPAD5 -> { candidate.setBrick(4); showState(); }
            }
            e.consume();
        });

        left.getChildren().add(player_pane);
        VBox.setVgrow(player_pane, Priority.ALWAYS);
        this.setCenter(left);
        BorderPane.setAlignment(left, Pos.CENTER);
        BorderPane.setMargin(left, new Insets(4, 4, 4, 4));

        VBox right = new VBox();
        right.setSpacing(4);
        right.setFillWidth(true);
        library_view = new LibraryView();
        library_view.setPrefWidth(400);
        library_view.setPrefHeight(200);
        library_view.setBorder(boxBorder);
        library_view.setPadding(new Insets(2, 2, 2, 2));
        library_view.setOnSelectionChanged((tile) -> {
            if (tile != null) {
                candidate = new Placement(tile, library_view.getItemSize(tile), 0, 0, 0);
                candidate_index = player_selector.getSelectionModel().getSelectedIndex();
            }
            else {
                candidate = null;
            }
            if (onTileSelected != null)
                onTileSelected.accept(tile);
            showState();
        });
        right.getChildren().add(library_view);
        price_view = new FlowPane();
        price_view.setAlignment(Pos.CENTER_LEFT);
        price_view.setBorder(boxBorder);
        price_view.setPadding(new Insets(2, 2, 2, 2));
        price_view.setMinHeight(40);
        // right.getChildren().add(price_view);
        dice_view = new DiceView(5);
        dice_view.setBorder(boxBorder);
        dice_view.setPadding(new Insets(2, 2, 2, 2));
        right.getChildren().add(dice_view);
        control_view = new StackPane();
        control_view.setBorder(boxBorder);
        control_view.setPadding(new Insets(2, 2, 2, 2));
        control_view.setAlignment(Pos.CENTER);
        right.getChildren().add(control_view);
        VBox.setVgrow(control_view, Priority.ALWAYS);
        BorderPane.setAlignment(right, Pos.CENTER_RIGHT);
        BorderPane.setMargin(right, new Insets(4, 4, 4, 4));
        this.setRight(right);
    }
    //////////////////////////////// Added code
    /////////////////////////////////////////////////////

    // Method to set up the track selection handler
    public void setupTrackSelectionListener() {
        // Set the event handler for when a track is selected
        player_view.getTrackSelectors().setOnSelectionChanged(index -> {
            // Get the current player index
            int currentPlayer = game.getCurrentPlayer();

            // Get the corresponding color based on checkbox index
            Colour selectedColour = getTrackColourByIndex(index);

            // Update the ability track in the game logic for the selected player and color
            game.updateAbilityTrackForPlayer(currentPlayer, selectedColour);

            // Fetch the updated track info and reflect the changes in the GUI
            updateTrackInGUI(currentPlayer, selectedColour);

            // Optionally, set a message in the GUI to display track selection
            setMessage("Track selection: " + getSelectedTracks());
        });
    }

    // Helper method to get the Colour corresponding to the track index
    private Colour getTrackColourByIndex(int index) {
        switch (index) {
            case 0: return Colour.RED;
            case 1: return Colour.BLUE;
            case 2: return Colour.PURPLE;
            case 3: return Colour.GREEN;
            case 4: return Colour.YELLOW;
            default: return null;  // Invalid selection
        }
    }

    // Method to update the Ability Track in the GUI after it's been changed
    public void updateTrackInGUI(int playerIndex, Colour colour) {
        // Use the getter method from Game to access player's ability track
        Ability_Track playerTrack = game.getPlayerAbilityTrack(playerIndex);

        int nMarked = playerTrack.getMarked(colour);
        int nBonusAvailable = playerTrack.getBonusAvailable(colour);
        int nAbilityAvailable = playerTrack.getAbilityAvailable(colour);
        int nBonusToNext = playerTrack.getBonusToNext(colour);
        int nAbilityToNext = playerTrack.getAbilityToNext(colour);

        // Call the setTrackInfo method to update the GUI
        setTrackInfo(playerIndex, colour.toString(),
                nMarked, nBonusAvailable, nAbilityAvailable,
                nBonusToNext, nAbilityToNext);
    }

    // Method to get the currently selected tracks



    //////////////////////////////////////////////////////////////////////
    // public interface

    public static final int WINDOW_WIDTH = 1200;
    public static final int WINDOW_HEIGHT = 700;
    public static final int MAX_N_PLAYERS = 4;

    public GameGUI() {
        super(); // BorderPane no-arg constructor
        makeMainLayout();
        makeSetupControls();
        makePlayerControls();
        control_view.getChildren().add(game_setup_controls);

    }


    /**
     * Set text in the message field at the top.
     */
    public void setMessage(String msg) {
        current_player_view.setText(msg);
    }

    /**
     * Set list of tiles to be shown in the tile "library" (top right).
     * This will also clear any current selection.
     */
    public void setAvailableTiles(List<String> tiles) {
        candidate = null;
        library_view.clearSelection();
        library_view.show(tiles);
    }

    /**
     * Clear selected tile. This does not change which tiles are shown
     * in the tile library, but will unselect the currently selected
     * tile, if any. This also means the selected tile will disappear
     * from the building view.
     */
    public void clearTileSelection() {
        candidate = null;
        library_view.clearSelection();
    }

    /**
     * Set list of dice (colours) to be shown in the dice view.
     * This will also clear any current dice selection.
     */
    public void setAvailableDice(List<String> colours) {
        dice_view.selectors().clearSelection();
        dice_view.show(colours);
    }

    /**
     * Clear dice selection. This does not change which dice are shown
     * in the dice view, but will unselect any currently selected dice.
     */
    public void clearDiceSelection() {
        dice_view.selectors().clearSelection();
    }

    /**
     * Get the currently selected dice.
     * @return a list of indices of the currently selected dice.
     */
    public List<Integer> getSelectedDice() {
        return dice_view.selectors().getSelection();
    }

    /**
     * Set the square at (x,y) in the specified player's building
     * facade to show the specified colour and window
     *
     * Use colour = "White" and window = false to make a square empty.
     * @param player The player whose building should be updated
     *        (0 to number of players - 1).
     * @param x The x position (column) of the square (0-4)
     * @param y The y position (row) of the square (0-8)
     * @param colour The colour to show. Must be one of the strings
     *        "Red", "Blue", "Purple", "Green", "Yellow", "Gray", or
     *        "White". The colour can be abbreviated to the initial
     *        letter only.
     * @param window true iff the square should show a window, false
     *        if it should not.
     */
    public void setFacadeSquare(int player, int x, int y, String colour, boolean window) {
        Colour c = Colour.getColour(colour);
        building_view.setSquare(player, x, y, c, window);
    }

    /**
     * Toggle display status of the coat-of-arms next to a row.
     * @param y The row index. Note that this must be one of 1, 3 or 5.
     * @param highlightOn Whether the CoA should be highlighted (shown
     *        in gold colour) or not (shown in black).
     */
    public void setRowCoA(int y, boolean highlightOn) {
        building_view.setRowCoA(y, highlightOn);
    }

    /**
     * Toggle display status of the coat-of-arms on top of a column
     * @param x The row index. Note that this must be one of 1 or 3.
     * @param highlightOn Whether the CoA should be highlighted (shown
     *        in gold colour) or not (shown in black).
     */
    public void setColumnCoA(int x, boolean highlightOn) {
        building_view.setColumnCoA(x, highlightOn);
    }

    /**
     * Set/update the information to be shown for one of a player's
     * ability tracks.
     * @param player The player whose ability track should be updated
     *        (0 to number of players - 1).
     * @param colour The colour of the track. Must be one of "Red",
     *        "Blue", "Purple", "Green" or "Yellow".
     * @param nMarked Number to be shown in the "X" column.
     * @param nBonusAvailable Number to show in the "Avail/+" column.
     * @param nAbilityAvailable Number to show in the "Avail/star" column.
     * @param nBonusToNext Number to show in the "Next/+" column.
     * @param nAbilityToNext Number to show in the "Next/star" column.
     */
    public void setTrackInfo(int player, String colour, int nMarked,
                             int nBonusAvailable, int nAbilityAvailable,
                             int nBonusToNext, int nAbilityToNext) {
        player_view.setTrackInfo(player, colour, nMarked,
                nBonusAvailable, nAbilityAvailable,
                nBonusToNext, nAbilityToNext);
    }

    /**
     * Clear track selection.
     */
    public void clearTrackSelection() {
        player_view.getTrackSelectors().clearSelection();
    }

    /**
     * Get the currently selected ability track(s).
     * @return a list of indices of the currently selected track(s).
     */
    public List<Integer> getSelectedTracks() {
        return player_view.getTrackSelectors().getSelection();
    }

    /**
     * End the current game.
     * This will bring up the end of game screen (in the lower right
     * corner), which shows the final scores and offers the choice to
     * quit or play again.
     */
    public void endGame(int[] finalScores) {
        Pane gameOverControls = makeGameOverControls(finalScores);
        control_view.getChildren().clear();
        control_view.getChildren().add(gameOverControls);
    }

    /**
     * Returns the index of the player whose score sheet is currently
     * being shown in the left part of the GUI.
     */
    public int getSelectedPlayer() {
        int i = player_selector.getSelectionModel().getSelectedIndex();
        return i;
    }

    /**
     * Set the list of actions to appear in the "Action..." menu.
     */
    public void setAvailableActions(List<String> actions) {
        b_colour_change.getItems().clear();
        for (String s : actions) {
            MenuItem act = new MenuItem(s);
            act.setOnAction((e) -> {
                if (onGameAction != null)
                    onGameAction.accept(act.getText());
            });
            b_colour_change.getItems().add(act);
        }
    }

    /**
     * Update the text on the Confirm and Pass buttons to indicate that
     * the current decision belongs to player i.
     */
    public void setControlPlayer(int i) {
        b_confirm.setText("Confirm (player " + Integer.toString(i) + ")");
        b_pass.setText("Pass (player " + Integer.toString(i) + ")");
    }

    // register event callbacks

    /**
     * Set the event handler to be called when a new game is started.
     * The handler will receive two arguments: the number of players
     * (an integer) and an array of boolean values, of the same length
     * as the number of players, indicating which players should be AI
     * controlled. (Of course, if your game does not have an AI, you
     * can ignore the second argument.)
     */
    public void setOnStartGame(BiConsumer<Integer, boolean[]> handler) {
        onStartGame = handler;
    }

    /**
     * Set the event handler to be called when the user selects a tile
     * from the "tile library" (on the top-right in the display). The
     * handler will receive one argument, which is the name of the
     * tile.
     *
     * The selected tile will be displayed as a "candidate" (outline)
     * on the building display of the currently selected player's
     * score sheet.
     */
    public void setOnTileSelected(Consumer<String> handler) {
        onTileSelected = handler;
    }

    /**
     * Set the event handler to be called when the user confirms
     * placement of a selected tile.
     * The handler will receive one argument, which is an object of
     * type `Placement` that contains all the details of the intended
     * placement.
     */
    public void setOnTilePlaced(Consumer<Placement> handler) {
        onTilePlaced = handler;
    }
    /**
     * Set the event handler to be called when the user changes the
     * selection of any die in the dice diplay. The event handler will
     * receive one argument, which is the index of of the die whose
     * selection status has changed.
     * This event only informs the handler that a dies selection has
     * changed, not whether the die is now selected or unselected. You
     * can use the `getSelectedDice()` method to get the indices of
     * currently selected dice.
     */
    public void setOnDiceSelectionChanged(IntConsumer handler) {
        dice_view.selectors().setOnSelectionChanged(handler);
    }

    /**
     * Set the event handler to be called when the user changes the
     * selection (checkbox) of any of the ability tracks. The event
     * handler will receive one argument, which is the index (0-4)
     * of the track whose selection status has changed.
     * This event only informs the handler that a selection has
     * changed, not whether the track is now selected or unselected.
     * You can use the `getSelectedTracks()` method to get the indices
     * of currently selected tracks.
     */
    public void setOnTrackSelectionChanged(IntConsumer handler) {
        player_view.getTrackSelectors().setOnSelectionChanged(handler);
    }

    /**
     * Set the event handler to be called when the "Confirm" button is
     * pressed in any situation except when it is pressed to confirm a
     * tile placement (this will generate a TilePlaced event instead).
     * The event handler will receive one argument, which is the
     * current label of the button.
     */
    public void setOnConfirm(Consumer<String> handler) {


        onConfirm = handler;
    }

    /**
     * Set the event handler to be called when the "Pass" button is
     * pressed. The event handler will receive one argument, which is
     * the current label of the button.
     */
    public void setOnPass(Consumer<String> handler) {
        onPass = handler;
    }

    /**
     * Set the event handler to be called when an item from the "Action"
     * menu button is selected. The event handler will receive one
     * argument, which is the label of the menu item.
     */
    public void setOnGameAction(Consumer<String> handler) {
        onGameAction = handler;
    }

    public void setScore(int player, int score) {
        player_view.setScore(player, score);
    }


    /**
     * Set the event handler to be called when the "Reroll" button is
     * pressed. The event handler will receive one argument, which is
     * the current label of the button.
     */
    public void setOnReroll(Consumer<String> handler) {
        onReroll = handler;
    }

    /**
     * Set the event handler to be called when an item from the "Change"
     * menu button is select The event handler will receive one argument,
     * which is the label of the item (i.e., one of "to Red", "to Blue",
     * etc)
     */
    public void setOnColourChange(Consumer<String> handler) {
        onColourChange = handler;
    }
    /**
     * Updates the building view for a specific player based on the given tile placement.
     * This method positions the tiles in the building view according to the placement
     * details and refreshes the display to reflect the changes.
     *
     * @param playerIndex The index of the player whose building view is being updated.
     * @param placement   The {@code Placement} object containing details about the tile's name,
     *                    position, and window states.
     *
     * @author Vrushabh Dhoke
     */
    public void updateBuildingView(int playerIndex, Placement placement) {
        // Retrieve details about the tile being placed
        String tileName = placement.getTileName();
        int x = placement.getX();
        int y = placement.getY();
        Colour colour = getTileColour(tileName); // Get the color corresponding to the tile name

        // Create a LibraryItem object based on the placement details
        LibraryView.LibraryItem item = new LibraryView.LibraryItem(placement);

        // Set the squares in the building view for the specified tile placement
        for (int i = 0; i < item.getSize(); i++) {
            int tileX = x + item.getX(i);
            int tileY = y + item.getY(i);
            boolean window = placement.getWindow(i); // Get the window state for the current tile
            building_view.setSquare(playerIndex, tileX, tileY, colour, window);
        }

        // Refresh the display to show the updated building view
        building_view.show(playerIndex);
    }


    /**
     * Retrieves the corresponding {@code Colour} based on the first character of the given tile name.
     * This method maps tile initials to their respective colors, returning a default color if the initial
     * character is not recognized.
     *
     * @param tileName The name of the tile from which to extract the color.
     * @return The corresponding {@code Colour} for the given tile name's initial character,
     *         or {@code Colour.WHITE} if the character is not recognized.
     *
     * @author Vrushabh Dhoke
     */
    private Colour getTileColour(String tileName) {
        // Get the first character of the tile name to determine the color
        char colourChar = tileName.charAt(0);

        // Map the character to the corresponding color
        switch (colourChar) {
            case 'R': return Colour.RED;     // 'R' corresponds to red
            case 'B': return Colour.BLUE;    // 'B' corresponds to blue
            case 'G': return Colour.GREEN;   // 'G' corresponds to green
            case 'Y': return Colour.YELLOW;  // 'Y' corresponds to yellow
            case 'P': return Colour.PURPLE;  // 'P' corresponds to purple
            default: return Colour.WHITE;     // Return white for unrecognized initials
        }
    }
    private Colour getColourFromTrackIndex(int trackIndex) {
        switch (trackIndex) {
            case 0:
                return Colour.RED;
            case 1:
                return Colour.BLUE;
            case 2:
                return Colour.PURPLE;
            case 3:
                return Colour.GREEN;
            case 4:
                return Colour.YELLOW;
            default:
                return null;
        }
    }


    private void waitForTrackSelection(int nextPlayer) {
        while (true) {
            List<Integer> selectedTracks = getSelectedTracks();
            if (selectedTracks.size() == 1) {
                break;  // Proceed only if exactly one track is selected
            }
            try {
                Thread.sleep(500);  // Check every half second if a track is selected
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }




}
