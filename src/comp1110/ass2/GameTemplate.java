package comp1110.ass2;

import comp1110.ass2.gui.*;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GameTemplate extends Application {

	GameGUI gui;
	Game game; // Declare the Game object globally

	@Override
	public void start(Stage stage) throws Exception {
		gui = new GameGUI(); // Initialize GUI
		Scene scene = new Scene(gui, GameGUI.WINDOW_WIDTH, GameGUI.WINDOW_HEIGHT);

		// Setting up the callback for when the game starts


		// Callback for re-rolling dice
		gui.setOnStartGame((np, isAI) -> {
			game = new Game(np);
			gui.setGame(game);// Initialize the game with the number of players
			gui.setMessage("Start new game with " + np + " players");
//			gui.setGame(game);
			gui.setAvailableTiles(List.of("R2", "R3", "R4", "R5", "B2", "B3", "B4L", "B4R", "B5", "P2", "P3", "P4", "P5", "G2", "G3", "G4L", "G4R", "G5", "Y2", "Y3", "Y4L", "Y4R", "Y5", "S1X", "S1O"));
			// Initialize the GUI with the current dice colors
			gui.setAvailableDice(Arrays.stream(game.getRolledDiceColors()).map(Colour::toString).collect(Collectors.toList()));
			gui.setAvailableActions(List.of("Reroll", "Give up"));
		});
		// Callback for confirming tile placement
		gui.setOnTilePlaced((p) -> {
			gui.setMessage("Tile placed: " + p);

			// Get the current player
			int currentPlayer = game.getCurrentPlayer();

			// Update the building view for the current player
			gui.updateBuildingView(currentPlayer, p);

			// Move to the next player
			game.nextPlayer();

			// Update the GUI to show the next player's state
			gui.showState();

			if (p.getTileName().equals("R5"))
				gui.endGame(new int[4]);
		});

		gui.setOnDiceSelectionChanged((i) -> {
			gui.setMessage("dice selection: " + gui.getSelectedDice());
		});

		gui.setOnTrackSelectionChanged((i) -> {
			gui.setMessage("track selection: " + gui.getSelectedTracks());
		});

		gui.setOnGameAction((action) -> {
			if (game != null && action.equals("Reroll")) {
				Colour[] rolledDice = game.rollDice();
				gui.setAvailableDice(Arrays.stream(rolledDice).map(Colour::toString).collect(Collectors.toList()));
				gui.setMessage("Dice re-rolled: " + Arrays.toString(rolledDice));
			}
		});

		gui.setOnConfirm((s) -> {
//			if (game != null) {
//				int currentPlayer = game.getCurrentPlayer();
//				String selectedTile = gui.getSelectedTile();
//				int x = gui.getSelectedX();
//				int y = gui.getSelectedY();
//				int rotation = gui.getSelectedRotation();
//
//				System.out.println("Confirm clicked - Tile: " + selectedTile + ", X: " + x + ", Y: " + y + ", Rotation: " + rotation);
//
//				if (selectedTile != null && x != -1 && y != -1) {
//					boolean canPlaceTile = game.canSelectTile(selectedTile);
//					System.out.println("Can place tile: " + canPlaceTile);
//
//					if (canPlaceTile) {
//						boolean tilePlaced = game.placeTile(selectedTile, x, y, rotation);
//						System.out.println("Tile placed: " + tilePlaced);
//
//						if (tilePlaced) {
//							gui.setFacadeSquare(currentPlayer, x, y, gui.getTileColour(selectedTile).toString(), true);
//							gui.setMessage("Tile " + selectedTile + " placed successfully at (" + x + ", " + y + ") with rotation " + rotation);
//							gui.clearTileSelection();
//							gui.updatePlayerBoard(currentPlayer);
//							game.nextPlayer();
//						} else {
//							gui.setMessage("Failed to place tile " + selectedTile + " at (" + x + ", " + y + ")");
//						}
//					} else {
//						gui.setMessage("Tile " + selectedTile + " cannot be placed.");
//					}
//				} else {
//					gui.setMessage("No tile selected or no coordinates chosen.");
//				}
//			}
		});

		gui.setOnPass((s) -> {
			gui.setMessage("pass: " + s);
		});

		// Start the application:
		stage.setScene(scene);
		stage.setTitle("Copenhagen Roll & Write");
		stage.show();
	}

}