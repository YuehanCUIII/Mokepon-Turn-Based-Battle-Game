package au.edu.unimelb.swen.oop.mokepon;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

// Displays a resource value as a coloured progress bar
public class ResourceBar extends StackPane  {

    private final ProgressBar progressBar;
    private final Label valueLabel;
    private final boolean showText;

    public ResourceBar(String colour, boolean showText) {

        this.showText = showText;

        setPrefSize(260, 26);

        progressBar = new ProgressBar(1.0);
        progressBar.setPrefSize(260, 26);
        progressBar.setStyle("-fx-accent: " + colour + ";");

        valueLabel = new Label();
        valueLabel.setFont(Font.font("Monospaced", FontWeight.BOLD, 14));
        valueLabel.setMouseTransparent(true);
        valueLabel.setVisible(showText);

        setAlignment(Pos.CENTER);
        getChildren().addAll(progressBar, valueLabel);

    }

    public void updateBar(int currentValue, int maximumValue) {

        double progress = calculateProgress(currentValue, maximumValue);

        progressBar.setProgress(progress);

        if (showText) {
            valueLabel.setText(currentValue + " / " + maximumValue);
        }

    }

    private double calculateProgress(int currentValue, int maximumValue) {

        if (currentValue <= 0 || maximumValue <= 0) {
            return 0.0;
        }

        double progress = (double) currentValue / maximumValue;

        return Math.max(0.03, progress);

    }

}
