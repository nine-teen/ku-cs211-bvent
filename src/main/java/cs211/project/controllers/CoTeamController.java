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

    private String search = "";


    public record Data(String eventId, String coTeamId) {
    }

    private void load(String eventId) throws IOException {
        grid.getChildren().clear();

        int col = 0;
        int row = 0;


        UserBlackListCollection userBlackListCollection = new UserBlackListCollection();
        CSVReader<UserBlackList> userBlackListCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserBlackList());
        userBlackListCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserBlackListCSVFields());
        userBlackListCSVReader.exportAll(UserBlackList::new, userBlackListCollection);
        userBlackListCSVReader.close();

        CSVReader<CoTeam> coTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getCoTeam());
        CoTeamCollection tmp = new CoTeamCollection();
        coTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getCoTeamCSVFields());
        coTeamCSVReader.exportAll(CoTeam::new, tmp);
        coTeamCSVReader.close();
        CoTeamCollection coTeamCollection = new CoTeamCollection();
        coTeamCollection.addAll(tmp.getModelUnmodifiable().stream().filter(coTeam -> userBlackListCollection.find(new UserBlackList.UserBlackListId(BVent.getProperty().getUsername(), coTeam.getId())) == null).toList());

        CSVReader<Activity> activityCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getActivity());
        activityCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
        ActivityCollection activityCollection = new ActivityCollection();
        activityCSVReader.exportAll(Activity::new, activityCollection);

        CoTeamCollection coTeamCollectionFilter = new CoTeamCollection();
        if (search.isEmpty()) {
            coTeamCollectionFilter.addAll(coTeamCollection.getModelUnmodifiable());
        } else {
            coTeamCollectionFilter.addAll(coTeamCollection.getModelUnmodifiable().stream().filter(coTeam -> coTeam.getName().toLowerCase().contains(search.toLowerCase())).toList());
        }

        for (CoTeam coTeam : coTeamCollectionFilter.getModelUnmodifiable().stream().filter(coTeam -> coTeam.getEventId().equals(eventId)).toList()) {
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

            Label startDate = new Label(coTeam.getTime().getStart().toLocalDate().toString() + " -> " + coTeam.getTime().getEnd().toLocalDate().toString());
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
    }

    @Override
    public void initialize() {
        super.initialize();
        Platform.runLater(() -> {
            try {
                if (getData() != null && getData() instanceof String eventId) {
                    TextField searchTextField = (TextField) getRoot().lookup("#searchTextField");
                    searchTextField.clear();


                    grid = (GridPane) getRoot().lookup("#gridCard");
                    load(eventId);

                    searchTextField.textProperty().addListener((observableValue, s, t1) -> {

                        search = t1;
                        try {
                            load(eventId);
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
