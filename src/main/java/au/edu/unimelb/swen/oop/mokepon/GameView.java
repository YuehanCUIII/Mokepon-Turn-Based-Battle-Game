package au.edu.unimelb.swen.oop.mokepon;

import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;

import java.nio.file.Path;

// Manages the game screens, menu actions, and current game state.
public final class GameView extends BorderPane {

    private static final int SCREEN_WIDTH = 1280;
    private static final int SCREEN_HEIGHT = 768;

    private final GameData gameData;
    private final StackPane screenContainer;

    private final MenuItem runAwayMenuItem;
    private final MenuItem mainMenuItem;
    private final MenuItem exitMenuItem;

    private ScreenState screenState;

    private PlayerGameState playerGameState;

    private Overworld overworld;
    private OverworldScreen overworldScreen;

    private Battle battle;
    private BattleScreen battleScreen;

    private final BorderPane applicationLayout;
    private final ModalOverlay modalOverlay;

    public GameView() {

        gameData = GameData.getInstance();

        screenContainer = new StackPane();

        runAwayMenuItem = new MenuItem("Run away");
        mainMenuItem = new MenuItem("Main menu");
        exitMenuItem = new MenuItem("Exit");

        applicationLayout = new BorderPane();
        modalOverlay = new ModalOverlay(SCREEN_WIDTH, SCREEN_HEIGHT);

        buildApplicationMenu();
        prepareScreenContainer();
        showMokeponSelectScreen();

    }

    private void buildApplicationMenu() {

        runAwayMenuItem.setAccelerator(
            new KeyCodeCombination(KeyCode.R, KeyCombination.CONTROL_DOWN));

        mainMenuItem.setAccelerator(
            new KeyCodeCombination(KeyCode.B, KeyCombination.CONTROL_DOWN));

        exitMenuItem.setAccelerator(
            new KeyCodeCombination(KeyCode.F4, KeyCombination.ALT_DOWN));

        runAwayMenuItem.setOnAction(event -> leaveCurrentBattle());

        mainMenuItem.setOnAction(event -> showMokeponSelectScreen());

        exitMenuItem.setOnAction(event -> Platform.exit());

        Menu gameMenu = new Menu("Game");

        gameMenu.getItems().addAll(runAwayMenuItem, mainMenuItem, exitMenuItem);

        MenuBar menuBar = new MenuBar(gameMenu);

        applicationLayout.setTop(menuBar);

    }

    public void showMokeponSelectScreen() {

        screenState = ScreenState.MOKEPON_SELECT;

        playerGameState = null;

        overworld = null;
        overworldScreen = null;

        battle = null;
        battleScreen = null;

        MokeponSelectScreen selectScreen = new MokeponSelectScreen(
            gameData.getMokepons(), gameData.getPathCollection(),
                selectedMokepon -> {this.beginNewGame(selectedMokepon);});

        replaceDisplayedScreen(selectScreen);

        updateMenuAvailability();

    }

    private void beginNewGame(Mokepon selectedMokepon) {

        playerGameState = new PlayerGameState(selectedMokepon);

        EnemySelector enemySelector = new EnemySelector(gameData.getMokepons());

        overworld = new Overworld(gameData.getMapData(),
            playerGameState, enemySelector);

        showOverworldScreen();

    }

    private void showOverworldScreen() {

        screenState = ScreenState.OVERWORLD;

        battle = null;
        battleScreen = null;

        overworldScreen = new OverworldScreen(
                overworld,
                gameData.getMapData(),
                gameData.getPathCollection(),
                playerGameState,
                () -> this.showBattleScreen(),
                () -> this.showMokeponSelectScreen(),
                () -> Platform.exit(),
                modalOverlay);

        replaceDisplayedScreen(overworldScreen);

        updateMenuAvailability();

        OverworldScreen screenToFocus = overworldScreen;
        Platform.runLater(() -> screenToFocus.requestFocus());

    }

    private void showBattleScreen() {

        Mokepon currentEnemy = overworld.getCurrentEnemy();

        TerrainType encounterTerrain = overworld.getEncounterTerrain();

        battle = new Battle(playerGameState, currentEnemy, encounterTerrain);

        battleScreen = new BattleScreen(
                battle,
                gameData.getPathCollection(),
                () -> this.finishWonBattle(),
                () -> this.showMokeponSelectScreen(),
                () -> Platform.exit(),
                modalOverlay);

        battle.addObserver(() -> updateMenuAvailability());

        screenState = ScreenState.BATTLE;

        replaceDisplayedScreen(battleScreen);

        updateMenuAvailability();

        BattleScreen screenToFocus = battleScreen;
        Platform.runLater(() -> screenToFocus.requestFocus());

    }

    // Complete a won encounter, return to the overworld,
    // and show the victory message.
    private void finishWonBattle() {

        String defeatedEnemyName = overworld.getCurrentEnemy().getName();

        overworld.completeEncounterVictory();

        showOverworldScreen();

        overworldScreen.showBattleVictoryMessage(
                defeatedEnemyName);

    }

    private void leaveCurrentBattle() {
        if (screenState != ScreenState.BATTLE) {
            return;
        }

        if (battle == null
            || battle.getResult() != BattleResult.IN_PROGRESS) {
            return;
        }

        overworld.runAwayFromEncounter();
        showOverworldScreen();

    }
    private void replaceDisplayedScreen(Node screen) {

        modalOverlay.concealModal();
        StackPane background = makeGameBackground();

        background.getChildren().add(screen);

        screenContainer.getChildren().setAll(background);

    }

    // Enable Run away only during battle, and disable Main menu
    // while the Mokepon selection screen is displayed.
    private void updateMenuAvailability() {

        boolean selectingMokepon = (screenState == ScreenState.MOKEPON_SELECT);

        boolean canRunAway = (screenState == ScreenState.BATTLE
            && battle != null && battle.getResult() == BattleResult.IN_PROGRESS);

        runAwayMenuItem.setDisable(!canRunAway);

        mainMenuItem.setDisable(selectingMokepon);

    }

    private StackPane makeGameBackground() {

        Image backgroundImage = new Image(Path.of("assets/bg.png").toUri().toString());

        ImageView backgroundView = new ImageView(backgroundImage);

        backgroundView.setFitWidth(SCREEN_WIDTH);

        backgroundView.setFitHeight(SCREEN_HEIGHT);

        backgroundView.setPreserveRatio(false);

        return new StackPane(backgroundView);
    }

    private void prepareScreenContainer() {

        screenContainer.setMinSize(SCREEN_WIDTH, SCREEN_HEIGHT);
        screenContainer.setPrefSize(SCREEN_WIDTH, SCREEN_HEIGHT);
        screenContainer.setMaxSize(SCREEN_WIDTH, SCREEN_HEIGHT);

        StackPane contentArea = new StackPane(screenContainer, modalOverlay);

        applicationLayout.setCenter(contentArea);

        setCenter(applicationLayout);

    }

    public ScreenState getScreenState() {
        return screenState;
    }

    public PlayerGameState getPlayerGameState() {
        return playerGameState;
    }

}
