package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.cs211661project.BVent;
import cs211.project.models.*;
import cs211.project.models.collection.*;
import cs211.project.services.CSVReader;
import cs211.project.services.CSVWriter;
import cs211.project.services.FXComponentRouter;
import cs211.project.services.FXUtils;
import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.util.Duration;
import org.apache.commons.text.WordUtils;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ChatController extends FXController {
    private MessageCollection messageCollection;
    private MessageCollection model;
    private User user;
    private CoTeam coTeam;
    private Label lbltitle;
    private HBox writeBox;
    private ScrollPane scrollPane;
    private GridPane gridPane;
    private TextArea textArea;
    private Pane sendBt;
    private VBox groupMembers;
    private PseudoClass defaultPseudoClass = PseudoClass.getPseudoClass("default");
    private PseudoClass startLeftPseudoClass = PseudoClass.getPseudoClass("startLeft");
    private PseudoClass beginLeftPseudoClass = PseudoClass.getPseudoClass("beginLeft");
    private PseudoClass endLeftPseudoClass = PseudoClass.getPseudoClass("endLeft");
    private PseudoClass startRightPseudoClass = PseudoClass.getPseudoClass("startRight");
    private PseudoClass beginRightPseudoClass = PseudoClass.getPseudoClass("beginRight");
    private PseudoClass endRightPseudoClass = PseudoClass.getPseudoClass("endRight");
    private FXButton backButton;
    
    private int index = 1;
    private int row = 0;
    
    @Override
    public void initialize() {
        super.initialize();
        EventCollection eventCollection = new EventCollection();
        
        try {
            CSVReader<Event> eventCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getEvent());
            eventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());
            eventCSVReader.exportAll(Event::new, eventCollection);
            eventCSVReader.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        
        
        if (BVent.getProperty().getUsername() != null && getData() instanceof CoTeamInformationController.Data data) {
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
                
                coTeam = coTeamCollection.find(data.coTeamId());
                
                CSVReader<UserCoTeam> userCoTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
                userCoTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
                UserCoTeamCollection userCoTeamCollection = new UserCoTeamCollection();
                userCoTeamCSVReader.exportAll(UserCoTeam::new, userCoTeamCollection);
                userCoTeamCSVReader.close();
                
                
                UserCollection allUser = new UserCollection();
                allUser.addAll(userCoTeamCollection.getModelUnmodifiable().stream().filter(userCoTeam -> userCoTeam.getId().getCoTeamId().equals(data.coTeamId())).map(userCoTeam -> userCollection.find(userCoTeam.getId().getUsername())).toList());
                
                model = new MessageCollection();
                model.addAll(messageCollection.getModelUnmodifiable().stream().filter(message -> message.getId().getCoTeamId().equals(data.coTeamId())).toList());
                
                lbltitle = (Label) getRoot().lookup("#lbltitle");
                scrollPane = (ScrollPane) getRoot().lookup("#scrollPane");
                gridPane = (GridPane) getRoot().lookup("#gridPane");
                textArea = (TextArea) getRoot().lookup("#textArea");
                sendBt = (Pane) getRoot().lookup("#sentBt");
                groupMembers = (VBox) getRoot().lookup("#groupMembers");
                backButton = (FXButton) getRoot().lookup("#backButton");
                writeBox = (HBox) getRoot().lookup("#writeBox");
                
                textArea.clear();
                writeBox.setPrefHeight(45);
                
                Platform.runLater(() -> {
                    Text text = (Text) textArea.lookup(".text");
                    text.layoutBoundsProperty().addListener((observable, oldValue, newValue) -> {
                        double oldHeight = oldValue.getHeight();
                        double newHeight = newValue.getHeight();
                        double currentWriteBoxHeight = writeBox.getPrefHeight();
                        double change = (newHeight - oldHeight);
                        if (oldHeight < newHeight && currentWriteBoxHeight <= 150) {
                            change = Math.min(change, 150);
                            double newWriteBoxHeight = currentWriteBoxHeight + change;
                            writeBox.setPrefHeight(newWriteBoxHeight);
                            scrollPane.setPrefHeight(scrollPane.getHeight() - change);
                        } else if (oldHeight > newHeight && newHeight <= 125) {
                            double newWriteBoxHeight = currentWriteBoxHeight + change;
                            writeBox.setPrefHeight(newWriteBoxHeight);
                            scrollPane.setPrefHeight(scrollPane.getHeight() + change);
                            if (text.getText().isEmpty()) {
                                writeBox.setPrefHeight(45);
                            }
                        }
                    });
                });
                
                groupMembers.getChildren().clear();
                User organizer = null;
                groupMembers.getChildren().add(new Label("[Organizer]"));
                Event mainEvent = null;
                
                for (Event event : eventCollection.getModelUnmodifiable()) {
                    if (event.getId().equals(coTeam.getEventId())) {
                        mainEvent = event;
                        for (User u : userCollection.getModelUnmodifiable()) {
                            if (u.getId().equals(event.getUsername())) {
                                organizer = u;
                                HBox boxUser = new HBox();
                                boxUser.getStyleClass().add("boxUser");
                                
                                Circle iconPane = new Circle(18);
                                iconPane.getStyleClass().add("iconPane");
                                boxUser.getChildren().add(iconPane);
                                
                                Boolean check = true;
                                
                                DirectoryStream<Path> initial = null;
                                try {
                                    initial = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getUser()));
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }
                                for (Path path : initial) {
                                    if (path.getFileName().toString().split("\\.")[0].equals(event.getUsername())) {
                                        Image image = new Image(path.toUri().toString());
                                        iconPane.setFill(new ImagePattern(image));
                                        check = false;
                                    }
                                }
                                
                                if (check) {
                                    Image image = new Image(FXUtils.getDefaultImagePath().getDefaultUser());
                                    iconPane.setFill(new ImagePattern(image));
                                }
                                
                                String str = u.getFirstName() + " " + u.getLastName();
                                Label lbluser = new Label(str);
                                boxUser.getChildren().add(lbluser);
                                
                                groupMembers.getChildren().add(boxUser);
                                break;
                            }
                        }
                    }
                }
                final Event finalMainEvent = mainEvent;
                if (BVent.getProperty().getUsername().equals(organizer.getUsername())) {
                    backButton.setOnMouseClicked(mouseEvent -> {
                        
                        FXComponentRouter.set("sideNavMenu", FXComponentRouter.Layout.LEFT);
                        FXComponentRouter.set("coTeamManager", FXComponentRouter.Layout.CENTER, finalMainEvent.getId());
                    });
                } else {
                    backButton.setOnMouseClicked(mouseEvent -> {
                        FXComponentRouter.set("coTeamInformation", FXComponentRouter.Layout.CENTER, new CoTeamController.Data(data.eventId(), data.coTeamId()));
                    });
                }
                
                
                System.out.println(BVent.getProperty().getUsername() + " " + organizer.getUsername());
                
                gridPane.getChildren().clear();
                gridPane.getRowConstraints().clear();
                
                index = 1;
                row = 0;
                
                scrollPane.vvalueProperty().bind(gridPane.heightProperty());
                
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
                
                groupMembers.getChildren().add(new Label("[Members]"));
                
                
                for (User u : allUser.getModelUnmodifiable()) {
                    HBox boxUser = new HBox();
                    boxUser.getStyleClass().add("boxUser");
                    
                    Circle iconPane = new Circle(18);
                    iconPane.getStyleClass().add("iconPane");
                    boxUser.getChildren().add(iconPane);
                    
                    Boolean check = true;
                    
                    DirectoryStream<Path> initial = null;
                    try {
                        initial = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getUser()));
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    for (Path path : initial) {
                        if (path.getFileName().toString().split("\\.")[0].equals(u.getId())) {
                            Image image = new Image(path.toUri().toString());
                            iconPane.setFill(new ImagePattern(image));
                            check = false;
                        }
                    }
                    
                    if (check) {
                        Image image = new Image(FXUtils.getDefaultImagePath().getDefaultUser());
                        iconPane.setFill(new ImagePattern(image));
                    }
                    
                    String str = u.getFirstName() + " " + u.getLastName();
                    Label lbluser = new Label(str);
                    boxUser.getChildren().add(lbluser);
                    
                    groupMembers.getChildren().add(boxUser);
                }
                
                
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
        text.getStyleClass().add("textChat");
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
            if (col == 1) {
                textFlow.pseudoClassStateChanged(endLeftPseudoClass, true);
            } else {
                textFlow.pseudoClassStateChanged(endRightPseudoClass, true);
            }
            
            Node nodeToMove = null;
            Node nodeToChange = null;
            for (Node node : gridPane.getChildren()) {
                Integer nodeCol = GridPane.getColumnIndex(node);
                Integer nodeRow = GridPane.getRowIndex(node);
                
                if (nodeCol != null && nodeRow != null) {
                    if (nodeCol == (col - 1) * 4 && nodeRow == row - 1) {
                        nodeToMove = node;
                    } else if (nodeCol == col && nodeRow == row - 1) {
                        if (!node.getPseudoClassStates().contains(startLeftPseudoClass) && !node.getPseudoClassStates().contains(startRightPseudoClass) && !node.getPseudoClassStates().contains(defaultPseudoClass)) {
                            nodeToChange = node;
                        }
                        if (node.getPseudoClassStates().contains(defaultPseudoClass)) {
                            node.pseudoClassStateChanged(defaultPseudoClass, false);
                            if (col == 1) {
                                node.pseudoClassStateChanged(startLeftPseudoClass, true);
                            } else {
                                node.pseudoClassStateChanged(startRightPseudoClass, true);
                            }
                        }
                    }
                }
            }
            
            if (nodeToMove != null) {
                gridPane.getChildren().remove(nodeToMove);
                gridPane.add(nodeToMove, (col - 1) * 4, row);
            }
            
            if (nodeToChange != null) {
                if (col == 1) {
                    nodeToChange.pseudoClassStateChanged(endLeftPseudoClass, false);
                    nodeToChange.pseudoClassStateChanged(beginLeftPseudoClass, true);
                } else {
                    nodeToChange.pseudoClassStateChanged(endRightPseudoClass, false);
                    nodeToChange.pseudoClassStateChanged(beginRightPseudoClass, true);
                }
                
            }
        } else {
            
            Circle iconPane = new Circle(16);
            iconPane.getStyleClass().add("iconPane");
            
            textFlow.pseudoClassStateChanged(defaultPseudoClass, true);
            
            Boolean check = true;
            
            DirectoryStream<Path> initial = null;
            try {
                initial = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getUser()));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            for (Path path : initial) {
                if (path.getFileName().toString().split("\\.")[0].equals(message.getId().getSender())) {
                    Image image = new Image(path.toUri().toString());
                    iconPane.setFill(new ImagePattern(image));
                    check = false;
                }
            }
            
            if (check) {
                Image image = new Image(FXUtils.getDefaultImagePath().getDefaultUser());
                iconPane.setFill(new ImagePattern(image));
            }
            
            
            GridPane.setValignment(iconPane, VPos.BOTTOM);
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