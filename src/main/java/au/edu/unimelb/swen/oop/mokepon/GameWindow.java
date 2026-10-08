package au.edu.unimelb.swen.oop.mokepon;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

// Creates the fixed-size game window with an initial empty scene
public class GameWindow extends Stage {

    public GameWindow() {

        setTitle("Mokepon");
        setResizable(false);
        setScene(new Scene(new Pane(), 1280, 768, Color.LIGHTGREY));

    }

    public void setGameContent(Parent content) {

        getScene().setRoot(content);
        sizeToScene();

    }

}

