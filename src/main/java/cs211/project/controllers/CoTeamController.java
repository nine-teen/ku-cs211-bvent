package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXAgendaPane;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXCard;
import cs211.project.controls.Status;
import cs211.project.cs211661project.BVent;
import cs211.project.models.*;
import cs211.project.models.collection.*;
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
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.util.Duration;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

public class CoTeamController extends FXController {

    private EventCollection modelCollection;
    private GridPane grid;


    public record Data(String eventId, String coTeamId) {
    }

    @Override
    public void initialize() {
        super.initialize();
        Platform.runLater(() -> {
            try {
                if (getData() != null && getData() instanceof String eventId) {
                    TextField searchTextField = (TextField) getRoot().lookup("#searchTextField");
                    searchTextField.clear();

                    CSVReader<CoTeam> coTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getCoTeam());
                    CoTeamCollection coTeamCollection = new CoTeamCollection();
                    coTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getCoTeamCSVFields());
                    coTeamCSVReader.exportAll(CoTeam::new, coTeamCollection);
                    coTeamCSVReader.close();

                    grid = (GridPane) getRoot().lookup("#gridCard");
                    grid.getChildren().clear();

                    int col = 0;
                    int row = 0;

                    CSVReader<Activity> activityCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getActivity());
                    activityCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
                    ActivityCollection activityCollection = new ActivityCollection();
                    activityCSVReader.exportAll(Activity::new, activityCollection);

                    for (CoTeam coTeam : coTeamCollection.getModelUnmodifiable().stream().filter(coTeam -> coTeam.getEventId().equals(eventId)).toList()) {
                        CSVReader<UserCoTeam> userCoTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
                        userCoTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
                        UserCoTeamCollection userCoTeamCollection = new UserCoTeamCollection();
                        userCoTeamCSVReader.exportAll(UserCoTeam::new, userCoTeamCollection);
                        userCoTeamCSVReader.close();

                        List<UserCoTeam> userCoTeams = userCoTeamCollection.getModelUnmodifiable().stream().filter(userCoTeam -> userCoTeam.getId().getCoTeamId().equals(coTeam.getId())).toList();

                        VBox pane = new VBox(5);
                        VBox vbox = new VBox(5);
                        vbox.setPadding(new Insets(15));
                        Text nameText = new Text(coTeam.getName());
                        nameText.getStyleClass().add("nameText");
                        TextFlow nameFlow = new TextFlow(nameText);

                        Label startDate = new Label(coTeam.getTime().getStart().format(FXUtils.getDefaultDateTimeFormatter().getDateTimeFormatter()));
                        startDate.getStyleClass().add("startDate");


                        VBox infoCard = new VBox();
                        VBox.setMargin(infoCard, new Insets(10, 0, 0, 0));
                        Label memberCurr = new Label(userCoTeams.size() + " / " + coTeam.getMaxMember());
                        infoCard.getChildren().addAll(memberCurr);
                        vbox.getChildren().addAll(nameFlow, startDate, infoCard);
                        pane.getChildren().addAll(vbox);

                        FXCard card = new FXCard(pane, true);
                        card.setDropShadow();
                        card.setPrefHeight(180);
                        card.setFxCardId(coTeam.getId());

                        card.setOnMouseClicked(mouseEvent -> FXComponentRouter.set("coTeamInformation", FXComponentRouter.Layout.CENTER, new CoTeamController.Data(eventId, coTeam.getId())));

                        if (col == 3) {
                            col = 0;
                            row++;
                        }

                        grid.add(card, col++, row);
                    }

                    searchTextField.textProperty().addListener((observableValue, s, t1) -> {
                        CSVReader<CoTeam> coTeamCSVReader1 = null;
                        try {
                            coTeamCSVReader1 = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getCoTeam());
                            CoTeamCollection coTeamCollection1 = new CoTeamCollection();
                            coTeamCSVReader1.getFields().addAll(FXUtils.getDefaultModelCsvField().getCoTeamCSVFields());
                            coTeamCSVReader1.exportAll(CoTeam::new, coTeamCollection1);
                            coTeamCSVReader1.close();

                            grid = (GridPane) getRoot().lookup("#gridCard");
                            grid.getChildren().clear();

                            int col1 = 0;
                            int row1 = 0;

                            CSVReader<Activity> activityCSVReader1 = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getActivity());
                            activityCSVReader1.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
                            ActivityCollection activityCollection1 = new ActivityCollection();
                            activityCSVReader1.exportAll(Activity::new, activityCollection1);

                            for (CoTeam coTeam : coTeamCollection1.getModelUnmodifiable().stream().filter(coTeam -> coTeam.getEventId().equals(eventId) && coTeam.getName().toLowerCase().contains(t1.toLowerCase())).toList()) {
                                CSVReader<UserCoTeam> userCoTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
                                userCoTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
                                UserCoTeamCollection userCoTeamCollection = new UserCoTeamCollection();
                                userCoTeamCSVReader.exportAll(UserCoTeam::new, userCoTeamCollection);
                                userCoTeamCSVReader.close();

                                List<UserCoTeam> userCoTeams = userCoTeamCollection.getModelUnmodifiable().stream().filter(userCoTeam -> userCoTeam.getId().getCoTeamId().equals(coTeam.getId())).toList();

                                VBox pane = new VBox(5);
                                VBox vbox = new VBox(5);
                                vbox.setPadding(new Insets(15));
                                Text nameText = new Text(coTeam.getName());
                                nameText.getStyleClass().add("nameText");
                                TextFlow nameFlow = new TextFlow(nameText);

                                Label startDate = new Label(coTeam.getTime().getStart().format(FXUtils.getDefaultDateTimeFormatter().getDateTimeFormatter()));
                                startDate.getStyleClass().add("startDate");


                                VBox infoCard = new VBox();
                                VBox.setMargin(infoCard, new Insets(10, 0, 0, 0));
                                Label memberCurr = new Label(userCoTeams.size() + " / " + coTeam.getMaxMember());
                                infoCard.getChildren().addAll(memberCurr);
                                vbox.getChildren().addAll(nameFlow, startDate, infoCard);
                                pane.getChildren().addAll(vbox);

                                FXCard card = new FXCard(pane, true);
                                card.setDropShadow();
                                card.setPrefHeight(380);
                                card.setFxCardId(coTeam.getId());

                                card.setOnMouseClicked(mouseEvent -> FXComponentRouter.set("coTeamInformation", FXComponentRouter.Layout.CENTER, new CoTeamController.Data(eventId, coTeam.getId())));

                                if (col1 == 3) {
                                    col1 = 0;
                                    row1++;
                                }

                                grid.add(card, col1++, row1);
                            }
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });
                }


            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        });

    }
}
