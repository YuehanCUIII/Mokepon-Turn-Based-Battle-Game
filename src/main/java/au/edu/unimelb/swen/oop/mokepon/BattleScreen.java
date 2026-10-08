package au.edu.unimelb.swen.oop.mokepon;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;

// Displays the battle interface, handles keyboard skill selection
// and presents the appropriate battle outcome dialog.
public final class BattleScreen extends Pane
    implements BattleObserver{

    private static final int SCREEN_WIDTH = 1280;
    private static final int SCREEN_HEIGHT = 768;

    private final Battle battle;

    private final PlayerPanel playerPanel;
    private final EnemyPanel enemyPanel;
    private final BattleLogView battleLogView;
    private final ItemPanel itemPanel;
    private final ModalOverlay modalOverlay;

    private final Runnable winAction;
    private final Runnable mainMenuAction;
    private final Runnable quitAction;

    private boolean resultDialogDisplayed;
    private boolean playerStateRestored;

    public BattleScreen(Battle battle, PathCollection pathCollection,
                        Runnable winAction, Runnable mainMenuAction,
                        Runnable quitAction, ModalOverlay modalOverlay) {

        this.battle = battle;
        this.winAction = winAction;
        this.mainMenuAction = mainMenuAction;
        this.quitAction = quitAction;

        resultDialogDisplayed = false;

        setPrefSize(SCREEN_WIDTH, SCREEN_HEIGHT);
        setFocusTraversable(true);

        playerPanel = new PlayerPanel(battle);
        playerPanel.relocate(50, 248);

        enemyPanel = new EnemyPanel(battle);
        enemyPanel.relocate(870, 32);

        battleLogView = new BattleLogView();
        battleLogView.relocate(580, 520);

        itemPanel = new ItemPanel(battle, pathCollection);
        itemPanel.relocate(200, 165);

        this.modalOverlay = modalOverlay;


        getChildren().addAll(playerPanel, enemyPanel,
            itemPanel, battleLogView);

        battle.addObserver(this);

        // Listen for key presses used to select battle skills.
        addEventFilter(KeyEvent.KEY_PRESSED, this::handleBattleKey);

        // Display the initial battle state.
        refreshBattleScreen();

    }

    @Override
    public void onBattleStateChanged() {
        refreshBattleScreen();
    }

    private void handleBattleKey(KeyEvent event) {
        if (battle.getResult() != BattleResult.IN_PROGRESS) {
            return;
        }

        KeyCode key = event.getCode();

        if (key == KeyCode.DIGIT1 || key == KeyCode.NUMPAD1) {
            playerPanel.getActionPanel().useSkill(0);
            event.consume();
            return;
        }

        if (key == KeyCode.DIGIT2 || key == KeyCode.NUMPAD2) {
            playerPanel.getActionPanel().useSkill(1);
            event.consume();
            return;
        }

        if (key == KeyCode.DIGIT3 || key == KeyCode.NUMPAD3) {
            playerPanel.getActionPanel().useSkill(2);
            event.consume();
            return;
        }

        if (key == KeyCode.DIGIT4 || key == KeyCode.NUMPAD4) {
            playerPanel.getActionPanel().useSkill(3);
            event.consume();
        }
    }

    public void refreshBattleScreen() {


        playerPanel.refreshPlayerControls();
        playerPanel.updateFaintedOverlay(
            battle.getResult() == BattleResult.PLAYER_LOSE);

        enemyPanel.refreshCombatantDisplay();
        itemPanel.refreshItemButtons();
        battleLogView.updateLog(battle.getBattleLog());

        // Check whether the player's base state need
        // to be restored.
        restorePlayerAfterDisplayUpdate();

        presentBattleOutcome();
    }

    private void presentBattleOutcome() {
        if (resultDialogDisplayed) {
            return;
        }

        if (battle.getResult() == BattleResult.PLAYER_WIN) {
            resultDialogDisplayed = true;

            modalOverlay.showSingleButtonDialog("You Win", "",
                "Back to it!", winAction);

            return;
        }

        if (battle.getResult() == BattleResult.PLAYER_LOSE) {
            resultDialogDisplayed = true;

            modalOverlay.showTwoButtonDialog("Game Over", "",
                "Return to Main Menu", mainMenuAction,
                "Quit", quitAction);
        }
    }

    // Restore the player's base state once after the battle has ended.
    private void restorePlayerAfterDisplayUpdate() {
        if (playerStateRestored) {
            // Player's state has already been restored.
            return;
        }

        if (battle.getResult() == BattleResult.IN_PROGRESS) {
            // The battle has not ended.
            return;
        }

        battle.restorePlayerAfterBattle();
        playerStateRestored = true;
    }

    public Battle getBattle() {
        return battle;
    }
}