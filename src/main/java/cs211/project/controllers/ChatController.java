package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.cs211661project.BVent;
import cs211.project.models.Message;
import cs211.project.models.User;
import cs211.project.models.collection.MessageCollection;
import cs211.project.models.collection.UserCollection;
import cs211.project.services.CSVReader;
import cs211.project.services.FXUtils;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.util.Duration;

import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;

public class ChatController extends FXController {
    private MessageCollection model;
    private User user;
    private Label lbltitle;
    private StackPane stackPane;
    private ScrollPane scrollPane;
    private GridPane gridPane;
    private TextArea textArea;
    private Pane sendBt;
    private int row = 0;
    
    @Override
    public void initialize() {
        super.initialize();
        
        if (BVent.getProperty().getUsername() != null) {
            try {
                CSVReader<User> userCSVReader = new CSVReader<>(new FileReader(FXUtils.getDefaultDataSourcePath().getUser()));
                userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
                
                UserCollection userCollection = new UserCollection();
                userCSVReader.exportAll(User::new, userCollection);
                
                user = userCollection.find(BVent.getProperty().getUsername());
                if (user == null) {
                    user = new User();
                    user.setFirstName("Thanachote");
                    user.setLastName("Ngamkana");
                    user.setUsername("User2");
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        LocalDateTime x1 = LocalDateTime.now().plusMinutes(1);
        LocalDateTime x2 = LocalDateTime.now().plusMinutes(2);
        LocalDateTime x3 = LocalDateTime.now().plusMinutes(3);
        LocalDateTime x4 = LocalDateTime.now().plusMinutes(4);
        LocalDateTime x5 = LocalDateTime.now().plusMinutes(5);
        LocalDateTime x6 = LocalDateTime.now().plusMinutes(6);
        LocalDateTime x7 = LocalDateTime.now().plusMinutes(7);
        LocalDateTime x8 = LocalDateTime.now().plusMinutes(8);
        LocalDateTime x9 = LocalDateTime.now().plusMinutes(9);
        
        MessageCollection messageCollection = new MessageCollection();
        String str = "sdddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd" +
                "dddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd" +
                "dddddddddddddddddddddddddddddddddddddddddddddddddddddd";
        
        Message message1 = new Message("User1", "TeamA", x1, "Hello");
        Message message2 = new Message("User1", "TeamA", x2, str);
        Message message3 = new Message("User2", "TeamA", x3, "Hi");
        Message message4 = new Message("User2", "TeamA", x4, str);
        Message message5 = new Message("User1", "TeamA", x5, str);
        Message message6 = new Message("User1", "TeamA", x6, str);
        Message message7 = new Message("User2", "TeamA", x7, str);
        Message message8 = new Message("User2", "TeamA", x8, str);
        Message message9 = new Message("User1", "TeamA", x9, str);
        
        messageCollection.add(message1);
        messageCollection.add(message2);
        messageCollection.add(message3);
        messageCollection.add(message4);
        messageCollection.add(message5);
        messageCollection.add(message6);
        messageCollection.add(message7);
        messageCollection.add(message8);
        messageCollection.add(message9);
        
        
        Platform.runLater(() -> {
            lbltitle = (Label) getRoot().lookup("#lbltitle");
            stackPane = (StackPane) getRoot().lookup("#stackPane");
            scrollPane = (ScrollPane) getRoot().lookup("#scrollPane");
            gridPane = (GridPane) getRoot().lookup("#gridPane");
            textArea = (TextArea) getRoot().lookup("#textArea");
            sendBt = (Pane) getRoot().lookup("#sentBt");
            
            lbltitle.setText("Team A");
            
            for (Message message : messageCollection.getModelUnmodifiable()) {
                Text text = new Text();
                TextFlow textFlow = new TextFlow(text);
                textFlow.getStyleClass().add("textFlow");
                textFlow.setPrefWidth(Region.USE_COMPUTED_SIZE);
                text.setText(message.getText());
                updateChat(textFlow, message.getId().getSender().equals("User2") ? 1 : 3, row++);
            }
            
            
            sendBt.setOnMouseClicked(event -> {
                if (!textArea.getText().isEmpty()) sendFunction();
            });
            
            textArea.setOnKeyPressed(event -> {
                if (event.getCode() == KeyCode.ENTER) {
                    event.consume();
                    if (event.isShiftDown()) {
                        textArea.appendText(System.getProperty("line.separator"));
                    } else {
                        if (!textArea.getText().isEmpty()) {
                            sendFunction();
                        }
                    }
                }
            });
            
            
        });
    }
    
    public void sendFunction() {
        String text = textArea.getText().trim();
        text = text.replaceAll("\\n+$", "");
        if (text.isEmpty()) {
            textArea.clear();
            return;
        }
        
        Text textSend = new Text(text);
        TextFlow textFlow = new TextFlow(textSend);
        textFlow.setFocusTraversable(true);
        textFlow.getStyleClass().add("textFlow");
        
        System.out.println(text);
        this.textArea.clear();
        updateChat(textFlow, 3, row++);
    }
    
    public void updateChat(TextFlow textFlow, int c, int r) {
        scrollPane.vvalueProperty().bind(gridPane.heightProperty());
        RowConstraints row = new RowConstraints();
        row.setMaxHeight(Region.USE_COMPUTED_SIZE);
        gridPane.getRowConstraints().add(row);
        gridPane.add(textFlow, c, r);
        
        PauseTransition pause = new PauseTransition(Duration.seconds(0.02));
        pause.setOnFinished(e -> {
            scrollPane.vvalueProperty().unbind();
            scrollPane.setVvalue(1.0);
        });
        pause.play();
    }
}
