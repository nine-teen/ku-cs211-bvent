package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.cs211661project.BVent;
import cs211.project.models.CoTeam;
import cs211.project.models.Message;
import cs211.project.models.User;
import cs211.project.models.UserCoTeam;
import cs211.project.models.collection.CoTeamCollection;
import cs211.project.models.collection.MessageCollection;
import cs211.project.models.collection.UserCoTeamCollection;
import cs211.project.models.collection.UserCollection;
import cs211.project.services.CSVReader;
import cs211.project.services.CSVWriter;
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
    private MessageCollection messageCollection;
    private MessageCollection model;
    private User user;
    private CoTeam coTeam;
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
        
        if (BVent.getProperty().getUsername() != null && getData() instanceof String coTeamId) {
            try {
                CSVReader<User> userCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUser());
                userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
                
                UserCollection userCollection = new UserCollection();
                userCSVReader.exportAll(User::new, userCollection);
                userCSVReader.close();
                
                user = userCollection.find(BVent.getProperty().getUsername());

                CSVReader<Message> messageCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getMessage());
                messageCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getMessageCSVFields());
                messageCollection = new MessageCollection();
                messageCSVReader.exportAll(Message::new, messageCollection);
                messageCSVReader.close();

                CSVReader<CoTeam> coTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getCoTeam());
                coTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getCoTeamCSVFields());
                CoTeamCollection coTeamCollection = new CoTeamCollection();
                coTeamCSVReader.exportAll(CoTeam::new, coTeamCollection);
                coTeamCSVReader.close();

                coTeam = coTeamCollection.find(coTeamId);

                CSVReader<UserCoTeam> userCoTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
                userCoTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
                UserCoTeamCollection userCoTeamCollection = new UserCoTeamCollection();
                userCoTeamCSVReader.exportAll(UserCoTeam::new, userCoTeamCollection);
                userCoTeamCSVReader.close();

                UserCollection allUser = new UserCollection();
                allUser.addAll(userCoTeamCollection.getModelUnmodifiable().stream().filter(userCoTeam -> userCoTeam.getId().getCoTeamId().equals(coTeamId)).map(userCoTeam -> userCollection.find(userCoTeam.getId().getUsername())).toList());


                model = new MessageCollection();
                model.addAll(messageCollection.getModelUnmodifiable().stream().filter(message -> message.getId().getCoTeamId().equals(coTeamId)).toList());

                    lbltitle = (Label) getRoot().lookup("#lbltitle");
                    scrollPane = (ScrollPane) getRoot().lookup("#scrollPane");
                    gridPane = (GridPane) getRoot().lookup("#gridPane");
                    textArea = (TextArea) getRoot().lookup("#textArea");
                    sendBt = (Pane) getRoot().lookup("#sentBt");

                    lbltitle.setText(coTeam.getName());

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


            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }
    
    public void sendFunction() {
        String text = textArea.getText().trim();
        text = text.replaceAll("\\n+$", "");
        
        if (text.isEmpty()) {
            textArea.clear();
            return;
        }

        Message message = new Message(new Message.MessageId(user.getUsername(), coTeam.getId(), LocalDateTime.now()), text);
        
        this.textArea.clear();
        updateChat(message);

        model.add(message);
        messageCollection.add(message);

        try {
            CSVWriter<Message> messageCSVWriter = null;
            messageCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getMessage());
            messageCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getMessageCSVFields());
            messageCSVWriter.writeAll(messageCollection);
            messageCSVWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    
    public void updateChat(Message message) {
        int col = message.getId().getSender().equals(user.getId()) ? 2 : 1;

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
    }
}
