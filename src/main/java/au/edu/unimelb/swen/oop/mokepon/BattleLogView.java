package au.edu.unimelb.swen.oop.mokepon;

import javafx.scene.control.TextArea;
import javafx.scene.text.Font;

// Displays the battle history
public class BattleLogView extends TextArea {
        // Creates and configures the battle log display
        public BattleLogView() {
            setEditable(false);
            setWrapText(false);
            setFont(Font.font("Monospaced", 14));
            setPrefSize(650, 205);
            setMinSize(650, 205);
            setMaxSize(650, 205);
        }

        // Displays the latest battle log and scrolls to the bottom
        public void updateLog(String battleLog) {
            setText(battleLog);
            positionCaret(battleLog.length());
        }
}
