package au.edu.unimelb.swen.oop.mokepon;

import javafx.application.Application;
import javafx.stage.Stage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import javafx.application.Platform;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        try {
            Properties properties = loadPropertiesFromArgument();

            // Load and initialize the shared GameData instance.
            GameDataLoader.load(properties);

            GameWindow gameWindow = new GameWindow();

            GameView gameView = new GameView();

            gameWindow.setGameContent(gameView);
            gameWindow.show();

        } catch (Exception exception) {
            String filePath = "data file";

            if (!getParameters().getRaw().isEmpty()) {
                String argument = getParameters().getRaw().getFirst();

                if (argument.startsWith("data=")) {
                    filePath = argument.substring("data=".length());
                }
            }
            System.out.println("Error loading " + filePath);
            Platform.exit();
        }
    }

        private Properties loadPropertiesFromArgument() throws IOException {
            String argument = getParameters().getRaw().getFirst();

            if (!argument.startsWith("data=")) {
                throw new IllegalArgumentException(
                    "Missing expected argument in the form data=relativeFilePath");
            }

            Properties properties = new Properties();

            Path dataPath = Path.of(argument.substring("data=".length()));

            try (var reader = Files.newBufferedReader(dataPath)) {
                properties.load(reader);
            }

            // Remove leading and trailing whitespace from all property values.
            properties.replaceAll((key, value) -> ((String) value).strip());

            return properties;
    }

    static void main(String[] args) {
        launch(args);
    }
}
