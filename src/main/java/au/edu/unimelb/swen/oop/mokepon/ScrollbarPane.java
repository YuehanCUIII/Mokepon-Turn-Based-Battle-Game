package au.edu.unimelb.swen.oop.mokepon;

import javafx.application.Platform;
import javafx.geometry.Orientation;
import javafx.scene.Node;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;

// Applies the custom transparent appearance to a ScrollPane and its
// vertical scroll bar for the Mokepon selection list.
public final class ScrollbarPane {

    private ScrollbarPane() {
    }

    public static void applyScrollbar(ScrollPane scrollPane) {

        scrollPane.setStyle("-fx-background-color: transparent;"
            + "-fx-background: transparent;" + "-fx-padding: 0;");

        // Apply the style immediately if the ScrollPane is already in a scene.
        if (scrollPane.getScene() != null) {
            scheduleStyling(scrollPane);
        }

        scrollPane.sceneProperty().addListener((observable,
            oldScene, newScene) -> {
                if (newScene != null) {
                    scheduleStyling(scrollPane);
                }
            });

    }

    // Wait for JavaFX to create and lay out the ScrollPane's viewport and
    // scrollbar, then make the viewport transparent and style the vertical bar.
    private static void scheduleStyling(ScrollPane scrollPane) {

        Platform.runLater(() -> {
            scrollPane.applyCss();
            scrollPane.layout();

            setStyle(scrollPane.lookup(".viewport"),
                    "-fx-background-color: transparent;");

            for (Node node : scrollPane.lookupAll(".scroll-bar")) {
                if (node instanceof ScrollBar bar
                        && bar.getOrientation() == Orientation.VERTICAL) {
                    styleVerticalBar(bar);
                }
            }
        });

    }

    private static void styleVerticalBar(ScrollBar bar) {

        bar.setStyle("-fx-background-color: transparent;" + "-fx-pref-width: 14px;"
            + "-fx-padding: 0;");

        setStyle(bar.lookup(".track"), "-fx-background-color: transparent;"
            + "-fx-border-color: transparent;");

        setStyle(bar.lookup(".thumb"),
            "-fx-background-color: rgba(211,211,211,0.65);"
                + "-fx-background-insets: 0 2 0 2;" + "-fx-background-radius: 10px;");

        String buttonStyle = "-fx-background-color: transparent;"
            + "-fx-padding: 3px;";

        setStyle(bar.lookup(".increment-button"), buttonStyle);
        setStyle(bar.lookup(".decrement-button"), buttonStyle);

        String arrowStyle = "-fx-background-color: rgba(211,211,211,0.65);";

        setStyle(bar.lookup(".increment-arrow"), arrowStyle);
        setStyle(bar.lookup(".decrement-arrow"), arrowStyle);

    }

    private static void setStyle(Node node, String style) {

        if (node != null) {
            node.setStyle(style);
        }

    }

}

