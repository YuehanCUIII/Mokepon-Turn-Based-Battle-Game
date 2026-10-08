package au.edu.unimelb.swen.oop.mokepon;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.effect.Blend;
import javafx.scene.effect.BlendMode;
import javafx.scene.effect.ColorInput;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.nio.file.Path;

// Defines the shared layout, resource bars, and display behavior
// for player and enemy battle panels.
public abstract class CombatantPanel extends Pane {

    private static final int PORTRAIT_SIZE = 256;
    private static final int HP_BAR_Y = 370;
    private static final int ENERGY_BAR_Y = 405;

    private final Combatant combatant;

    private final int panelWidth;
    private final int panelHeight;

    private final ImageView scrollImage;
    private final ResourceBar hpBar;
    private final ResourceBar energyBar;

    protected CombatantPanel(Combatant combatant, int panelWidth,
        int panelHeight, double portraitX, double portraitY,
        double resourceBarX, boolean showResourceValues) {

        this.combatant = combatant;
        this.panelWidth = panelWidth;
        this.panelHeight = panelHeight;

        setPrefSize(panelWidth, panelHeight);

        Mokepon mokepon = combatant.getMokepon();

        scrollImage = createScrollBackground();

        Label nameLabel = createNameLabel(mokepon);

        ImageView portrait = createMokeponPortrait(mokepon, portraitX, portraitY);

        hpBar = new ResourceBar("limegreen", showResourceValues);
        hpBar.relocate(resourceBarX, HP_BAR_Y);

        energyBar = new ResourceBar("royalblue", showResourceValues);
        energyBar.relocate(resourceBarX, ENERGY_BAR_Y);

        getChildren().addAll(scrollImage, nameLabel,
            portrait, hpBar, energyBar);

        // Refresh the displayed HP, energy, and fainted state.
        refreshCombatantDisplay();

    }

    private ImageView createScrollBackground() {

        Image image = new Image(Path.of(
            "assets/scroll.png").toUri().toString());

        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(panelWidth);
        imageView.setFitHeight(panelHeight);
        imageView.setPreserveRatio(false);

        return imageView;

    }

    private Label createNameLabel(Mokepon mokepon) {

        Label nameLabel = new Label(mokepon.getName());

        nameLabel.setFont(loadPanelFont(28));

        nameLabel.setTextFill(Color.BLACK);
        nameLabel.setMouseTransparent(true);
        nameLabel.setPrefWidth(panelWidth);
        nameLabel.setAlignment(Pos.CENTER);
        nameLabel.relocate(0, 45);

        return nameLabel;

    }

    private ImageView createMokeponPortrait(Mokepon mokepon,
        double portraitX, double portraitY) {

        Image image = new Image(Path.of(
            mokepon.getImagePath()).toUri().toString());

        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(PORTRAIT_SIZE);
        imageView.setFitHeight(PORTRAIT_SIZE);
        imageView.setPreserveRatio(true);
        imageView.relocate(portraitX, portraitY);

        return imageView;

    }

    public final void refreshCombatantDisplay() {

        hpBar.updateBar(combatant.getCurrentHp(),
            combatant.getDisplayMaxHp());

        energyBar.updateBar(combatant.getCurrentEnergy(),
            combatant.getDisplayMaxEnergy());

        updateFaintedOverlay(combatant.isFainted());

    }

    public final void updateFaintedOverlay(boolean fainted) {

        if (!fainted) {
            scrollImage.setEffect(null);
            return;
        }

        ColorInput redOverlay = new ColorInput(0, 0, panelWidth,
            panelHeight, Color.rgb(180, 30, 30, 0.35));

        Blend blend = new Blend();

        blend.setMode(BlendMode.SRC_ATOP);
        blend.setTopInput(redOverlay);

        scrollImage.setEffect(blend);

    }

    private Font loadPanelFont(double size) {

        Font font = Font.loadFont(Path.of(
            "assets/GrenzeGotisch-Black.ttf").toUri().
                toString(), size);

        if (font == null) {
            return Font.font(size);
        }
        return font;
    }

    protected final Combatant getDisplayedCombatant() {
        return combatant;
    }

}