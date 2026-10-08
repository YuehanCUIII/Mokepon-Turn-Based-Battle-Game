package au.edu.unimelb.swen.oop.mokepon;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.scene.layout.HBox;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// Displays the Mokepon selection interface
// and selected Mokepon details.
public final class MokeponSelectScreen extends Pane {

    private static final int SCREEN_WIDTH = 1280;
    private static final int SCREEN_HEIGHT = 768;
    private static final double LIST_WIDTH = 340;
    private static final double LIST_HEIGHT = 580;

    // Handles a Mokepon confirmed by the player.
    public interface ChooseHandler {

        void choose(Mokepon mokepon);

    }

    private final List<Mokepon> mokepons;
    private final PathCollection pathCollection;
    private final ChooseHandler chooseHandler;

    private Mokepon selectedMokepon;

    public MokeponSelectScreen(List<Mokepon> mokepons,
        PathCollection pathCollection, ChooseHandler chooseHandler) {

        this.mokepons = List.copyOf(mokepons);
        this.pathCollection = pathCollection;
        this.chooseHandler = chooseHandler;

        setPrefSize(SCREEN_WIDTH, SCREEN_HEIGHT);

        createSelectionScreen();

    }
    // Creates the heading, Mokepon list, portrait, values,
    // and confirmation button displayed on the selection screen
    private void createSelectionScreen() {

        Label heading = makeOutlinedSelectionLabel(
            "Choose your Mokepon", 34);
        heading.relocate(73, 35);

        Circle portraitBackground = new Circle(160);
        portraitBackground.setCenterX(800);
        portraitBackground.setCenterY(200);
        portraitBackground.setFill(
            Color.rgb(211, 211, 211, 0.60));

        portraitBackground.setStroke(Color.BLACK);
        portraitBackground.setStrokeWidth(2);

        ImageView portrait = new ImageView();
        portrait.setFitWidth(256);
        portrait.setFitHeight(256);
        portrait.setPreserveRatio(true);
        portrait.relocate(672, 72);

        Label nameLabel = makeOutlinedSelectionLabel(
            "Select a Mokepon", 30);
        nameLabel.setAlignment(Pos.CENTER);

        ImageView typeIcon = new ImageView();
        typeIcon.setFitWidth(32);
        typeIcon.setFitHeight(32);
        typeIcon.setPreserveRatio(true);

        HBox nameHeading = new HBox(8, nameLabel, typeIcon);
        nameHeading.setAlignment(Pos.CENTER);
        nameHeading.setPrefWidth(400);
        nameHeading.relocate(620, 380);

        Image scrollImageFile = new Image(Path.of(
            "assets/scroll.png").toUri().toString());

        ImageView statisticsBackground
            = new ImageView(scrollImageFile);

        statisticsBackground.setFitWidth(400);
        statisticsBackground.setFitHeight(260);
        statisticsBackground.setPreserveRatio(false);
        statisticsBackground.relocate(600, 445);

        GridPane statisticsGrid = new GridPane();
        statisticsGrid.relocate(640, 482);
        statisticsGrid.setVgap(7);

        ColumnConstraints nameColumn = new ColumnConstraints(75);
        ColumnConstraints valueColumn = new ColumnConstraints(255);

        statisticsGrid.getColumnConstraints().addAll(nameColumn,
            valueColumn);

        Label hpValue = new Label();
        Label energyValue = new Label();
        Label strengthValue = new Label();
        Label accuracyValue = new Label();
        Label defenceValue = new Label();
        Label dodgeValue = new Label();
        Label skillsValue = new Label();
        Label typeValue = new Label();

        statisticsGrid.addRow(0, makeStatisticHeading("HP:"), hpValue);
        statisticsGrid.addRow(1, makeStatisticHeading("Energy:"), energyValue);
        statisticsGrid.addRow(2, makeStatisticHeading("Strength:"), strengthValue);
        statisticsGrid.addRow(3, makeStatisticHeading("Accuracy:"), accuracyValue);
        statisticsGrid.addRow(4, makeStatisticHeading("Defence:"), defenceValue);
        statisticsGrid.addRow(5, makeStatisticHeading("Dodge:"), dodgeValue);
        statisticsGrid.addRow(6, makeStatisticHeading("Skills:"), skillsValue);

        Label typeHeading = makeStatisticHeading("Type:");
        statisticsGrid.addRow(7, typeHeading, typeValue);
        GridPane.setMargin(typeHeading, new Insets(10, 0, 0, 0));
        GridPane.setMargin(typeValue, new Insets(10, 0, 0, 0));

        applyStatisticValueFont(hpValue);
        applyStatisticValueFont(energyValue);
        applyStatisticValueFont(strengthValue);
        applyStatisticValueFont(accuracyValue);
        applyStatisticValueFont(defenceValue);
        applyStatisticValueFont(dodgeValue);
        applyStatisticValueFont(skillsValue);
        applyStatisticValueFont(typeValue);

        Button chooseButton = new Button("Choose\nMokepon");

        chooseButton.setFont(loadSelectionFont(24));
        chooseButton.setTextFill(Color.BLACK);
        chooseButton.setPrefSize(160, 160);
        chooseButton.setAlignment(Pos.CENTER);
        chooseButton.setTextAlignment(TextAlignment.CENTER);
        chooseButton.relocate(1050, 490);

        // Keep the button fully visible but disabled until a Mokepon is selected.
        chooseButton.setDisable(true);
        chooseButton.setOpacity(1.0);

        // Changes the button appearance when pressed or released
        // and sets its starting appearance.
        chooseButton.pressedProperty().addListener(
            (observable,
                oldValue, newValue)
                    -> restyleChooseButton(chooseButton));

        // Sends the selected Mokepon to GameView,
        // when the player confirms their choice
        restyleChooseButton(chooseButton);
        chooseButton.setOnAction(event -> {
            if (selectedMokepon != null) {
                chooseHandler.choose(selectedMokepon);
            }});

        VBox mokeponList = new VBox(10);
        mokeponList.setPadding(new Insets(10));
        mokeponList.setAlignment(Pos.TOP_CENTER);

        ScrollPane selectionScrollPane = new ScrollPane(mokeponList);
        ScrollbarPane.applyScrollbar(selectionScrollPane);
        selectionScrollPane.setPrefSize(LIST_WIDTH, LIST_HEIGHT);
        selectionScrollPane.relocate(45, 88);

        selectionScrollPane.setFitToWidth(true);
        selectionScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        selectionScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        selectionScrollPane.setStyle("-fx-background-color: transparent;"
            + "-fx-background: transparent;");

        List<Button> mokeponButtons = new ArrayList<>();

        for (Mokepon mokepon : mokepons) {
            Button mokeponButton = new Button(mokepon.getName());

            mokeponButton.setFont(loadSelectionFont(20));
            mokeponButton.setPrefSize(255, 40);
            mokeponButton.setMaxWidth(300);

            applyMokeponChoiceStyle(mokeponButton, false);

            // Update the selection screen with the chosen Mokepon's image, type,
            // statistics, skills, button style, and confirmation availability.
            mokeponButton.setOnAction(event -> {
                selectedMokepon = mokepon;

                for (Button button : mokeponButtons) {
                    applyMokeponChoiceStyle(button, button == mokeponButton);
                }

                Image selectedImage
                    = new Image(Path.of(mokepon.getImagePath()).toUri().toString());

                portrait.setImage(selectedImage);
                nameLabel.setText(mokepon.getName());
                typeValue.setText(mokepon.getType().name());

                if (mokepon.getType() == MokeponType.NORMAL) {
                    typeIcon.setImage(null);
                } else {
                    String typeImagePath =
                        pathCollection.getTypeImagePath(mokepon.getType());

                    typeIcon.setImage(
                        new Image(Path.of(typeImagePath).toUri().toString()));
                }

                hpValue.setText(String.valueOf(mokepon.getMaxHp()));
                energyValue.setText(String.valueOf(mokepon.getMaxEnergy()));
                strengthValue.setText(String.valueOf(mokepon.getStrength()));
                accuracyValue.setText(String.valueOf(mokepon.getAccuracy()));
                defenceValue.setText(String.valueOf(mokepon.getDefence()));
                dodgeValue.setText(String.valueOf(mokepon.getDodge()));
                skillsValue.setText(String.join(", ", mokepon.getSkills()));

                chooseButton.setDisable(false);

                restyleChooseButton(chooseButton);
            });

            mokeponButtons.add(mokeponButton);
            mokeponList.getChildren().add(mokeponButton);

        }

        getChildren().addAll(heading, selectionScrollPane, portraitBackground,
            portrait, nameHeading, statisticsBackground, statisticsGrid,
                chooseButton);


    }

    private Label makeOutlinedSelectionLabel(String text, double size) {

        Label label = new Label(text);

        label.setFont(loadSelectionFont(size));
        label.setTextFill(Color.BLACK);

        DropShadow whiteOutline = new DropShadow();
        whiteOutline.setColor(Color.WHITE);
        whiteOutline.setRadius(2);
        whiteOutline.setSpread(1);
        whiteOutline.setOffsetX(0);
        whiteOutline.setOffsetY(0);

        label.setEffect(whiteOutline);

        return label;

    }

    private Label makeStatisticHeading(String text) {

        Label label = new Label(text);

        label.setFont(Font.font(Font.getDefault().getFamily(),
            FontWeight.BOLD, 13));

        label.setTextFill(Color.BLACK);

        return label;

    }

    private void applyStatisticValueFont(Label label) {

        label.setFont(Font.font("Monospaced", 13));

        label.setTextFill(Color.BLACK);
    }

    private void applyMokeponChoiceStyle(
        Button button, boolean selected) {

        double opacity;

        if (selected) {
            opacity = 0.75;
        } else {
            opacity = 0.50;
        }

        Color backgroundColour =
            Color.rgb(211, 211, 211, opacity);

        BackgroundFill fill = new BackgroundFill(backgroundColour,
            new CornerRadii(24), Insets.EMPTY);

        button.setBackground(new Background(fill));

        button.setTextFill(Color.BLACK);

    }

    private void restyleChooseButton(Button button) {

        double opacity;

        if (button.isDisabled()) {
            opacity = 0.20;
        } else if (button.isPressed()) {
            opacity = 0.75;
        } else {
            opacity = 0.50;
        }

        Color backgroundColour =
            Color.rgb(211, 211, 211, opacity);

        BackgroundFill fill = new BackgroundFill(backgroundColour,
            new CornerRadii(20), Insets.EMPTY);

        button.setBackground(new Background(fill));

        button.setTextFill(Color.BLACK);

    }

    private Font loadSelectionFont(double size) {

        Font font = Font.loadFont(Path.of(
            "assets/GrenzeGotisch-Black.ttf").toUri().toString(), size);

        if (font == null) {
            return Font.font(size);
        }

        return font;

    }

}
