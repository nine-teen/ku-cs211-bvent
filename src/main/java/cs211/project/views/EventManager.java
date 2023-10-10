package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import javafx.geometry.Pos;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

public class EventManager extends FXView {

    @Override
    public void initialize() {
        setRoot(new VBox());
        getRoot().setId("event-manager");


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

        VBox startDateRegisBox = new VBox();
        startDateRegisBox.setSpacing(10);

        VBox endDateRegisBox = new VBox();
        endDateRegisBox.setSpacing(10);

        HBox startEndDateRegisTime = new HBox();
        HBox.setHgrow(startEndDateRegisTime,Priority.ALWAYS);

        VBox descriptionBox = new VBox();
        descriptionBox.setId("description-box");

        HBox saveVBox = new HBox();
        saveVBox.setAlignment(Pos.BASELINE_RIGHT);
        saveVBox.setId("save-vbox");

        HBox deletedHBox = new HBox();
        deletedHBox.setAlignment(Pos.BASELINE_LEFT);
        HBox.setHgrow(deletedHBox,Priority.ALWAYS);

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

        FXButton deletedButton = new FXButton("Delete");
        deletedButton.setId("deletedButton");
        deletedButton.setStatus(Status.DANGER);


        TextArea descriptionTextField = new TextArea();
        descriptionTextField.setId("description-text-field");

        FXButton editPhotoButton = new FXButton("edit photo");
        editPhotoButton.setId("editPhotoButton");


        VBox photoBox = new VBox();
        photoBox.setId("photo-box");
        VBox.setVgrow(photoBox,Priority.ALWAYS);
        photoBox.setAlignment(Pos.CENTER);

        Rectangle photo = new Rectangle();
        photo.setWidth(250);
        photo.setHeight(150);
        photo.setArcHeight(10);
        photo.setArcWidth(10);
        photo.setId("photo");
        photo.setFill(null);

        Label startDateRegis = new Label("Start register");
        Label endDateRegis = new Label("End register");
        Label descriptionHead = new Label("Description");

        FXTextField eventNameTextField = new FXTextField("Event name");
        eventNameTextField.setRegex("\\w+","Not allow special characters.");
        eventNameTextField.setId("event-name");

        FXTextField maxMemberTextField = new FXTextField("Max member");
        maxMemberTextField.setRegex("\\d+", "Number only");
        maxMemberTextField.setId("max-member");

        FXTextField locationTextField = new FXTextField("Location");
        locationTextField.setId("location");

        FXTextField startTimeRegisTextField = new FXTextField("Start");
        startTimeRegisTextField.setRegex("\\d{1,2}:\\d{1,2}","ex.00:00");
        startTimeRegisTextField.setId("start-time-regis-text-field-view");
        startTimeRegisTextField.setBoxWidth(120);

        FXTextField endTimeRegisTextField = new FXTextField("End");
        endTimeRegisTextField.setRegex("\\d{1,2}:\\d{1,2}","ex.00:00");
        endTimeRegisTextField.setId("end-time-regis-text-field-view");
        endTimeRegisTextField.setBoxWidth(120);

        locationTextField.setRegex("\\w+","Not allow special characters.");

        DatePicker startRegisDate = new DatePicker();
        startRegisDate.setId("start-regis-date");

        DatePicker endRegisDate = new DatePicker();
        endRegisDate.setId("end-regis-date");


        goButtonBox.getChildren().add(goToSchedule);
        goButtonBox.getChildren().add(goToCoTeam);


        descriptionBox.getChildren().add(descriptionHead);
        descriptionBox.getChildren().add(descriptionTextField);
        descriptionBox.setSpacing(5);

        startDateRegisBox.getChildren().add(startDateRegis);
        startDateRegisBox.getChildren().add(startRegisDate);

        endDateRegisBox.getChildren().add(endDateRegis);
        endDateRegisBox.getChildren().add(endRegisDate);


        textFieldVBox.getChildren().add(eventNameTextField);
        textFieldVBox.getChildren().add(locationTextField);
        textFieldVBox.getChildren().add(maxMemberTextField);

        startEndDateRegisTime.getChildren().add(startDateRegisBox);
        startEndDateRegisTime.getChildren().add(startTimeRegisTextField);
        startEndDateRegisTime.getChildren().add(endDateRegisBox);
        startEndDateRegisTime.getChildren().add(endTimeRegisTextField);
        photoBox.setAlignment(Pos.CENTER);

        startEndDateRegisTime.setSpacing(10);

        photoBox.getChildren().add(photo);
        photoBox.getChildren().add(editPhotoButton);
        photoBox.setSpacing(10);

        manageBar.getChildren().add(textFieldVBox);
        manageBar.getChildren().add(startEndDateRegisTime);

        deletedHBox.getChildren().add(deletedButton);

        saveVBox.getChildren().add(deletedHBox);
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
