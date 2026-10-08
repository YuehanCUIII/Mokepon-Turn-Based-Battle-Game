package au.edu.unimelb.swen.oop.mokepon;

// Displays the player's Mokepon, resource values, and available skills.
public final class PlayerPanel extends CombatantPanel {

    private static final int PANEL_WIDTH = 520;
    private static final int PANEL_HEIGHT = 480;

    private static final double PORTRAIT_X = 20;
    private static final double PORTRAIT_Y = 90;
    private static final double RESOURCE_BAR_X = 35;

    private static final double ACTION_PANEL_X = 325;
    private static final double ACTION_PANEL_Y = 95;

    private final ActionPanel actionPanel;

    public PlayerPanel(Battle battle) {
        super(battle.getPlayer(), PANEL_WIDTH, PANEL_HEIGHT,
            PORTRAIT_X, PORTRAIT_Y, RESOURCE_BAR_X, true);

        actionPanel = new ActionPanel(battle);
        actionPanel.relocate(ACTION_PANEL_X, ACTION_PANEL_Y);

        getChildren().add(actionPanel);

        refreshPlayerControls();

    }

    // Refreshes the player's resources and available skill buttons.
    public void refreshPlayerControls() {
        refreshCombatantDisplay();
        actionPanel.refreshButtons();
    }

    public ActionPanel getActionPanel() {
        return actionPanel;
    }
}