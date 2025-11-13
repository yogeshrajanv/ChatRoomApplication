package ex;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ChatRoomApp extends Application {

    private TextArea chatArea;
    private TextField user1Field;
    private TextField user2Field;
    private TextField user1Message;
    private TextField user2Message;

    @Override
    public void start(Stage stage) {
        stage.setTitle("Two User Chat Room");

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #1E90FF;"); // solid blue

        // Title
        Label title = new Label("Two-User Chat Room");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 24px; -fx-font-weight: bold;");
        VBox titleBox = new VBox(title);
        titleBox.setAlignment(Pos.CENTER);
        titleBox.setPadding(new Insets(20));

        // Chat Area
        chatArea = new TextArea();
        chatArea.setEditable(false);
        chatArea.setWrapText(true);
        chatArea.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        chatArea.setPrefHeight(350);
        chatArea.setText("=== Welcome to the Two-User Chat Room ===\n");

        VBox chatBox = new VBox(10, chatArea);
        chatBox.setPadding(new Insets(20));

        // User 1 section
        Label user1Label = new Label("User 1:");
        user1Label.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        user1Field = new TextField("User1");
        user1Field.setPrefWidth(100);

        user1Message = new TextField();
        user1Message.setPromptText("User1 message...");
        user1Message.setPrefWidth(400);
        Button user1Send = new Button("Send");
        user1Send.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        user1Send.setOnAction(e -> sendMessage(user1Field.getText(), user1Message.getText()));

        HBox user1Box = new HBox(10, user1Label, user1Field, user1Message, user1Send);
        user1Box.setAlignment(Pos.CENTER);
        user1Box.setPadding(new Insets(10));

        // User 2 section
        Label user2Label = new Label("User 2:");
        user2Label.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        user2Field = new TextField("User2");
        user2Field.setPrefWidth(100);

        user2Message = new TextField();
        user2Message.setPromptText("User2 message...");
        user2Message.setPrefWidth(400);
        Button user2Send = new Button("Send");
        user2Send.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        user2Send.setOnAction(e -> sendMessage(user2Field.getText(), user2Message.getText()));

        HBox user2Box = new HBox(10, user2Label, user2Field, user2Message, user2Send);
        user2Box.setAlignment(Pos.CENTER);
        user2Box.setPadding(new Insets(10));

        // Clear button
        Button clearBtn = new Button("Clear Chat");
        clearBtn.setStyle("-fx-background-color: #FF5722; -fx-text-fill: white;");
        clearBtn.setOnAction(e -> chatArea.setText("=== Chat cleared ===\n"));
        VBox clearBox = new VBox(clearBtn);
        clearBox.setAlignment(Pos.CENTER);
        clearBox.setPadding(new Insets(10));

        VBox bottomBox = new VBox(10, user1Box, user2Box, clearBox);

        root.setTop(titleBox);
        root.setCenter(chatBox);
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 800, 600);
        stage.setScene(scene);
        stage.show();
    }

    private void sendMessage(String user, String message) {
        if (message.trim().isEmpty()) return;
        chatArea.appendText(user + ": " + message + "\n");

        // clear the corresponding field
        if (user.equals(user1Field.getText())) user1Message.clear();
        if (user.equals(user2Field.getText())) user2Message.clear();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
