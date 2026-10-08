package au.edu.unimelb.swen.oop.mokepon;

// Displays the enemy's name, values and fainted effect in a battle
public final class EnemyPanel extends CombatantPanel {

    private static final int PANEL_WIDTH = 360;
    private static final int PANEL_HEIGHT = 480;

    private static final double PORTRAIT_X = 52;
    private static final double PORTRAIT_Y = 85;
    private static final double RESOURCE_BAR_X = 50;

    public EnemyPanel(Battle battle) {

        super(battle.getEnemy(), PANEL_WIDTH, PANEL_HEIGHT,
            PORTRAIT_X, PORTRAIT_Y, RESOURCE_BAR_X, false);

    }

}