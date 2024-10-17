package comp1110.ass2;

import comp1110.ass2.gui.*;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import comp1110.ass2.Abilities;
public class GameTemplate extends Application {

	GameGUI gui;
	Game game;
	boolean abc =false;
	Player[] players;

	int count = 0;


	@Override
	public void start(Stage stage) throws Exception {
		Player classInstance = new Player(5,9);
		gui = new GameGUI(); // Initialize GUI
		Scene scene = new Scene(gui, GameGUI.WINDOW_WIDTH, GameGUI.WINDOW_HEIGHT);

		// Setting up the callback for when the game starts


		// Callback for re-rolling dice
/**
 * Sets the action to be taken when the game starts.
 *
 * @param np   the number of players (should be between 1 and 4)
 * @param isAI a boolean indicating if the game involves AI players
 */
		gui.setOnStartGame((np, isAI) -> {
			// Validate the number of players
			if (np < 1 || np > 4) { // Assuming a maximum of 4 players
				gui.setMessage("Invalid number of players. Please select between 1 and 4.");
				return; // Exit the setup if the number of players is invalid
			}

			// Initialize the game with the number of players
			game = new Game(np);
//			gui.showState();
			gui.setGame(game);
			gui.setMessage("Start new game with " + np + " players");


			// Set available tiles for the game
			gui.setAvailableTiles(List.of("R2", "R3", "R4", "R5", "B2", "B3", "B4L", "B4R",
					"B5", "P2", "P3", "P4", "P5", "G2", "G3", "G4L",
					"G4R", "G5", "Y2", "Y3", "Y4L", "Y4R", "Y5", "S1X", "S1O"));

			// Initialize the GUI with the current dice colors
			gui.setAvailableDice(Arrays.stream(game.getRolledDiceColors())
					.map(Colour::toString)
					.collect(Collectors.toList()));

			// Set available actions for the player
			gui.setAvailableActions(List.of("Reroll", "Give up", "Next Round","Roll","Fill Ability","Use Red Ability","Use Yellow Ability","Use Green Ability","Use Purple Ability","Use Blue Ability"));
			for (int playerIndex = 0; playerIndex < np; playerIndex++) {
				Ability_Track playerTrack = game.getPlayerAbilityTrack(playerIndex);

				// Initialize the track for each color
				for (Colour colour : List.of(Colour.RED, Colour.BLUE, Colour.PURPLE, Colour.GREEN, Colour.YELLOW)) {
					// Ensure the track is initialized properly
					playerTrack.initializeTrack();

					// Get the initial values for the ability track for each color
					int nMarked = playerTrack.getMarked(colour);
					int nBonusAvailable = playerTrack.getBonusAvailable(colour);
					int nAbilityAvailable = playerTrack.getAbilityAvailable(colour);
					int nBonusToNext = playerTrack.getBonusToNext(colour);
					int nAbilityToNext = playerTrack.getAbilityToNext(colour);

					// Update the GUI with the initial track info for each player and color
					gui.setTrackInfo(playerIndex, colour.toString(),
							nMarked, nBonusAvailable, nAbilityAvailable,
							nBonusToNext, nAbilityToNext);
				}
			}

		});

		// Callback for confirming tile placement
		/**
		 * Handles the event when a tile is placed on the game board. This method updates the game state
		 * and GUI by displaying a message, updating the building view for the current player,
		 * switching to the next player, and checking if the game should end based on the placed tile.
		 *
		 * @author Vrushabh Dhoke
		 */
		gui.setOnTilePlaced((p) -> {
			// Display a message indicating which tile has been placed
			gui.setMessage("Tile placed: " + p);
//			classInstance.checkCoatOfArms(gui);
			// Get the current player's index
			int currentPlayer = game.getCurrentPlayer();
			int currentPlayerScore = game.getPlayerScore(currentPlayer);
			gui.setScore(currentPlayer, currentPlayerScore);
			// Update the building view for the current player
			gui.updateBuildingView(currentPlayer, p);
			int currentPlayerIndex = game.getCurrentPlayer();  // Get current player from game logic




			// Move to the next player in the game
//			game.nextPlayer();

			// Update the GUI to reflect the next player's state
//			gui.showState();
//			int nextPlayer = game.getCurrentPlayer();




		});


		gui.setOnDiceSelectionChanged((i) -> {
			gui.setMessage("dice selection: " + gui.getSelectedDice());

		});

		gui.setOnTrackSelectionChanged((i) -> {
			//gui.setMessage("track selection: " + gui.getSelectedTracks());
			// Add a debug message to confirm the event triggers
			System.out.println("Track selection changed: " + i);
//			updateTrackSelection();
//			gui.clearTrackSelection();
//
////			 Update the ability track when the track is selected
//			List<Integer> selectedTracks = gui.getSelectedTracks();
//			for (int trackIndex : selectedTracks) {
//				Colour selectedColour = null;
//				switch (trackIndex) {
//					case 0:
//						selectedColour = Colour.RED;
//						break;
//					case 1:
//						selectedColour = Colour.BLUE;
//						break;
//					case 2:
//						selectedColour = Colour.PURPLE;
//						break;
//					case 3:
//						selectedColour = Colour.GREEN;
//						break;
//					case 4:
//						selectedColour = Colour.YELLOW;
//						break;
//				}
//				System.out.println(selectedColour);
//				if (selectedColour != null) {
//					// Update the ability track GUI for the selected color and current player
//					int currentPlayer = gui.getSelectedPlayer();
//
//					game.getPlayerAbilityTrack(currentPlayer).updateTrackOnDiceSelection(selectedColour);
//					Ability_Track playerTrack = game.getPlayerAbilityTrack(currentPlayer);
//
//					int nMarked = playerTrack.getMarked(selectedColour);
//					int nBonusAvailable = playerTrack.getBonusAvailable(selectedColour);
//					int nAbilityAvailable = playerTrack.getAbilityAvailable(selectedColour);
//					int nBonusToNext = playerTrack.getBonusToNext(selectedColour);
//					int nAbilityToNext = playerTrack.getAbilityToNext(selectedColour);
//					playerTrack.displayTrackInfo(selectedColour);
//					// Call the setTrackInfo method to update the GUI
//					gui.setTrackInfo(currentPlayer, selectedColour.toString(),
//							nMarked, nBonusAvailable, nAbilityAvailable,
//							nBonusToNext, nAbilityToNext);
//					gui.clearTrackSelection();
//
//					//gui.updateTrackInGUI(currentPlayer, selectedColour);
//
//				}
//			}
		});

		/**
		 * Handles game actions triggered by the GUI. Specifically, it listens for the "Reroll" action,
		 * and if the game is active, it rolls the dice and updates the available dice and message in the GUI.
		 *
		 * @author Vrushabh Dhoke
		 */
		gui.setOnGameAction((action) -> {
			// Check if the game is active and handle different actions
			if (game != null) {
				if (action.equals("Reroll")) {

					// Handle reroll logic as before
					if (game.canReroll()) {
						abc = true;
						Colour[] rolledDice = game.rollDice();
						gui.setAvailableDice(Arrays.stream(rolledDice)
								.map(Colour::toString)
								.collect(Collectors.toList()));
						gui.setMessage("Dice re-rolled: " + Arrays.toString(rolledDice));
						game.incrementRerollCounter();
					} else {
						gui.setMessage("No more rerolls allowed. You've used your two chances.");
					}
				} else if (action.equals("Next Round")) {
					// Handle "Next Round" button click
					game.nextPlayer();
					game.initializeDice();
					gui.showState();
					gui.setMessage("Please reroll the dice");


					gui.enableConfirmButton();
					// Move to the next player in the game



					// Get the current player and update the GUI to reflect the new player's state


				} else if (action.equals("Fill Ability")) {
					// Handle "Fill Ability" button click
					/**
					 *the implementation of fill ability in gui
					 * The following code will read the input from selectors and
					 * check and update the colour of the input
					 * also it controls parts of the pass turns ability
					 * and determine when should the game ask the players to
					 * start the next round
					 * @author Jingyu
					 */
					// Get the selected tracks from the GUI
					List<Integer> selectedTracks = gui.getSelectedTracks();

					// Iterate over selected tracks and update the ability track accordingly
					for (int trackIndex : selectedTracks) {
						Colour selectedColour = null;

						// Map trackIndex to the correct colour
						switch (trackIndex) {
							case 0:
								selectedColour = Colour.RED;
								break;
							case 1:
								selectedColour = Colour.BLUE;
								break;
							case 2:
								selectedColour = Colour.PURPLE;
								break;
							case 3:
								selectedColour = Colour.GREEN;
								break;
							case 4:
								selectedColour = Colour.YELLOW;
								break;
						}
						List<Colour> canSelected= game.canSelectedDice();
						// If a valid colour was selected, update the ability track
						if (selectedColour != null) {
							// Get the current player
							int currentPlayer = gui.getSelectedPlayer();
							if(canSelected.contains(selectedColour)) {
								// Update the ability track for the current player and selected colour
								game.getPlayerAbilityTrack(currentPlayer).updateTrackOnDiceSelection(selectedColour);

								// Get the player's updated ability track
								Ability_Track playerTrack = game.getPlayerAbilityTrack(currentPlayer);

								// Retrieve and display track info
								int nMarked = playerTrack.getMarked(selectedColour);
								int nBonusAvailable = playerTrack.getBonusAvailable(selectedColour);
								int nAbilityAvailable = playerTrack.getAbilityAvailable(selectedColour);
								int nBonusToNext = playerTrack.getBonusToNext(selectedColour);

								int nAbilityToNext = playerTrack.getAbilityToNext(selectedColour);

								// Display the track information
								playerTrack.displayTrackInfo(selectedColour);

								// Update the GUI to reflect the changes
								gui.setTrackInfo(currentPlayer, selectedColour.toString(),
										nMarked, nBonusAvailable, nAbilityAvailable,
										nBonusToNext, nAbilityToNext);
								if (count<game.getNumPlayers()-2) {
									count +=1;

									game.nextPlayer();
									int nextPlayer = game.getCurrentPlayer();
									gui.setMessage("Player " + (nextPlayer + 1) + " Select Dice to fill your ability track.");

									gui.showState();
								}else{
									count =0;
									game.nextPlayer();
									gui.showState();

									gui.setMessage("Select Next Round");
								}
							}else{
								gui.setMessage("Cannot selected");
							}
							// Clear the track selection after processing
							gui.clearTrackSelection();
						}
					}
				}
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



	private void updateTrackSelection() {
		List<Integer> selectedTracks = gui.getSelectedTracks();  // Get the selected tracks

		for (int trackIndex : selectedTracks) {
			Colour selectedColour = null;

			// Determine the selected color based on track index
			switch (trackIndex) {
				case 0:
					selectedColour = Colour.RED;
					break;
				case 1:
					selectedColour = Colour.BLUE;
					break;
				case 2:
					selectedColour = Colour.PURPLE;
					break;
				case 3:
					selectedColour = Colour.GREEN;
					break;
				case 4:
					selectedColour = Colour.YELLOW;
					break;
			}

			System.out.println("Selected Colour: " + selectedColour);  // Debug to confirm the correct color is selected

			if (selectedColour != null) {
				// Update the ability track GUI for the selected color and current player
				int currentPlayer = gui.getSelectedPlayer();

				// Update the game logic with the selected track
				game.getPlayerAbilityTrack(currentPlayer).updateTrackOnDiceSelection(selectedColour);
				Ability_Track playerTrack = game.getPlayerAbilityTrack(currentPlayer);

				// Fetch the updated information
				int nMarked = playerTrack.getMarked(selectedColour);
				int nBonusAvailable = playerTrack.getBonusAvailable(selectedColour);
				int nAbilityAvailable = playerTrack.getAbilityAvailable(selectedColour);
				int nBonusToNext = playerTrack.getBonusToNext(selectedColour);
				int nAbilityToNext = playerTrack.getAbilityToNext(selectedColour);

				// Update the GUI with the new track info
				gui.setTrackInfo(currentPlayer, selectedColour.toString(),
						nMarked, nBonusAvailable, nAbilityAvailable,
						nBonusToNext, nAbilityToNext);

				// Clear track selection after updating
				gui.clearTrackSelection();
			}
		}
	}




}