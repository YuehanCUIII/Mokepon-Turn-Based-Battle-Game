package au.edu.unimelb.swen.oop.mokepon;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Displays the player's available skills and allows the player
// to select an action during battle.
public final class ActionPanel extends VBox {

    private static final double BUTTON_WIDTH = 150;
    private static final double BUTTON_HEIGHT = 52;

    private final Battle battle;


    // Stores the action buttons in the same order as the player's skills.
    private final List<Button> skillButtons;

    // Creates the action panel for the current battle and configures
    // its skill buttons.
    public ActionPanel(Battle battle) {
        this.battle = battle;
        skillButtons = new ArrayList<>();

        setSpacing(10);
        setAlignment(Pos.TOP_CENTER);

        Label heading = new Label("Actions");
        heading.setFont(loadActionFont(24));
        heading.setStyle("-fx-text-fill: black;");
        getChildren().add(heading);

        // Creates one action button for each of the player's skills
        createSkillButtons();

        // update the button based on the battle state
        // and player's current energy
        refreshButtons();
    }

    // Creates and displays one action button for each player skill.
    private void createSkillButtons() {
        List<Skill> skills = battle.getPlayerSkills();

        for (int index = 0; index < skills.size(); index++) {
            Skill skill = skills.get(index);
            Button button = new Button(skill.getName()
                    + " [" + skill.getEnergyCost() + "]");

            button.setFont(loadActionFont(18));
            button.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);

            int skillIndex = index;

            button.setOnAction(event -> useSkill(skillIndex));

            button.setOnMousePressed(event ->
                    setButtonStyle(button, 0.75));

            button.setOnMouseReleased(event -> refreshButtons());

            skillButtons.add(button);
            getChildren().add(button);
        }
    }

    // Performs an available player skill if its button is enabled.
    public void useSkill(int skillIndex) {
        if (skillIndex < 0 || skillIndex >= skillButtons.size()) {
            return;
        }

        Button button = skillButtons.get(skillIndex);

        if (button.isDisabled()) {
            // This battle may end or the player does
            // not have enough energy.
            return;
        }
        battle.usePlayerSkill(skillIndex);
    }

    // updates each skill button based on the battle state
    // and the player's available energy
    public void refreshButtons() {
        List<Skill> skills = battle.getPlayerSkills();

        for (int index = 0; index < skillButtons.size(); index++) {
            Button button = skillButtons.get(index);
            Skill skill = skills.get(index);

            boolean battleEnded = battle.getResult() != BattleResult.IN_PROGRESS;
            boolean enoughEnergy = skill.canUseEffect(battle.getPlayer());
            boolean disabled = (battleEnded || !enoughEnergy);

            button.setDisable(disabled);

            if (disabled) {
                setButtonStyle(button, 0.20);

            } else {
                setButtonStyle(button, 0.50);
            }
        }
    }

    // Applies the required color, opacity, and rounded style to a skill button
    private void setButtonStyle(Button button, double opacity) {
        button.setStyle("-fx-background-color: rgba(211, 211, 211, " + opacity + ");"
                        + "-fx-background-radius: 24;" + "-fx-text-fill: black;"
                        + "-fx-opacity: 1.0;");
    }


    private Font loadActionFont(double size) {
        Font font = Font.loadFont(
            Path.of("assets/GrenzeGotisch-Black.ttf").toUri().toString(),
            size);

        if (font == null) {
            return Font.font(size);
        }
        return font;
    }

}
