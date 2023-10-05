package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXTextField;
import cs211.project.services.FXComponentRouter;
import javafx.geometry.Pos;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class EventManager extends FXView {

    @Override
    public void initialize() {
        setRoot(new VBox());
        getRoot().setId("event-manager-demo");


        HBox manageEventInformationVBox = new HBox();
        manageEventInformationVBox.setId("manage-event-information-vbox");
        manageEventInformationVBox.setSpacing(10);

        VBox manageBar = new VBox();
        manageBar.setId("manage-bar");
        manageBar.setAlignment(Pos.CENTER);

        VBox goButtonBox = new VBox();
        goButtonBox.setId("go-button-box");
        goButtonBox.setSpacing(5);
        goButtonBox.setAlignment(Pos.CENTER);

        manageBar.setSpacing(10);

        HBox textFieldVBox = new HBox();
        textFieldVBox.setId("text-field-vbox");
        textFieldVBox.setSpacing(10);

        HBox startDateTime = new HBox();
        startDateTime.setSpacing(10);
        HBox endDateTime = new HBox();
        endDateTime.setSpacing(10);


        VBox startDateRegisBox = new VBox();
        startDateRegisBox.setSpacing(10);

        VBox endDateRegisBox = new VBox();
        endDateRegisBox.setSpacing(10);

        HBox startEndDateTime = new HBox();
        HBox.setHgrow(startEndDateTime,Priority.ALWAYS);
        startDateTime.setAlignment(Pos.CENTER);
        endDateTime.setAlignment(Pos.CENTER);

        HBox startEndDateRegisTime = new HBox();
        HBox.setHgrow(startEndDateRegisTime,Priority.ALWAYS);


        VBox descriptionBox = new VBox();
        descriptionBox.setId("description-box");

        VBox saveVBox = new VBox();
        saveVBox.setAlignment(Pos.CENTER);
        saveVBox.setId("save-vbox");

        VBox descriptionHeadBox = new VBox();
        descriptionHeadBox.setAlignment(Pos.BASELINE_LEFT);

        HBox bottomBar = new HBox();
        bottomBar.setId("bottom-bar");
        HBox.setHgrow(bottomBar,Priority.ALWAYS);
        bottomBar.setSpacing(90);


        FXButton saveButton = new FXButton("Save");
        saveButton.setId("save-button");

        FXButton goToCoTeam = new FXButton("Team");
        goToCoTeam.setId("go-to-co-team");

        FXButton goToSchedule = new FXButton("Schedule and member");
        goToSchedule.setId("go-to-schedule");

        TextArea descriptionTextField = new TextArea();
        descriptionTextField.setId("description-text-field");


        VBox photoBox = new VBox();
        photoBox.setId("photo-box");
        VBox.setVgrow(photoBox,Priority.ALWAYS);
        photoBox.setAlignment(Pos.CENTER);

        VBox photo = new VBox();
        photo.setId("photo");

        VBox startDateBox = new VBox();
        VBox endDateBox = new VBox();


        Label startDateRegis = new Label("Start register");
        Label endDateRegis = new Label("End register");
        Label startDateHead = new Label("Start date");
        Label endDateHead = new Label("End date");
        Label descriptionHead = new Label("Description");

        FXTextField eventNameTextField = new FXTextField("Event name");
        eventNameTextField.setRegex("\\w+","Not allow special characters");
        eventNameTextField.setId("event-name");

        FXTextField maxMemberTextField = new FXTextField("Max member");
        maxMemberTextField.setId("max-member");

        FXTextField locationTextField = new FXTextField("Location");
        locationTextField.setId("location");

        FXTextField startTimeTextField = new FXTextField("Start");
        startTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
        startTimeTextField.setId("start-time-text-field-view");
        startTimeTextField.setBoxWidth(120);

        FXTextField endTimeTextField = new FXTextField("End");
        endTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
        endTimeTextField.setId("start-time-text-field-view");
        endTimeTextField.setBoxWidth(120);

        FXTextField startTimeRegisTextField = new FXTextField("Start");
        startTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
        startTimeTextField.setId("start-time-regis-text-field-view");
        startTimeTextField.setBoxWidth(120);

        FXTextField endTimeRegisTextField = new FXTextField("End");
        endTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
        endTimeTextField.setId("start-time-regis-text-field-view");
        endTimeTextField.setBoxWidth(120);

        locationTextField.setRegex("\\w+","Not allow special characters");
        DatePicker startDate = new DatePicker();
        startDate.setId("start-date");

        DatePicker startRegisDate = new DatePicker();
        startRegisDate.setId("start-regis-date");

        DatePicker endRegisDate = new DatePicker();
        endRegisDate.setId("end-regis-date");


        goButtonBox.getChildren().add(goToSchedule);
        goButtonBox.getChildren().add(goToCoTeam);


        descriptionBox.getChildren().add(descriptionHead);
        descriptionBox.getChildren().add(descriptionTextField);
        descriptionBox.setSpacing(5);


        DatePicker endDate = new DatePicker();
        endDate.setId("end-date");

        startDateBox.getChildren().add(startDateHead);
        startDateBox.getChildren().add(startDate);

        endDateBox.getChildren().add(endDateHead);
        endDateBox.getChildren().add(endDate);

        startDateRegisBox.getChildren().add(startDateRegis);
        startDateRegisBox.getChildren().add(startRegisDate);

        endDateRegisBox.getChildren().add(endDateRegis);
        endDateRegisBox.getChildren().add(endRegisDate);


        textFieldVBox.getChildren().add(eventNameTextField);
        textFieldVBox.getChildren().add(locationTextField);
        textFieldVBox.getChildren().add(maxMemberTextField);

        startDateTime.getChildren().add(startDateBox);
        startDateTime.getChildren().add(startTimeTextField);

        endDateTime.getChildren().add(endDateBox);
        endDateTime.getChildren().add(endTimeTextField);

        startEndDateTime.getChildren().add(startDateTime);
        startEndDateTime.getChildren().add(endDateTime);
        startEndDateTime.setSpacing(5);

        startEndDateRegisTime.getChildren().add(startDateRegisBox);
        startEndDateRegisTime.getChildren().add(startTimeRegisTextField);
        startEndDateRegisTime.getChildren().add(endDateRegisBox);
        startEndDateRegisTime.getChildren().add(endTimeRegisTextField);
        photoBox.setAlignment(Pos.CENTER);

        startEndDateRegisTime.setSpacing(10);

        photoBox.getChildren().add(photo);

        manageBar.getChildren().add(textFieldVBox);
        manageBar.getChildren().add(startEndDateTime);
        manageBar.getChildren().add(startEndDateRegisTime);

        saveVBox.getChildren().add(saveButton);


        manageEventInformationVBox.getChildren().add(photoBox);
        manageEventInformationVBox.getChildren().add(manageBar);

        bottomBar.getChildren().add(descriptionBox);
        bottomBar.getChildren().add(goButtonBox);

        getRoot().getChildren().add(manageEventInformationVBox);
        getRoot().getChildren().add(bottomBar);
        getRoot().getChildren().add(saveVBox);





    }
}
