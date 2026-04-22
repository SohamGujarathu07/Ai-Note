package aiproject.view;

import java.util.List;
import aiproject.controller.FormatController; 
import aiproject.controller.NotesController; 
import aiproject.model.Note; 
import javafx.animation.KeyFrame; 
import javafx.animation.KeyValue; 
import javafx.animation.Timeline; 
import javafx.application.Platform; 
import javafx.event.ActionEvent; 
import javafx.event.EventHandler; 
import javafx.geometry.Insets; 
import javafx.geometry.Pos; 
import javafx.scene.Parent; 
import javafx.scene.Scene; 
import javafx.scene.control.Button; 
import javafx.scene.control.Label; 
import javafx.scene.control.ScrollPane; 
import javafx.scene.input.MouseEvent; 
import javafx.scene.layout.Background; 
import javafx.scene.layout.BackgroundFill; 
import javafx.scene.layout.CornerRadii; 
import javafx.scene.layout.HBox; 
import javafx.scene.layout.Pane; 
import javafx.scene.layout.Priority; 
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color; 
import javafx.scene.shape.Rectangle; 
import javafx.util.Duration;
public class NotesPage {
private VBox ai_chatBox = new VBox(15);
ScrollPane ai_scrollPane = null;
Scene ai_notesScene;
String ai_userName;
FormatController ai_formatController = new FormatController();
NotesController ai_notesController = new NotesController();
public void setScene(Scene ai_notesScene) {
this.ai_notesScene = ai_notesScene;
}
public void setai_userName(String ai_userName) {
this.ai_userName = ai_userName;
}
public Parent getView(Runnable ai_back) {
ai_scrollPane = new ScrollPane(ai_chatBox);
ai_scrollPane.setFitToWidth(true);
ai_scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
ai_scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
ai_scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
ai_scrollPane.setPannable(false);
ai_scrollPane.setOnScroll(event -> event.consume());
Platform.runLater(() -> ai_scrollPane.setVvalue(1.0));
ai_chatBox.setPadding(new Insets(10));
ai_chatBox.setBackground(
new Background(new BackgroundFill(Color.TRANSPARENT, 
CornerRadii.EMPTY, Insets.EMPTY)));
List<Note> ai_notes = 
ai_notesController.getAllNotesForUser(ai_userName);
System.out.println(ai_notes);
ai_notes.forEach(note ->{
// addUserBubble(note.getQuestion());
// addBotBubble(note.getAnswer());
ai_chatBox.getChildren().add(createCard(note.getQuestion(), 
note.getAns()));
});
Label ai_title = new Label("Notes");
ai_title.setStyle(" -fx-text-fill: white;");
Button ai_backButton = new Button("Back");
ai_backButton.setStyle("-fx-background-color:rgb(25, 73, 109); -fx-text-fill: white; -fx-background-radius: 20; -fx-font-size: 15px;");
ai_backButton.setOnAction(new EventHandler<ActionEvent>() {
@Override
public void handle(ActionEvent arg0) {
ai_back.run();
}
});
HBox ai_titleBar = new HBox(50, ai_backButton, ai_title);
ai_titleBar.setPadding(new Insets(10));
ai_titleBar.setAlignment(Pos.CENTER_LEFT);
ai_titleBar.setPrefHeight(50);
ai_titleBar.setStyle("-fx-background-color:rgb(38, 38, 41); -fx-text-fill: white;");
VBox ai_root = new VBox(10, ai_titleBar, ai_scrollPane);
ai_root.setStyle("-fx-background-color: black; -fx-font-size: 20px; -fx-font-family: 'Segoe UI';");
VBox.setVgrow(ai_scrollPane, Priority.ALWAYS);
Rectangle ai_clip = new Rectangle(300, 650);
ai_clip.setArcWidth(40);
ai_clip.setArcHeight(40);
ai_root.setClip(ai_clip);
return ai_root;
}
private Pane createCard(String ai_title, String ai_expandedContent) 
{
VBox ai_card = new VBox();
ai_card.setBackground(new Background(new 
BackgroundFill(Color.WHITE, new CornerRadii(8), Insets.EMPTY)));
ai_card.setPadding(new Insets(10));
ai_card.setMaxWidth(Double.MAX_VALUE);
ai_card.setStyle("-fx-background-color:rgba(34, 17, 129, 0.42); -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0.5, 0, 2);");
ai_card.setSpacing(10);
Label ai_titleLabel = new Label(ai_title);
ai_titleLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
// The expanded content area initially hidden
Label ai_contentLabel = new Label(ai_expandedContent);
ai_contentLabel.setWrapText(true);
ai_contentLabel.setPadding(new Insets(10, 0, 0, 0));
ai_contentLabel.setMaxWidth(380);
ai_contentLabel.setVisible(false);
ai_contentLabel.setManaged(false);
ai_contentLabel.setStyle("-fx-font-size: 14px;");
ai_card.getChildren().addAll(ai_titleLabel, 
ai_contentLabel);
// Toggle expand/collapse on click
ai_card.addEventHandler(MouseEvent.MOUSE_CLICKED, e -> {
boolean isVisible = ai_contentLabel.isVisible();
if (isVisible) {
collapse(ai_contentLabel);
} else {
expand(ai_contentLabel);
}
});
return ai_card;
}
private void expand(Label ai_content) {
ai_content.setVisible(true);
ai_content.setManaged(true);
// Animate height grow
ai_content.setOpacity(0);
Timeline ai_fadeIn = new Timeline(
new KeyFrame(Duration.ZERO, new 
KeyValue(ai_content.opacityProperty(), 0)),
new KeyFrame(Duration.millis(250), new 
KeyValue(ai_content.opacityProperty(), 1))
);
ai_fadeIn.play();
}
private void collapse(Label ai_content) {
// Animate height shrink
Timeline ai_fadeOut = new Timeline(
new KeyFrame(Duration.ZERO, new 
KeyValue(ai_content.opacityProperty(), 1)),
new KeyFrame(Duration.millis(250), new 
KeyValue(ai_content.opacityProperty(), 0))
);
ai_fadeOut.setOnFinished(e -> {
ai_content.setVisible(false);
ai_content.setManaged(false);
});
ai_fadeOut.play();
}
}
