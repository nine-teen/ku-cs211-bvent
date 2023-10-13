package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXAgendaPane;
import cs211.project.controls.FXCard;
import cs211.project.controls.FXHistoryCard;
import cs211.project.cs211661project.BVent;
import cs211.project.models.*;
import cs211.project.models.collection.*;
import cs211.project.services.CSVReader;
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

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

public class CoTeamHistoryController extends FXController {
    private EventCollection modelCollection;
    private GridPane grid;
    private String search = "";
    private boolean upCom;
    private boolean onGo;
    private boolean complete;
    private boolean cancel;

    private CoTeamCollection coTeamCollection;
    private EventCollection eventCollection;
    private UserCoTeamCollection userCoTeamCollection;

    private void load() throws IOException {
        grid.getChildren().clear();

        int col = 0;
        int row = 0;


        CSVReader<Activity> activityCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getActivity());
        activityCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
        ActivityCollection activityCollection = new ActivityCollection();
        activityCSVReader.exportAll(Activity::new, activityCollection);

        CoTeamCollection collection = new CoTeamCollection();
        collection.addAll(userCoTeamCollection.getModelUnmodifiable().stream().filter(userCoTeam -> userCoTeam.getId().getUsername().equals(BVent.getProperty().getUsername())).map(userCoTeam -> coTeamCollection.find(userCoTeam.getId().getCoTeamId())).filter(coTeam -> coTeam.getName().toLowerCase().contains(search.toLowerCase())).sorted(((o1, o2) -> o2.getTime().getStart().compareTo(o1.getTime().getStart()))).toList());
        CoTeamCollection tmp = new CoTeamCollection();
        tmp.addAll(collection.getModelUnmodifiable());

        if (onGo || upCom || complete || cancel) {
            tmp.clear();
            if (onGo) {
                tmp.addAll(collection.getModelUnmodifiable().stream().filter(coTeam -> coTeam.getStatus() == Event.Status.ONGOING && !eventCollection.find(coTeam.getEventId()).isCancelled()).toList());
            }
            if (upCom) {
                tmp.addAll(collection.getModelUnmodifiable().stream().filter(coTeam -> coTeam.getStatus() == Event.Status.UPCOMING && !eventCollection.find(coTeam.getEventId()).isCancelled()).toList());
            }
            if (complete) {
                tmp.addAll(collection.getModelUnmodifiable().stream().filter(coTeam -> coTeam.getStatus() == Event.Status.COMPLETED && !eventCollection.find(coTeam.getEventId()).isCancelled()).toList());
            }
            if (cancel) {
                tmp.addAll(collection.getModelUnmodifiable().stream().filter(coTeam -> eventCollection.find(coTeam.getEventId()).isCancelled()).toList());
            }
        }

        for (CoTeam coTeam : tmp.getModelUnmodifiable()) {
            List<UserCoTeam> userCoTeams = userCoTeamCollection.getModelUnmodifiable().stream().filter(userCoTeam -> userCoTeam.getId().getCoTeamId().equals(coTeam.getId())).toList();


            ActivityCollection forCalc = new ActivityCollection();
            forCalc.addAll(activityCollection.getModelUnmodifiable().stream().filter(activity -> activity.getParentId().equals(coTeam.getId())).toList());

            LocalDateTime now = LocalDateTime.now();
            if (now.isBefore(forCalc.getTime().getStart()))
                coTeam.setStatus(Event.Status.UPCOMING);
            else if (now.isAfter(forCalc.getTime().getEnd())) {
                coTeam.setStatus(Event.Status.COMPLETED);
            } else {
                coTeam.setStatus(Event.Status.ONGOING);
            }

            VBox pane = new VBox(5);
            VBox vbox = new VBox(5);
            vbox.setPadding(new Insets(15));
            Text nameText = new Text(coTeam.getName());
            nameText.getStyleClass().add("nameText");
            TextFlow nameFlow = new TextFlow(nameText);

            Label startDate = new Label();
            if (forCalc.getTime().getStart() == LocalDateTime.MIN || forCalc.getTime().getEnd() == LocalDateTime.MAX) {
                startDate.setText("No Activity Found");
            } else {
                startDate.setText(forCalc.getTime().getStart().toLocalDate().toString() + " -> " + forCalc.getTime().getEnd().toLocalDate());
            }
            startDate.getStyleClass().add("startDate");

            Label eventParent = new Label(eventCollection.find(coTeam.getEventId()).getName());


            VBox infoCard = new VBox();
            VBox.setMargin(infoCard, new Insets(10, 0, 0, 0));
            Label memberCurr = new Label(userCoTeams.size() + " / " + coTeam.getMaxMember());
            infoCard.getChildren().addAll(memberCurr);
            vbox.getChildren().addAll(nameFlow, eventParent, startDate, infoCard);
            pane.getChildren().addAll(vbox);

            FXHistoryCard card = new FXHistoryCard(pane, true, coTeam.getStatus());
            card.setDropShadow();
            card.setPrefHeight(180);
            card.setFxCardId(coTeam.getId());

            if (eventCollection.find(coTeam.getEventId()).isCancelled()) {
                card.getStyleClass().add("cancel");
            }

            if (!eventCollection.find(coTeam.getEventId()).isCancelled())
                card.setOnMouseClicked(mouseEvent -> FXComponentRouter.set("coTeamInformation", FXComponentRouter.Layout.CENTER, new CoTeamController.Data(coTeam.getEventId(), coTeam.getId())));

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

                CSVReader<Event> eventCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getEvent());
                eventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());
                eventCollection = new EventCollection();
                eventCSVReader.exportAll(Event::new, eventCollection);
                eventCSVReader.close();

                CSVReader<UserCoTeam> userCoTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
                userCoTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
                userCoTeamCollection = new UserCoTeamCollection();
                userCoTeamCSVReader.exportAll(UserCoTeam::new, userCoTeamCollection);
                userCoTeamCSVReader.close();


                CSVReader<CoTeam> coTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getCoTeam());
                coTeamCollection = new CoTeamCollection();
                coTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getCoTeamCSVFields());
                coTeamCSVReader.exportAll(CoTeam::new, coTeamCollection);
                coTeamCSVReader.close();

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
