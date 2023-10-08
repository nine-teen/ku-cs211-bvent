package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.cs211661project.BVent;
import cs211.project.models.Message;
import cs211.project.models.User;
import cs211.project.models.collection.MessageCollection;
import cs211.project.models.collection.UserCollection;
import cs211.project.services.CSVReader;
import cs211.project.services.FXUtils;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.Month;

public class ChatController extends FXController {
    private MessageCollection model;
    private User user;
    private Label lbltitle;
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
        LocalDateTime x1 = LocalDateTime.of(2023, Month.OCTOBER, 8, 12, 30);
        LocalDateTime x2 = LocalDateTime.of(2023, Month.OCTOBER, 8, 12, 31);
        LocalDateTime x3 = LocalDateTime.of(2023, Month.OCTOBER, 8, 12, 32);
        LocalDateTime x4 = LocalDateTime.of(2023, Month.OCTOBER, 8, 12, 33);
        MessageCollection messageCollection = new MessageCollection();
        String str = "sdddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd" +
                "dddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd" +
                "dddddddddddddddddddddddddddddddddddddddddddddddddddddd";
        Message message1 = new Message("User1", "TeamA", x1, "Hello");
        Message message2 = new Message("User1", "TeamA", x2, "Hi");
        Message message3 = new Message("User2", "TeamA", x3, "Hi");
        Message message4 = new Message("User2", "TeamA", x4, str);
        
        messageCollection.add(message1);
        messageCollection.add(message2);
        messageCollection.add(message3);
        messageCollection.add(message4);
        
        
        Platform.runLater(() -> {
            lbltitle = (Label) getRoot().lookup("#lbltitle");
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
                updateChat(textFlow, 1, row++);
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
        String text = textArea.getText();
        
        System.out.println(text);
        this.textArea.setText("");
    }
    
    public void updateChat(TextFlow textFlow, int c, int r) {
        RowConstraints row = new RowConstraints();
        row.setMaxHeight(Region.USE_COMPUTED_SIZE);
        gridPane.getRowConstraints().add(row);
        gridPane.add(textFlow, c, r);
    }
}
