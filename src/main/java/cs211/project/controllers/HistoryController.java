package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.*;
import cs211.project.cs211661project.BVent;
import cs211.project.models.Activity;
import cs211.project.models.Event;
import cs211.project.models.Interval;
import cs211.project.models.UserEvent;
import cs211.project.models.collection.ActivityCollection;
import cs211.project.models.collection.EventCollection;
import cs211.project.models.collection.UserEventCollection;
import cs211.project.services.CSVReader;
import cs211.project.services.CSVWriter;
import cs211.project.services.FXComponentRouter;
import cs211.project.services.FXUtils;
import javafx.animation.FillTransition;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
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

import java.io.FileReader;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;

public class HistoryController extends FXController {
    private EventCollection modelCollection;
    private GridPane grid;
    private String search = "";
    private boolean upCom;
    private boolean onGo;
    private boolean complete;
    private boolean cancel;

    private void load() throws IOException {

        grid.getChildren().clear();



        int col = 0;
        int row = 0;

        CSVReader<Activity> activityCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getActivity());
        activityCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
        ActivityCollection activityCollection = new ActivityCollection();
        activityCSVReader.exportAll(Activity::new, activityCollection);
        CSVReader<UserEvent> userEventCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserEvent());
        userEventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserEventCSVFields());
        UserEventCollection userEventCollection = new UserEventCollection();
        userEventCSVReader.exportAll(UserEvent::new, userEventCollection);
        userEventCSVReader.close();

        EventCollection filter = new EventCollection();
        filter.addAll(modelCollection.getModelUnmodifiable());
        EventCollection tmp = new EventCollection();
        tmp.addAll(filter.getModelUnmodifiable());
        if (onGo || upCom || complete || cancel) {
            tmp.clear();
            if (onGo) {
                tmp.addAll(filter.getModelUnmodifiable().stream().filter(event -> event.getStatus() == Event.Status.ONGOING && !event.isCancelled()).toList());
            }
            if (upCom) {
                tmp.addAll(filter.getModelUnmodifiable().stream().filter(event -> event.getStatus() == Event.Status.UPCOMING && !event.isCancelled()).toList());
            }
            if (complete) {
                tmp.addAll(filter.getModelUnmodifiable().stream().filter(event -> event.getStatus() == Event.Status.COMPLETED && !event.isCancelled()).toList());
            }
            if (cancel) {
                tmp.addAll(filter.getModelUnmodifiable().stream().filter(Event::isCancelled).toList());
            }
        }

        for (Event model : tmp.getModelUnmodifiable().stream().filter(event -> userEventCollection.find(new UserEvent.UserEventId(BVent.getProperty().getUsername(), event.getId())) != null && event.getName().toLowerCase().contains(search.toLowerCase())).sorted(((o1, o2) -> o2.getTime().getStart().compareTo(o1.getTime().getStart()))).toList()) {
            List<UserEvent> userEvents = userEventCollection.getModelUnmodifiable().stream().filter(userEvent -> userEvent.getId().getEventId().equals(model.getId())).toList();

            ActivityCollection forCalc = new ActivityCollection();
            forCalc.addAll(activityCollection.getModelUnmodifiable().stream().filter(activity -> activity.getParentId().equals(model.getId())).toList());

            LocalDateTime now = LocalDateTime.now();
            if (now.isBefore(forCalc.getTime().getStart()))
                model.setStatus(Event.Status.UPCOMING);
            else if (now.isAfter(forCalc.getTime().getEnd())) {
                model.setStatus(Event.Status.COMPLETED);
            } else {
                model.setStatus(Event.Status.ONGOING);
            }

            Rectangle icon = new Rectangle();
            icon.setId("icon");
            icon.setHeight(150);
            icon.setArcWidth(10);
            icon.setArcHeight(10);
            icon.setWidth(283);

            Boolean check = true;

            DirectoryStream<Path> initial = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getEvent()));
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

            Label startDate = new Label();
            if (forCalc.getTime().getStart() == LocalDateTime.MIN || forCalc.getTime().getEnd() == LocalDateTime.MAX) {
                startDate.setText("No Activity Found");
            } else {
                startDate.setText(forCalc.getTime().getStart().toLocalDate().toString() + " -> " + forCalc.getTime().getEnd().toLocalDate());
            }
            startDate.getStyleClass().add("startDate");
            Label location = new Label(model.getLocation());
            location.getStyleClass().add("location");


            VBox infoCard = new VBox();
            VBox.setMargin(infoCard, new Insets(10, 0, 0, 0));
            Label memberCurr = new Label(userEvents.size() + " / " + model.getMaxMember());
            infoCard.getChildren().addAll(organizerFlow, memberCurr);
            vbox.getChildren().addAll(nameFlow, startDate, location, infoCard);
            pane.getChildren().addAll(icon, vbox);

            FXHistoryCard card = new FXHistoryCard(pane, true, model.getStatus());
            card.setDropShadow();
            card.setPrefHeight(380);
            card.setFxCardId(model.getId());

            if(model.isCancelled()){
                card.getStyleClass().add("cancel");
            }

            card.setOnCardClicked(event -> {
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



                VBox deatils = new VBox(15);
                deatils.getStyleClass().add("details");
                content.getChildren().add(deatils);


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
                Label startDateDeatil = new Label(FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().toString(model.getTime().getStart()) + " -> " + FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().toString(model.getTime().getEnd()));
                startDateDeatil.getStyleClass().add("startDateDetail");
                dateBox.getChildren().addAll(lbldate, startDateDeatil);

                VBox dateBox2 = new VBox();
                Label lbldate2 = new Label("Activity Time");
                lbldate2.getStyleClass().add("lbldate");
                Label startDateDeatil2 = new Label();
                if (forCalc.getTime().getStart() == LocalDateTime.MIN || forCalc.getTime().getEnd() == LocalDateTime.MAX) {
                    startDateDeatil2.setText("No Activity Found");
                } else {
                    startDateDeatil2.setText(FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().toString(forCalc.getTime().getStart()) + " -> " + FXUtils.getDefaultCsvFieldConverter().getLocalDateTimeStringConverter().toString(forCalc.getTime().getEnd()));
                }
                startDateDeatil2.getStyleClass().add("startDateDetail");
                dateBox2.getChildren().addAll(lbldate2, startDateDeatil2);

                VBox locationBox = new VBox();
                Label lbllocation = new Label("Location");
                lbllocation.getStyleClass().add("lbllocation");
                Label locationDeatil = new Label(model.getLocation());
                locationBox.getChildren().addAll(lbllocation, locationDeatil);

                ActivityCollection activityCollectionByEventId = new ActivityCollection();
                activityCollectionByEventId.addAll(activityCollection.getModelUnmodifiable().stream().filter(activity -> activity.getParentId().equals(model.getId())).toList());

                FXAgendaPane scrollAgenda = new FXAgendaPane(activityCollectionByEventId);

                if (activityCollectionByEventId.getModelUnmodifiable().isEmpty())
                    deatils.getChildren().addAll(nameDetailFlow, dateBox, dateBox2, locationBox, aboutBox, contactBox);
                else
                    deatils.getChildren().addAll(nameDetailFlow, dateBox, dateBox2, locationBox, aboutBox, contactBox, scrollAgenda);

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

                CSVReader<Event> csvReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getEvent());
                csvReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());

                modelCollection = new EventCollection();
                csvReader.exportAll(Event::new, modelCollection);

                CheckBox upComing = (CheckBox) getRoot().lookup("#upComingCheck");
                CheckBox onGoing = (CheckBox) getRoot().lookup("#onGoingCheck");
                CheckBox completed = (CheckBox) getRoot().lookup("#completedCheck");
                CheckBox cancelled = (CheckBox) getRoot().lookup("#cancelledCheck");

                upComing.setSelected(false);
                onGoing.setSelected(false);
                completed.setSelected(false);
                cancelled.setSelected(false);

                upComing.selectedProperty().addListener(new ChangeListener<Boolean>() {
                    @Override
                    public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                        upCom = t1;
                        try {
                            load();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                });

                onGoing.selectedProperty().addListener(new ChangeListener<Boolean>() {
                    @Override
                    public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                        onGo = t1;
                        try {
                            load();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                });

                completed.selectedProperty().addListener(new ChangeListener<Boolean>() {
                    @Override
                    public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                        complete = t1;
                        try {
                            load();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                });

                cancelled.selectedProperty().addListener(new ChangeListener<Boolean>() {
                    @Override
                    public void changed(ObservableValue<? extends Boolean> observableValue, Boolean aBoolean, Boolean t1) {
                        cancel = t1;
                        try {
                            load();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                });

                grid = (GridPane) getRoot().lookup("#gridCard");

                load();

                searchTextField.textProperty().addListener(new ChangeListener<String>() {
                    @Override
                    public void changed(ObservableValue<? extends String> observableValue, String string, String t1) {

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
