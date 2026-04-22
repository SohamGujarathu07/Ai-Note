package aiproject.utilities;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.scene.control.Label;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Snackbar {
    public static void disp(Stage stage, String message) {
        Label ai_label = new Label(message);
        ai_label.setStyle(
                "-fx-background-color: #323232; -fx-text-fill: white; -fx-padding: 10 20 10 20; -fx-background-radius: 20;");
        ai_label.setOpacity(0);
        Popup ai_popup = new Popup();
        ai_popup.getContent().add(ai_label);
        ai_popup.setAutoFix(true);
        ai_popup.setAutoHide(true);
        ai_popup.setHideOnEscape(true);
        // Calculate position: bottom center of stage
        double ai_x = stage.getX() + (stage.getWidth() / 2) - 100;
        double ai_y = stage.getY() + stage.getHeight() - 100;
        ai_popup.show(stage, ai_x, ai_y);
        // Fade in
        FadeTransition ai_fadeIn = new FadeTransition(Duration.millis(300),
                ai_label);
        ai_fadeIn.setFromValue(0);
        ai_fadeIn.setToValue(1);
        // Wait
        PauseTransition ai_wait = new PauseTransition(Duration.seconds(2));
        // Fade out
        FadeTransition ai_fadeOut = new FadeTransition(Duration.millis(300), ai_label);
        ai_fadeOut.setFromValue(1);
        ai_fadeOut.setToValue(0);
        ai_fadeOut.setOnFinished(e -> ai_popup.hide());
        // Play all
        SequentialTransition ai_seq = new SequentialTransition(ai_fadeIn, ai_wait, ai_fadeOut);
        ai_seq.play();
    }
}