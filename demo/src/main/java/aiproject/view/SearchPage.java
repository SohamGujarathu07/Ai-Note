package aiproject.view;

import org.commonmark.parser.Parser;
import org.commonmark.renderer.text.TextContentRenderer;
import org.fxmisc.richtext.InlineCssTextArea;
import aiproject.controller.AiApiController;
import aiproject.controller.FormatController;
import aiproject.controller.NotesController;
import aiproject.model.Note;
import aiproject.utilities.Snackbar;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class SearchPage {
    Scene ai_searchScene;
    Stage ai_stage;
    private VBox ai_chatBox = new VBox(15);
    ScrollPane ai_scrollPane = null;
    String ai_userName;
    private Parser ai_markdownParser = Parser.builder().build();
    private TextContentRenderer ai_renderer = TextContentRenderer.builder().build();
    AiApiController ai_controller = new AiApiController();
    FormatController ai_formatController = new FormatController();
    NotesController ai_notesController = new NotesController();

    public void setScene(Scene ai_searchScene) {
        this.ai_searchScene = ai_searchScene;
    }

    public void setai_stage(Stage ai_stage) {
        this.ai_stage = ai_stage;
    }

    public void setai_userName(String ai_userName) {
        this.ai_userName = ai_userName;
    }

    public Parent getView(Runnable ai_back) {
        TextField ai_inputField = new TextField();
        ai_inputField.setPromptText("Ask something...");
        ai_inputField.setStyle("-fx-background-radius: 20;");
        ai_inputField.setFont(Font.font("Segoe UI", 14));
        ai_inputField.setPrefHeight(35);
        ai_inputField.setPrefWidth(200);
        Button ai_sendBtn = new Button("Send");
        ai_sendBtn.setFont(Font.font("Segoe UI Semibold", 14));
        ai_sendBtn.setStyle("-fx-background-color: #0078D4; -fx-text-fill: white; -fx-background-radius: 20;");
        ai_sendBtn.setPrefHeight(35);
        ai_sendBtn.setDefaultButton(true);
        ai_sendBtn.setOnAction(e -> {
            String ai_question = ai_inputField.getText();
            if (!ai_question.isBlank()) {
                addUserBubble(ai_question);
                String ai_response = ai_controller.callGeminiAPI(ai_question);
                System.out.println(ai_response);
                addBotBubble(ai_question, ai_response);
                ai_inputField.clear();
            }
        });
        ai_scrollPane = new ScrollPane(ai_chatBox);
        ai_scrollPane.setFitToWidth(true);
        ai_scrollPane.setStyle("-fx-background: transparent;-fx-background-color: transparent;");
        ai_scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        ai_scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        ai_scrollPane.setPannable(false);
        ai_scrollPane.setOnScroll(event -> event.consume());
        Platform.runLater(() -> ai_scrollPane.setVvalue(1.0));
        ai_chatBox.setPadding(new Insets(10));
        ai_chatBox.setBackground(
                new Background(new BackgroundFill(Color.TRANSPARENT, CornerRadii.EMPTY, Insets.EMPTY)));
        Label ai_title = new Label("Search");
        ai_title.setStyle(" -fx-text-fill: white;");
        Button ai_backButton = new Button("Back");
        ai_backButton.setStyle(
                "-fx-background-color:rgb(25, 73, 109); -fx-text-fill: white; -fx-background-radius: 20; -fx-font-size: 15px;");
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
        ai_titleBar.setStyle("-fx-background-color:rgb(38, 38, 41);-fx-text-fill: white;");
        HBox ai_inputBar = new HBox(10, ai_inputField, ai_sendBtn);
        ai_inputBar.setPadding(new Insets(10, 10, 20, 10));
        ai_inputBar.setAlignment(Pos.CENTER);
        ai_inputBar.setBackground(new Background(new BackgroundFill(Color.BLACK, CornerRadii.EMPTY, Insets.EMPTY)));
        VBox ai_root = new VBox(10, ai_titleBar, ai_scrollPane,
                ai_inputBar);
        ai_root.setStyle("-fx-background-color: black; -fx-font-size: 20px;-fx-font-family: 'Segoe UI';");
        VBox.setVgrow(ai_scrollPane, Priority.ALWAYS);
        Rectangle ai_clip = new Rectangle(300, 650);
        ai_clip.setArcWidth(40);
        ai_clip.setArcHeight(40);
        ai_root.setClip(ai_clip);
        return ai_root;
    }

    private void addUserBubble(String text) {
        Label ai_label = new Label(text);
        ai_label.setWrapText(true);
        ai_label.setStyle(
                "-fx-background-color:rgba(237, 66, 94, 0.42); -fx-padding: 10;-fx-background-radius: 10;-fx-font-size: 14px; -fx-text-fill : white");
        HBox ai_container = new HBox(ai_label);
        ai_container.setAlignment(Pos.CENTER_RIGHT);
        ai_container.setPadding(new Insets(2));
        ai_chatBox.getChildren().add(ai_container);
    }

    private void addBotBubble(String ai_question, String ai_markdown) {
        String ai_plainText = ai_renderer.render(ai_markdownParser.parse(ai_markdown));
        InlineCssTextArea ai_area = new InlineCssTextArea();
        ai_area.replaceText(ai_plainText);
        ai_area.setWrapText(true);
        ai_area.setEditable(false);
        ai_area.setPrefWidth(600);
        ai_area.setStyle("-fx-background-color:rgba(34, 17, 129, 0.42);" + "-fx-font-family: 'Segoe UI';"
                + "-fx-font-size: 14px;" + "-fx-padding: 10px;" + "-fx-background-radius: 12;");
        ai_formatController.formatAndDisplayAIResponse(ai_area, ai_plainText);
        Platform.runLater(() -> ai_area.scrollYToPixel(0));
        ai_area.moveTo(0); // Move caret to start
        Platform.runLater(() -> ai_area.requestFollowCaret());
        ai_area.textProperty().addListener((obs, old, val) -> {
            ai_area.setPrefHeight(ai_area.getTotalHeightEstimate());
        });
        HBox ai_container = new HBox(ai_area);
        ai_container.setAlignment(Pos.CENTER_LEFT);
        // container.setPadding(new Insets(2));
        Label ai_add = new Label("Add to Notes");
        ai_add.setStyle("-fx-font-size: 10px;");
        VBox ai_vb = new VBox(10, ai_container, ai_add);
        ai_add.setOnMouseClicked(new EventHandler<Event>() {
            @Override
            public void handle(Event arg0) {
                Note note = new Note();
                note.setQuestion(ai_question);
                note.setAns(ai_plainText);
                note.setUsername(ai_userName);
                ai_notesController.addNote(note);
                Snackbar.disp(ai_stage,"");
                ai_vb.getChildren().remove(1);
            }
        });
        ai_vb.setAlignment(Pos.CENTER_LEFT);
        ai_vb.setPadding(new Insets(2));
        ai_chatBox.getChildren().add(ai_vb);
        Platform.runLater(() -> ai_scrollPane.setVvalue(1.0));
    }
}