package au.edu.unimelb.swen.oop.mokepon;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.scene.layout.Region;

import java.nio.file.Path;

// Displays reusable one-button and two-button modal dialogs over the
// current game screen with the required dark background overlay.
public final class ModalOverlay extends StackPane {

    private final Label titleLabel;
    private final Label messageLabel;

    private final Button primaryButton;
    private final Button secondaryButton;

    private final HBox buttonContainer;

    public ModalOverlay(double screenWidth, double screenHeight) {

        setPrefSize(screenWidth, screenHeight);
        setPickOnBounds(true);

        Rectangle darkBackground = new Rectangle(screenWidth, screenHeight);

        darkBackground.setFill(Color.rgb(0, 0, 0, 0.45));

        VBox messageBox = new VBox(38);

        messageBox.setMinSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        messageBox.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        messageBox.setAlignment(Pos.CENTER);

        messageBox.setStyle("-fx-background-color: white;" + "-fx-border-width: 3;"
            + "-fx-border-color: black;" + "-fx-padding: 22;");

        titleLabel = new Label();
        titleLabel.setFont(loadModalFont(32));
        titleLabel.setTextFill(Color.BLACK);
        titleLabel.setWrapText(true);
        titleLabel.setTextAlignment(TextAlignment.CENTER);

        messageLabel = new Label();
        messageLabel.setFont(Font.font(14));
        messageLabel.setTextFill(Color.BLACK);
        messageLabel.setWrapText(true);
        messageLabel.setTextAlignment(TextAlignment.CENTER);

        // Create the reusable primary button used for Fight!, Return to Main Menu,
        // or Back to it!, and the secondary button used for Run Away! or Quit.
        primaryButton = createModalButton();
        secondaryButton = createModalButton();

        buttonContainer = new HBox(20, primaryButton, secondaryButton);
        buttonContainer.setAlignment(Pos.CENTER);
        buttonContainer.setTranslateY(9);

        messageBox.getChildren().addAll(titleLabel, messageLabel, buttonContainer);

        getChildren().addAll(darkBackground, messageBox);

        // Keep the modal hidden until a dialog is requested.
        concealModal();

    }

    public void showSingleButtonDialog(String title, String message,
        String buttonText, Runnable buttonAction) {

        prepareDialog(title, message);

        primaryButton.setText(buttonText);

        primaryButton.setOnAction(event -> {
            concealModal();buttonAction.run();});

        secondaryButton.setVisible(false);
        secondaryButton.setManaged(false);

        displayPreparedDialog();

    }

    public void showTwoButtonDialog(String title, String message,
        String primaryButtonText, Runnable primaryAction,
            String secondaryButtonText, Runnable secondaryAction) {

        prepareDialog(title, message);

        primaryButton.setText(primaryButtonText);

        primaryButton.setOnAction(event -> {
            concealModal();primaryAction.run();});

        secondaryButton.setText(secondaryButtonText);

        secondaryButton.setOnAction(event -> {
            concealModal();secondaryAction.run();});

        secondaryButton.setManaged(true);
        secondaryButton.setVisible(true);

        displayPreparedDialog();

    }

    // Set the dialog title and display the message only when it contains text.
    private void prepareDialog(String title, String message) {

        titleLabel.setText(title);
        messageLabel.setText(message);

        boolean hasMessage = message != null && !message.isBlank();

        messageLabel.setManaged(hasMessage);
        messageLabel.setVisible(hasMessage);

    }

    private void displayPreparedDialog() {

        setManaged(true);
        setVisible(true);

        primaryButton.requestFocus();

    }

    public void concealModal() {

        setVisible(false);
        setManaged(false);

    }

    private Button createModalButton() {

        Button button = new Button();

        button.setFont(Font.font(15));
        button.setStyle("-fx-background-color: " + "rgba(211, 211, 211, 0.75);"
            + "-fx-background-radius: 20;" + "-fx-text-fill: black;"
                + "-fx-padding: 10 24 10 24;");

        return button;

    }

    private Font loadModalFont(double size) {

        Font font = Font.loadFont(Path.of(
            "assets/GrenzeGotisch-Black.ttf").toUri().toString(), size);

        if (font == null) {
            return Font.font(size);
        }

        return font;

    }

}