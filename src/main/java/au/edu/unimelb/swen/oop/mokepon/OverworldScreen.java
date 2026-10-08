package au.edu.unimelb.swen.oop.mokepon;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.Blend;
import javafx.scene.effect.BlendMode;
import javafx.scene.effect.ColorInput;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.control.Separator;

import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;


import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;

// Displays the overworld map, player statistics, movement controls,
// status messages, and encounter dialogs.
public final class OverworldScreen extends Pane {

    private static final int SCREEN_WIDTH = 1280;
    private static final int SCREEN_HEIGHT = 768;

    private static final int TILE_SIZE = 32;
    private static final int MAP_PIXEL_SIZE =
        MapData.MAP_SIZE * TILE_SIZE;

    private final Overworld overworld;
    private final MapData mapData;
    private final PathCollection pathCollection;
    private final PlayerGameState playerGameState;

    private final Runnable startBattleAction;
    private final Runnable returnMainMenuAction;
    private final Runnable quitAction;

    private final GridPane mapGrid;
    private final Label statusLabel;
    private final Label fightCountValue;

    private final Map<ItemType, Label> inventoryQuantityLabels;

    private final Map<Direction, Button> movementButtons;

    private final ModalOverlay modalOverlay;

    public OverworldScreen(Overworld overworld, MapData mapData,
        PathCollection pathCollection, PlayerGameState playerGameState,
            Runnable startBattleAction, Runnable returnMainMenuAction,
                Runnable quitAction, ModalOverlay modalOverlay) {

        this.overworld = overworld;
        this.mapData = mapData;
        this.pathCollection = pathCollection;
        this.playerGameState = playerGameState;
        this.startBattleAction = startBattleAction;
        this.returnMainMenuAction = returnMainMenuAction;
        this.quitAction = quitAction;

        inventoryQuantityLabels = new EnumMap<>(ItemType.class);

        movementButtons = new EnumMap<>(Direction.class);

        setPrefSize(SCREEN_WIDTH, SCREEN_HEIGHT);

        setFocusTraversable(true);

        mapGrid = new GridPane();
        mapGrid.setPrefSize(MAP_PIXEL_SIZE, MAP_PIXEL_SIZE);
        mapGrid.relocate(300, 40);

        Pane statisticsScroll = createStatisticsScroll();
        statisticsScroll.relocate(990, 35);

        VBox movementControls = createMovementControls();
        movementControls.relocate(1038, 600);

        statusLabel = new Label("");
        statusLabel.setFont(Font.font("SansSerif", 18));
        statusLabel.setPrefSize(455, 33);
        statusLabel.setAlignment(Pos.CENTER);
        statusLabel.setStyle(
            "-fx-background-color: white;" + "-fx-border-color: black;"
                + "-fx-border-width: 2;" + "-fx-padding: 0 12 0 12;");
        statusLabel.relocate(370, 693);

        fightCountValue = (Label) statisticsScroll.
            getProperties().get("fightCountValue");

        this.modalOverlay = modalOverlay;

        getChildren().addAll(mapGrid, statisticsScroll, movementControls,
            statusLabel);

        addEventFilter(KeyEvent.KEY_PRESSED, this::handleOverworldKey);

        // Display the initial map, statistics, inventory,
        // and movement controls.
        refreshOverworldDisplay();

    }

    private Pane createStatisticsScroll() {

        final double scrollWidth = 250;
        final double scrollHeight = 300;

        Pane statisticsPane = new Pane();

        statisticsPane.setPrefSize(scrollWidth, scrollHeight);

        Image scrollImage = new Image(Path.of(
            "assets/scroll.png").toUri().toString());

        ImageView scrollView = new ImageView(scrollImage);

        scrollView.setFitWidth(scrollWidth);
        scrollView.setFitHeight(scrollHeight);
        scrollView.setPreserveRatio(false);

        Mokepon selectedMokepon = playerGameState.getSelectedMokepon();

        GridPane statisticsGrid = new GridPane();

        statisticsGrid.setHgap(20);
        statisticsGrid.setVgap(2);
        statisticsGrid.relocate(40, 40);

        int row = 0;
        Label mokeponValue
            = createStatisticLabel(selectedMokepon.getName());

        statisticsGrid.addRow(row++,
            createStatisticLabel("Mokepon:"), mokeponValue);

        addStatisticRow(statisticsGrid, row++, "HP:",
            selectedMokepon.getMaxHp());
        addStatisticRow(statisticsGrid, row++, "Energy:",
            selectedMokepon.getMaxEnergy());
        addStatisticRow(statisticsGrid, row++, "Strength:",
            selectedMokepon.getStrength());
        addStatisticRow(statisticsGrid, row++, "Accuracy:",
            selectedMokepon.getAccuracy());
        addStatisticRow(statisticsGrid, row++, "Defence:",
            selectedMokepon.getDefence());
        addStatisticRow(statisticsGrid, row++, "Dodge:",
            selectedMokepon.getDodge());

        Label fightsValue = createStatisticValue();

        statisticsGrid.addRow(row++, createStatisticLabel("Fights:"), fightsValue);

        Separator separator = new Separator();

        separator.setPrefWidth(165);

        statisticsGrid.add(separator, 0, row++, 2, 1);

        Label inventoryHeading = new Label("Inventory");

        inventoryHeading.setFont(Font.font("SansSerif", 13));

        statisticsGrid.add(inventoryHeading, 0, row++,
            2, 1);

        for (ItemType itemType : ItemType.values()) {
            Label itemLabel = createStatisticLabel(itemType.getItemName() + ":");
            Label quantityLabel = createStatisticValue();

            inventoryQuantityLabels.put(itemType, quantityLabel);

            statisticsGrid.addRow(row++, itemLabel, quantityLabel);
        }

        statisticsPane.getProperties().put("fightCountValue", fightsValue);

        statisticsPane.getChildren().addAll(scrollView, statisticsGrid);

        return statisticsPane;

    }


    private void addStatisticRow(GridPane grid, int row, String name, int value) {

        Label nameLabel = createStatisticLabel(name);
        Label valueLabel = createStatisticValue();
        valueLabel.setText(String.valueOf(value));
        grid.addRow(row, nameLabel, valueLabel);

    }

    private VBox createMovementControls() {

        GridPane buttonGrid = new GridPane();
        buttonGrid.setHgap(8);
        buttonGrid.setVgap(8);
        buttonGrid.setAlignment(Pos.CENTER);

        Button upButton = createMovementButton(Direction.UP);
        Button downButton = createMovementButton(Direction.DOWN);
        Button leftButton = createMovementButton(Direction.LEFT);
        Button rightButton = createMovementButton(Direction.RIGHT);

        buttonGrid.add(upButton, 1, 0);
        buttonGrid.add(leftButton, 0, 1);
        buttonGrid.add(downButton, 1, 1);
        buttonGrid.add(rightButton, 2, 1);

        VBox controls = new VBox(buttonGrid);

        controls.setAlignment(Pos.CENTER);

        return controls;

    }

    private Button createMovementButton(Direction direction) {

        ImageView imageView =
            createMapImage(pathCollection.getMovementButtonImagePath(direction));

        Button button = new Button();
        button.setGraphic(imageView);
        button.setMinSize(56, 56);
        button.setMaxSize(56, 56);

        button.setStyle("-fx-background-color: rgba(211, 211, 211, 0.50);"
                        + "-fx-background-radius: 34;"
                        + "-fx-border-radius: 34;"
                        + "-fx-padding: 0;");

        button.setOnAction(event -> attemptPlayerMovement(direction));

        movementButtons.put(direction, button);

        return button;

    }

    private void handleOverworldKey(KeyEvent event) {

        // Prevent arrow-key movement while a modal dialog is open.
        if (modalOverlay.isVisible()) {
            return;
        }

        Direction direction = null;

        if (event.getCode() == KeyCode.UP) {
            direction = Direction.UP;
        } else if (event.getCode() == KeyCode.DOWN) {
            direction = Direction.DOWN;
        } else if (event.getCode() == KeyCode.LEFT) {
            direction = Direction.LEFT;
        } else if (event.getCode() == KeyCode.RIGHT) {
            direction = Direction.RIGHT;
        }

        if (direction != null) {
            attemptPlayerMovement(direction);
            event.consume();
        }

    }

    private void attemptPlayerMovement(Direction direction) {

        // Prevent movement while a modal dialog is open.
        if (modalOverlay.isVisible()) {
            return;
        }

        if (!overworld.canMove(direction)) {
            return;
        }

        MoveResult moveResult = overworld.movePlayer(direction);

        // Clear the previous message after a successful move.
        statusLabel.setText("");

        refreshOverworldDisplay();

        processMovementResult(moveResult);

        if (moveResult == MoveResult.MOVED
            || moveResult == MoveResult.ITEM_COLLECTED) {
            requestFocus();
        }

    }
    // Update the interface after the player collects an item, encounters
    // a Mokepon, or reaches the exit.
    private void processMovementResult(MoveResult moveResult) {

        if (moveResult == MoveResult.ITEM_COLLECTED) {
            ItemType collectedItem = overworld.getLastCollectedItem();

            statusLabel.setText("You picked up a "
                + collectedItem.getItemName() + "!");

        } else if (moveResult == MoveResult.ENCOUNTERED) {
            showEncounterDialog();
        } else if (moveResult == MoveResult.EXIT_REACHED) {
            showCompletedGameDialog();
        }

    }

    private void showEncounterDialog() {

        Mokepon enemy = overworld.getCurrentEnemy();
        TerrainType terrain = overworld.getEncounterTerrain();
        String terrainMessage = createTerrainMessage(playerGameState.getSelectedMokepon(),
            enemy, terrain);

        modalOverlay.showTwoButtonDialog(
            "Encountered a " + enemy.getName(), terrainMessage,
                "Fight!", startBattleAction,
                    "Run Away!", this::runAwayFromEncounter);

    }

    private String createTerrainMessage(Mokepon player, Mokepon enemy,
        TerrainType terrain) {

        StringBuilder message = new StringBuilder();

        appendTerrainMessage(message, player.getType(),
            terrain, "Your mokepon");

        appendTerrainMessage(message, enemy.getType(),
            terrain, "Your enemy");

        return message.toString();

    }

    // Determine whether the Mokepon type has an advantage, disadvantage,
    // or neutral relationship with the terrain, then append the appropriate
    // message when the relationship is not neutral.
    private void appendTerrainMessage(StringBuilder message, MokeponType type,
        TerrainType terrain, String subject) {

        int relationship = findTerrainRelationship(type, terrain);

        if (relationship == 0) {
            return;
        }
        if (!message.isEmpty()) {
            message.append(System.lineSeparator());
        }
        if (relationship > 0) {
            message.append(subject).append(
                " will be at an advantage here!");
        } else {
            message.append(subject).append(
                " will be at a disadvantage here!");
        }
    }

    private int findTerrainRelationship(MokeponType type, TerrainType terrain) {
        if ((type == MokeponType.LIGHTNING
                && terrain == TerrainType.GRASS)
                || (type == MokeponType.WATER
                && terrain == TerrainType.WATER)
                || (type == MokeponType.FIRE
                && terrain == TerrainType.FOREST)
                || (type == MokeponType.ICE
                && terrain == TerrainType.ROCKS)) {

            return 1;
        }

        if ((type == MokeponType.LIGHTNING
                && terrain == TerrainType.FOREST)
                || (type == MokeponType.WATER
                && terrain == TerrainType.ROCKS)
                || (type == MokeponType.FIRE
                && terrain == TerrainType.WATER)
                || (type == MokeponType.ICE
                && terrain == TerrainType.GRASS)) {

            return -1;
        }

        return 0;

    }

    private void runAwayFromEncounter() {

        overworld.runAwayFromEncounter();

        statusLabel.setText("");

        refreshOverworldDisplay();

        requestFocus();

    }

    private void showCompletedGameDialog() {

        modalOverlay.showTwoButtonDialog("You finished the game! You won "
            + playerGameState.getFightCount() + " fights!",
                "", "Return to Main Menu", returnMainMenuAction,
                    "Quit", quitAction);
    }

    public void showBattleVictoryMessage(String enemyName) {

        statusLabel.setText("You beat the enemy " + enemyName + "!");

    }

    public void refreshOverworldDisplay() {

        mapGrid.getChildren().clear();

        drawTerrainTiles();
        drawExit();
        drawMarkers();
        drawMysteryBoxes();
        drawPlayer();

        refreshStatistics();
        refreshMovementButtons();

    }

    private void refreshStatistics() {

        fightCountValue.setText(String.valueOf(playerGameState.getFightCount()));

        Inventory inventory = playerGameState.getInventory();

        for (ItemType itemType : ItemType.values()) {
            Label quantityLabel = inventoryQuantityLabels.get(itemType);
            quantityLabel.setText(String.valueOf(inventory.getQuantity(itemType)));
        }

    }

    private void refreshMovementButtons() {

        for (Direction direction : Direction.values()) {
            Button button = movementButtons.get(direction);
            button.setDisable(!overworld.canMove(direction));
        }

    }

    private void drawTerrainTiles() {

        for (int row = 0; row < MapData.MAP_SIZE; row++) {

            for (int column = 0; column < MapData.MAP_SIZE; column++) {

                Position position = new Position(column, row);

                TerrainType terrain = mapData.getTerrainAt(position);

                String imagePath = pathCollection.getTerrainImagePath(terrain);

                mapGrid.add(createMapImage(imagePath), column, row);
            }
        }

    }

    private void drawExit() {

        Position exitPosition = mapData.getExitPosition();
        ImageView exitView = createExitImage(
            pathCollection.getExitImagePath(),
            pathCollection.getExitColour());

        mapGrid.add(exitView, exitPosition.getX(),
            exitPosition.getY());
    }

    private void drawMarkers() {

        for (MapObject<MarkerType> marker : overworld.getMarkers()) {
            Position position = marker.getPosition();

            MarkerType markerType = marker.getType();

            ImageView markerView = createTintedMapImage(
                pathCollection.getMarkerImagePath(markerType),
                    pathCollection.getMarkerColour(markerType));

            mapGrid.add(markerView, position.getX(), position.getY());

        }

    }

    private void drawMysteryBoxes() {

        for (MapObject<ItemType> mysteryBox : overworld.getMysteryBoxes()) {

            Position position = mysteryBox.getPosition();

            ImageView mysteryBoxView =
                    createMapImage(pathCollection.getMysteryBoxImagePath());

            mapGrid.add(mysteryBoxView, position.getX(), position.getY());
        }

    }

    private void drawPlayer() {

        Position playerPosition = overworld.getPlayerPosition();

        ImageView playerView = createMapImage(pathCollection.getPlayerImagePath());

        mapGrid.add(playerView, playerPosition.getX(), playerPosition.getY());
    }

    private ImageView createMapImage(String imagePath) {

        Image image = new Image(Path.of(imagePath).toUri().toString());
        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(TILE_SIZE);
        imageView.setFitHeight(TILE_SIZE);
        imageView.setPreserveRatio(false);

        return imageView;

    }

    private ImageView createExitImage(String imagePath, String colour) {

        Image originalImage = new Image(
            Path.of(imagePath).toUri().toString());

        int width = (int) originalImage.getWidth();
        int height = (int) originalImage.getHeight();

        WritableImage tintedImage = new WritableImage(width, height);
        PixelReader reader = originalImage.getPixelReader();
        PixelWriter writer = tintedImage.getPixelWriter();
        Color tintColour = Color.web(colour);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color originalColour = reader.getColor(x, y);

                double alpha = originalColour.getOpacity();

                if (alpha == 0) {
                    writer.setColor(x, y, Color.TRANSPARENT);
                    continue;
                }

                Color resultColour = Color.color(
                        originalColour.getRed() * tintColour.getRed(),
                        originalColour.getGreen() * tintColour.getGreen(),
                        originalColour.getBlue() * tintColour.getBlue(),
                        alpha);

                writer.setColor(x, y, resultColour);

            }

        }

        ImageView imageView = new ImageView(tintedImage);
        imageView.setFitWidth(TILE_SIZE);
        imageView.setFitHeight(TILE_SIZE);
        imageView.setPreserveRatio(false);

        return imageView;

    }

    private ImageView createTintedMapImage(String imagePath, String colour) {

        ImageView imageView = createMapImage(imagePath);

        ColorInput colourInput = new ColorInput(0, 0,
            TILE_SIZE, TILE_SIZE, Color.web(colour));

        Blend colourBlend = new Blend();

        colourBlend.setMode(BlendMode.SRC_ATOP);

        colourBlend.setTopInput(colourInput);

        imageView.setEffect(colourBlend);

        return imageView;

    }


    private Label createStatisticLabel(String text) {

        Label label = new Label(text);

        label.setFont(Font.font("SansSerif", 13));

        return label;

    }

    private Label createStatisticValue() {

        Label label = new Label();

        label.setFont(Font.font("Monospaced", 13));

        return label;

    }

}