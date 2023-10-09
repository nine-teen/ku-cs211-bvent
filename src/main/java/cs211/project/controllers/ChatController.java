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
import javafx.collections.ObservableList;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.Tooltip;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.util.Duration;
import org.apache.commons.text.WordUtils;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ChatController extends FXController {
    private MessageCollection model;
    private User user;
    private Label lbltitle;
    private ScrollPane scrollPane;
    private GridPane gridPane;
    private TextArea textArea;
    private Pane sendBt;
    private int index = 1;
    private int row = 0;
    
    @Override
    public void initialize() {
        super.initialize();
        
        if (BVent.getProperty().getUsername() != null) {
            try {
                CSVReader<User> userCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUser());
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
        
        model = new MessageCollection();
        String str = "sdddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd" + "dddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddddd" + "dddddddddddddddddddddddddddddddddddddddddddddddddddddd";
        
        Message message1 = new Message("User1", "TeamA", x1, "Hello");
        Message message2 = new Message("User1", "TeamA", x2, str);
        Message message3 = new Message("User2", "TeamA", x3, "Hi");
        Message message4 = new Message("User2", "TeamA", x4, str);
        Message message5 = new Message("User1", "TeamA", x5, str);
        Message message6 = new Message("User1", "TeamA", x6, str);
        Message message7 = new Message("User2", "TeamA", x7, str);
        Message message8 = new Message("User2", "TeamA", x8, str);
        Message message9 = new Message("User1", "TeamA", x9, str);
        
        model.add(message1);
        model.add(message2);
        model.add(message3);
        model.add(message4);
        model.add(message5);
        model.add(message6);
        model.add(message7);
        model.add(message8);
        model.add(message9);
        
        
        Platform.runLater(() -> {
            lbltitle = (Label) getRoot().lookup("#lbltitle");
            scrollPane = (ScrollPane) getRoot().lookup("#scrollPane");
            gridPane = (GridPane) getRoot().lookup("#gridPane");
            textArea = (TextArea) getRoot().lookup("#textArea");
            sendBt = (Pane) getRoot().lookup("#sentBt");
            
            lbltitle.setText("Team A");
            
            for (Message message : model.getModelUnmodifiable()) {
                updateChat(message);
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
        Message message = new Message("User2", "TeamA", LocalDateTime.now(), text);
        
        this.textArea.clear();
        updateChat(message);
    }
    
    public void updateChat(Message message) {
        int col = message.getId().getSender().equals("User1") ? 1 : 2;
        
        Text text = new Text(message.getText());
        TextFlow textFlow = new TextFlow(text);
        GridPane.setColumnSpan(textFlow, 2);
        textFlow.setPrefWidth(Region.USE_COMPUTED_SIZE);
        textFlow.getStyleClass().add("textFlow");
        
        
        scrollPane.vvalueProperty().bind(gridPane.heightProperty());
        RowConstraints rowConstraints = new RowConstraints();
        rowConstraints.setFillHeight(false);
        rowConstraints.setValignment(VPos.BOTTOM);
        rowConstraints.setMaxHeight(Region.USE_COMPUTED_SIZE);
        gridPane.getRowConstraints().add(rowConstraints);
        
        String day = WordUtils.capitalizeFully(String.valueOf(message.getId().getTimeStamp().getDayOfWeek()));
        String dayOfmount = WordUtils.capitalizeFully(String.valueOf(message.getId().getTimeStamp().getDayOfMonth()));
        String mounth = WordUtils.capitalizeFully(String.valueOf(message.getId().getTimeStamp().getMonth()));
        String time = message.getId().getTimeStamp().format(DateTimeFormatter.ofPattern("HH:mm"));
        
        Tooltip tooltip = new Tooltip(day + " " + dayOfmount + " " + mounth + " " + time);
        tooltip.getStyleClass().add("tooltip");
        Tooltip.install(textFlow, tooltip);
        
        
        ObservableList<Message> messages = model.getModelUnmodifiable();
        
        
        if (!gridPane.getChildren().isEmpty() && message.getId().getSender().equals(messages.get(index++ - 1).getId().getSender())) {
            for (Node node : gridPane.getChildren()) {
                if (GridPane.getColumnIndex(node) != null && GridPane.getColumnIndex(node) == (col - 1) * 4 &&
                        GridPane.getRowIndex(node) != null && GridPane.getRowIndex(node) == row - 1) {
                    gridPane.getChildren().remove(node);
                    gridPane.add(node, (col - 1) * 4, row);
                    break;
                }
            }
        } else {
            Pane iconPane = new Pane();
            GridPane.setValignment(iconPane, VPos.BOTTOM);
            iconPane.setPrefSize(30, 30);
            iconPane.setMaxSize(30, 30);
            iconPane.setStyle("-fx-background-color: grey");
            Label lbluser = new Label(message.getId().getSender());
            lbluser.getStyleClass().add("lbluser");
            GridPane.setColumnSpan(lbluser, 2);
            gridPane.add(lbluser, col, row++);
            gridPane.add(iconPane, (col - 1) * 4, row);
            
        }
        
        
        gridPane.add(textFlow, col, row++);
        
        
        PauseTransition pause = new PauseTransition(Duration.seconds(0.02));
        pause.setOnFinished(e -> {
            scrollPane.vvalueProperty().unbind();
            scrollPane.setVvalue(1.0);
        });
        pause.play();
        
        model.add(message);
    }
}
