package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXAgendaPane;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXCard;
import cs211.project.controls.Status;
import cs211.project.cs211661project.BVent;
import cs211.project.models.*;
import cs211.project.models.collection.ActivityCollection;
import cs211.project.models.collection.EventCollection;
import cs211.project.models.collection.UserBlackListCollection;
import cs211.project.models.collection.UserEventCollection;
import cs211.project.services.CSVReader;
import cs211.project.services.CSVWriter;
import cs211.project.services.FXComponentRouter;
import cs211.project.services.FXUtils;
import javafx.animation.FillTransition;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.util.Duration;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

public class EventController extends FXController {
    private EventCollection modelCollection;
    private GridPane grid;
    private String search = "";

    private void load() throws IOException {
        grid.getChildren().clear();

        FXCard newEventCard = new FXCard(true);
        HBox boxNewEvent = new HBox(10);
        boxNewEvent.setAlignment(Pos.CENTER);
        SVGPath newSVG = new SVGPath();
        newSVG.setContent("M 0.9998 9.3437 l 5 -0.0007 A 1 1 45 1 0 5.9998 7.3433 L 0.9998 7.3426 L 0.9998 2.3434 A 1 1 45 1 0 -0.9998 2.3434 l 0 4.9992 L -5.9998 7.3433 a 1 1 45 1 0 0 1.9997 l 4.9992 -0 l 0.0007 5 a 1 1 45 1 0 1.9997 -0 L 1.0006 9.343 z");

        boxNewEvent.getChildren().addAll(newSVG,new Label("New Event"));
        newEventCard.setBody(boxNewEvent);
        newEventCard.setDropShadow();

        newEventCard.setMinHeight(400);

        newEventCard.setOnMouseClicked(mouseEvent -> {
            if (BVent.getProperty().getUsername() == null) {
                FXComponentRouter.set("", FXComponentRouter.Layout.LEFT);
                FXComponentRouter.set("login", FXComponentRouter.Layout.CENTER);
            } else {
                FXComponentRouter.set("eventManager", FXComponentRouter.Layout.CENTER);
            }
        });

        grid.add(newEventCard, 0, 0);

        int col = 1;
        int row = 0;

        CSVReader<Activity> activityCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getActivity());
        activityCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
        ActivityCollection activityCollection = new ActivityCollection();
        activityCSVReader.exportAll(Activity::new, activityCollection);

        EventCollection eventCollection = new EventCollection();
        if (search.isEmpty()) {
            eventCollection.addAll(modelCollection.getModelUnmodifiable());
        } else {
            eventCollection.addAll(modelCollection.getModelUnmodifiable().stream().filter(event -> event.getName().toLowerCase().contains(search.toLowerCase())).toList());
        }

        for (Event model : eventCollection.getModelUnmodifiable().stream().sorted((o1, o2) -> o2.getTime().getStart().compareTo(o1.getTime().getStart())).toList()) {
            CSVReader<UserEvent> userEventCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserEvent());
            userEventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserEventCSVFields());
            UserEventCollection userEventCollection = new UserEventCollection();
            userEventCSVReader.exportAll(UserEvent::new, userEventCollection);
            userEventCSVReader.close();
            List<UserEvent> userEvents = userEventCollection.getModelUnmodifiable().stream().filter(userEvent -> userEvent.getId().getEventId().equals(model.getId())).toList();

            ActivityCollection forCalc = new ActivityCollection();
            forCalc.addAll(activityCollection.getModelUnmodifiable().stream().filter(activity -> activity.getParentId().equals(model.getId())).toList());


            Rectangle icon = new Rectangle();
            icon.setId("icon");
            icon.setHeight(150);
            icon.setArcWidth(10);
            icon.setArcHeight(10);
            icon.setWidth(283);

            Boolean check = true;

            File input = new File(FXUtils.getDefaultImagePath().getEvent());
            input.mkdirs();
            DirectoryStream<Path> initial = Files.newDirectoryStream(input.toPath());
            for(Path path:initial){
                if (path.getFileName().toString().split("\\.")[0].equals(model.getId())){
                    Image image = new Image(path.toUri().toString());
                    icon.setFill(new ImagePattern(image));
                    check = false;
                }
            }

            if(check){
                Image image = new Image(FXUtils.getDefaultImagePath().getDefaultEvent());
                icon.setFill(new ImagePattern(image));
            }



            VBox pane = new VBox(5);
            VBox vbox = new VBox(5);
            vbox.setPadding(new Insets(15));
            Text nameText = new Text(model.getName());
            nameText.getStyleClass().add("nameText");
            TextFlow nameFlow = new TextFlow(nameText);
            Text organizerText = new Text(model.getUsername());
            organizerText.getStyleClass().add("organizerText");
            TextFlow organizerFlow = new TextFlow(organizerText);

            Label startDate = new Label(model.getTime().getStart().toLocalDate().toString() + " -> " + model.getTime().getEnd().toLocalDate().toString());
            startDate.getStyleClass().add("startDate");
            Label location = new Label(model.getLocation());
            location.getStyleClass().add("location");


            VBox infoCard = new VBox();
            VBox.setMargin(infoCard, new Insets(10, 0, 0, 0));
            Label memberCurr = new Label(userEvents.size() + " / " + model.getMaxMember());
            infoCard.getChildren().addAll(organizerFlow, memberCurr);
            vbox.getChildren().addAll(nameFlow, startDate, location, infoCard);
            pane.getChildren().addAll(icon, vbox);

            FXCard card = new FXCard(pane, true);
            card.setDropShadow();
            card.setPrefHeight(380);
            card.setFxCardId(model.getId());

            if(model.isCancelled()){
                card.getStyleClass().add("cancel");
            }

            card.setOnCardClicked(event -> {
                BooleanProperty cardPop = new SimpleBooleanProperty(card, "cardPop");

                ScrollPane scrollPane = new ScrollPane();
                scrollPane.setFitToWidth(true);
                scrollPane.getProperties().put("completed", true);
                scrollPane.getStyleClass().add("detailScrollpane");
                StackPane.setMargin(scrollPane, new Insets(50, 180, 50, 180));

                StackPane scIcon = new StackPane();
                scIcon.setAlignment(Pos.TOP_RIGHT);

                VBox content = new VBox();
                content.getChildren().add(scIcon);
                content.getStyleClass().add("content");
                scrollPane.setContent(content);

                Pane closeBt = new Pane();

                closeBt.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
                SVGPath closeSvg = new SVGPath();
                StackPane.setMargin(closeBt, new Insets(15, 20, 20, 20));
                closeSvg.getStyleClass().add("close-svg");
                closeBt.getChildren().add(closeSvg);
                closeSvg.setContent("M7.314 5.9l3.535-3.536A1 1 0 1 0 9.435.95L5.899 4.485 2.364.95A1 1 0 1 0 .95 2.364l3.535 3.535L.95 9.435a1 1 0 1 0 1.414 1.414l3.535-3.535 3.536 3.535a1 1 0 1 0 1.414-1.414L7.314 5.899z");

                FillTransition fillTransition = new FillTransition(Duration.seconds(0.3), closeSvg);

                fillTransition.setFromValue(Color.rgb(57, 62, 70, 1));
                fillTransition.setToValue(Color.rgb(249, 249, 249, 1));

                closeBt.setOnMouseEntered(e -> {
                    fillTransition.setRate(1.0);
                    fillTransition.play();
                });

                closeBt.setOnMouseExited(e -> {
                    fillTransition.setRate(-1.0);
                    fillTransition.play();
                });

                closeBt.setOnMouseClicked(e -> {
                    FXComponentRouter.pop();
                    scrollPane.getProperties().put("completed", false);
                });

                Rectangle iconDetail = new Rectangle();
                scIcon.getChildren().add(iconDetail);
                scIcon.getChildren().add(closeBt);
                iconDetail.setHeight(400);
                iconDetail.setWidth(978);
                iconDetail.setArcWidth(10);
                iconDetail.setArcHeight(10);

                Boolean checkPop = true;

                DirectoryStream<Path> initialPop = null;
                try {
                    initialPop = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getEvent()));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                for(Path path:initialPop){
                    if (path.getFileName().toString().split("\\.")[0].equals(model.getId())){
                        Image image = new Image(path.toUri().toString());
                        iconDetail.setFill(new ImagePattern(image));
                        checkPop = false;
                    }
                }

                if(checkPop){
                    Image image = new Image(FXUtils.getDefaultImagePath().getDefaultEvent());
                    iconDetail.setFill(new ImagePattern(image));
                }


                VBox details = new VBox(15);
                details.getStyleClass().add("details");
                content.getChildren().add(details);


                Text nameDetailText = new Text(model.getName());
                nameDetailText.getStyleClass().add("nameDetail");
                Text organizerDetailText = new Text("By " + model.getUsername());
                organizerDetailText.getStyleClass().add("organizerDetail");
                Text aboutEvent = new Text(model.getDescription());
                aboutEvent.getStyleClass().add("aboutEvent");


                TextFlow nameDetailFlow = new TextFlow(nameDetailText);

                VBox contactBox = new VBox();
                Label lblcontact = new Label("Contact and Organizer Details");
                lblcontact.getStyleClass().add("lblcontact");
                TextFlow organizerDetailFlow = new TextFlow(organizerDetailText);
                contactBox.getChildren().addAll(lblcontact, organizerDetailFlow);

                VBox aboutBox = new VBox();
                Label lblabout = new Label("About this event");
                lblabout.getStyleClass().add("lblabout");
                TextFlow aboutEventFlow = new TextFlow(aboutEvent);
                aboutBox.getChildren().addAll(lblabout, aboutEventFlow);

                VBox dateBox = new VBox();
                Label lbldate = new Label("Registration Time");
                lbldate.getStyleClass().add("lbldate");
                Label startDateDetail = new Label(FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().toString(model.getTime().getStart()) + " -> " + FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().toString(model.getTime().getEnd()));
                startDateDetail.getStyleClass().add("startDateDetail");
                dateBox.getChildren().addAll(lbldate, startDateDetail);

                VBox dateBox2 = new VBox();
                Label lbldate2 = new Label("Activity Time");
                lbldate2.getStyleClass().add("lbldate");
                Label startDateDetail2 = new Label();
                if (forCalc.getTime().getStart() == LocalDateTime.MIN || forCalc.getTime().getEnd() == LocalDateTime.MAX) {
                    startDateDetail2.setText("No Activity Found");
                } else {
                    startDateDetail2.setText(FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().toString(forCalc.getTime().getStart()) + " -> " + FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().toString(forCalc.getTime().getEnd()));
                }
                startDateDetail2.getStyleClass().add("startDateDetail");
                dateBox2.getChildren().addAll(lbldate2, startDateDetail2);

                VBox locationBox = new VBox();
                Label lbllocation = new Label("Location");
                lbllocation.getStyleClass().add("lbllocation");
                Label locationDetail = new Label(model.getLocation());
                locationBox.getChildren().addAll(lbllocation, locationDetail);

                ActivityCollection activityCollectionByEventId = new ActivityCollection();
                activityCollectionByEventId.addAll(activityCollection.getModelUnmodifiable().stream().filter(activity -> activity.getParentId().equals(model.getId())).toList());

                FXAgendaPane scrollAgenda = new FXAgendaPane(activityCollectionByEventId);


                HBox buttonBar = new HBox(20);
                FXButton joinEvent = new FXButton("Join Event");
                joinEvent.setFocusTraversable(false);
                FXButton joinCoTeam = new FXButton("Join Co-Team");
                joinCoTeam.setFocusTraversable(false);
                buttonBar.getChildren().addAll(joinEvent, joinCoTeam);


                cardPop.addListener(new ChangeListener<Boolean>() {
                    @Override
                    public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                        if (t1) {
                            Thread thread = new Thread(() -> {
                                try {
                                    Thread.sleep(1000);
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                                FXComponentRouter.pop();
                            });
                            thread.start();
                        }
                    }
                });

                joinEvent.setOnAction(actionEvent -> {
                    LocalDateTime now = LocalDateTime.now();
                    if (now.isBefore(model.getTime().getStart())) {
                        VBox warningMain = new VBox();
                        warningMain.setAlignment(Pos.CENTER);
                        warningMain.getStyleClass().add("warningBox");
                        warningMain.getProperties().put("completed", true);

                        Label warningFullLabel = new Label("This event is not yet available to join.");

                        warningMain.getChildren().add(warningFullLabel);

                        FXComponentRouter.push(warningMain);
                    } else if (now.isAfter(model.getTime().getEnd())){
                        VBox warningMain = new VBox();
                        warningMain.setAlignment(Pos.CENTER);
                        warningMain.getStyleClass().add("warningBox");
                        warningMain.getProperties().put("completed", true);

                        Label warningFullLabel = new Label("This event registration time has ended");

                        warningMain.getChildren().add(warningFullLabel);

                        FXComponentRouter.push(warningMain);
                    }
                    else if (userEvents.size() >= model.getMaxMember()) {

                        VBox warningMain = new VBox();
                        warningMain.setAlignment(Pos.CENTER);
                        warningMain.setId("warningMain");
                        warningMain.getProperties().put("completed", true);

                        Label warningFullLabel = new Label("This event is full.");
                        warningFullLabel.setId("warningFullLabel");

                        warningMain.getChildren().add(warningFullLabel);

                        FXComponentRouter.push(warningMain);

                    } else if (userEventCollection.find(new UserEvent.UserEventId(BVent.getProperty().getUsername(), model.getId())) != null) {

                        VBox warningAlreadyJoinedMain = new VBox();
                        warningAlreadyJoinedMain.setAlignment(Pos.CENTER);
                        warningAlreadyJoinedMain.setId("warningAlreadyJoinedMain");
                        warningAlreadyJoinedMain.getProperties().put("completed", true);

                        Label warningAlreadyJoinedLabel = new Label("You already joined this event.");
                        warningAlreadyJoinedLabel.setId("warningAlreadyJoinedLabel");

                        warningAlreadyJoinedMain.getChildren().add(warningAlreadyJoinedLabel);

                        FXComponentRouter.push(warningAlreadyJoinedMain);
                    } else {
                        VBox joinBody = new VBox();
                        joinBody.getStyleClass().add("event_join_body");
                        joinBody.setSpacing(30);

                        joinBody.getChildren().add(new Label("Do you want to join this event?"));

                        FXButton acceptButton = new FXButton("Yes", Status.SUCCESS);
                        FXButton cancelButton = new FXButton("Cancel");
                        HBox button = new HBox(cancelButton, acceptButton);
                        button.setSpacing(30);

                        acceptButton.setOnMouseClicked(mouseEvent1 -> {
                            try {
                                userEventCollection.add(new UserEvent(new UserEvent.UserEventId(BVent.getProperty().getUsername(), model.getId())));
                                CSVWriter<UserEvent> userEventCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUserEvent());
                                userEventCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserEventCSVFields());
                                userEventCSVWriter.writeAll(userEventCollection);
                                userEventCSVWriter.close();
                                FXComponentRouter.set("", FXComponentRouter.Layout.CENTER);
                                FXComponentRouter.set("event", FXComponentRouter.Layout.CENTER);
                                FXComponentRouter.pop();
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                        });
                        cancelButton.setOnMouseClicked(mouseEvent1 -> FXComponentRouter.pop());

                        joinBody.getChildren().add(button);
                        joinBody.getProperties().put("completed", true);

                        FXComponentRouter.push(joinBody);
                    }

                });

                joinCoTeam.setOnAction(actionEvent -> {
                    FXComponentRouter.pop();
                    FXComponentRouter.set("coTeam", FXComponentRouter.Layout.CENTER, model.getId());
                });


                if (activityCollectionByEventId.getModelUnmodifiable().isEmpty() || userEventCollection.find(new UserEvent.UserEventId(BVent.getProperty().getUsername(), model.getId())) == null)
                    details.getChildren().addAll(nameDetailFlow, dateBox, dateBox2, locationBox, aboutBox, contactBox);
                else
                    details.getChildren().addAll(nameDetailFlow, dateBox, dateBox2, locationBox, aboutBox, contactBox, scrollAgenda);

                if (BVent.getProperty().getUsername() != null && !model.isCancelled() && !BVent.getProperty().getUsername().equals(model.getUsername()))
                    details.getChildren().add(buttonBar);


                FXComponentRouter.push(scrollPane);

            });

            if (col == 3) {
                col = 0;
                row++;
            }

            grid.add(card, col++, row);
        }
    }
    
    @Override
    public void initialize() {
        super.initialize();
        Platform.runLater(() -> {
            try {
                TextField searchTextField = (TextField) getRoot().lookup("#searchTextField");
                searchTextField.clear();

                UserBlackListCollection userBlackListCollection = new UserBlackListCollection();
                CSVReader<UserBlackList> userBlackListCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserBlackList());
                userBlackListCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserBlackListCSVFields());
                userBlackListCSVReader.exportAll(UserBlackList::new, userBlackListCollection);
                userBlackListCSVReader.close();

                CSVReader<Event> csvReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getEvent());
                csvReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());

                modelCollection = new EventCollection();
                EventCollection eventCollection = new EventCollection();
                csvReader.exportAll(Event::new, eventCollection);
                csvReader.close();

                modelCollection.addAll(eventCollection.getModelUnmodifiable().stream().filter(event -> userBlackListCollection.find(new UserBlackList.UserBlackListId(BVent.getProperty().getUsername(), event.getId())) == null).toList());


                grid = (GridPane) getRoot().lookup("#gridCard");

                load();

                searchTextField.textProperty().addListener(new ChangeListener<String>() {
                    @Override
                    public void changed(ObservableValue<? extends String> observableValue, String s, String t1) {
                       search = t1;
                        try {
                            load();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                });

            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        });

    }
    
}
