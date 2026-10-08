package au.edu.unimelb.swen.oop.mokepon;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;

// Displays the player's battle items and their current quantities.
public final class ItemPanel extends VBox {

    private static final double BUTTON_WIDTH = 45;
    private static final double BUTTON_HEIGHT = 82;
    private static final double ITEM_IMAGE_SIZE = 25;

    private final Battle battle;

    private final Map<ItemType, Button> itemButtons;
    private final Map<ItemType, Label> quantityLabels;

    private final HBox itemButtonContainer;

    public ItemPanel(Battle battle, PathCollection pathCollection) {

        this.battle = battle;

        itemButtons = new EnumMap<>(ItemType.class);
        quantityLabels = new EnumMap<>(ItemType.class);

        setAlignment(Pos.CENTER);

        itemButtonContainer = new HBox(3);
        itemButtonContainer.setAlignment(Pos.CENTER);

        getChildren().add(itemButtonContainer);
        createItemButtons(pathCollection);

        refreshItemButtons();

    }

    private void createItemButtons(PathCollection pathCollection) {

        for (ItemType itemType : ItemType.values()) {

            String imagePath = pathCollection.getItemImagePath(itemType);

            Image image = new Image(Path.of(imagePath).toUri().toString());
            ImageView imageView = new ImageView(image);

            imageView.setFitWidth(ITEM_IMAGE_SIZE);
            imageView.setFitHeight(ITEM_IMAGE_SIZE);
            imageView.setTranslateX(10);
            imageView.setPreserveRatio(true);

            Label quantityLabel = new Label();

            quantityLabel.setFont(loadItemFont(24));
            quantityLabel.setTextFill(Color.BLACK);
            quantityLabel.setMinWidth(BUTTON_WIDTH);
            quantityLabel.setMaxWidth(BUTTON_WIDTH);
            quantityLabel.setAlignment(Pos.CENTER);

            VBox buttonContent = new VBox(4, imageView, quantityLabel);

            buttonContent.setAlignment(Pos.CENTER_LEFT);

            Button button = new Button();

            button.setGraphic(buttonContent);
            button.setPrefSize(BUTTON_WIDTH, BUTTON_HEIGHT);

            button.setOnAction(event -> useSelectedItem(itemType));

            button.setOnMousePressed(event ->
                applyItemButtonStyle(button, 0.75));

            button.setOnMouseReleased(event -> refreshItemButtons());

            itemButtons.put(itemType, button);
            quantityLabels.put(itemType, quantityLabel);
            itemButtonContainer.getChildren().add(button);

        }
    }

    private void useSelectedItem(ItemType itemType) {

        Button selectedButton = itemButtons.get(itemType);

        if (selectedButton.isDisabled()) {
            return;
        }

        battle.useItem(itemType);

    }

    public void refreshItemButtons() {

        Inventory inventory = battle.getInventory();

        boolean battleEnded = battle.getResult() != BattleResult.IN_PROGRESS;

        for (ItemType itemType : ItemType.values()) {

            Button button = itemButtons.get(itemType);
            Label quantityLabel = quantityLabels.get(itemType);

            int quantity = inventory.getQuantity(itemType);
            quantityLabel.setText(String.valueOf(quantity));

            boolean disabled = (battleEnded || quantity <= 0);
            button.setDisable(disabled);

            if (disabled) {
                applyItemButtonStyle(button, 0.45);
            } else {
                applyItemButtonStyle(button, 1.0);
            }
        }

    }

    private void applyItemButtonStyle(Button button, double opacity) {

        button.setStyle("-fx-background-color: rgba(211, 211, 211, 0.50);"
            + "-fx-background-radius: 35;" + "-fx-text-fill: black;"
                + "-fx-opacity: " + opacity + ";");

    }

    private Font loadItemFont(double size) {

        Font font = Font.loadFont(
            Path.of("assets/GrenzeGotisch-Black.ttf").toUri().toString(), size);

        if (font == null) {
            return Font.font(size);
        }

        return font;

    }

}