package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXTextField;


import cs211.project.controls.Status;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.geometry.Pos;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;

import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;


public class EventManager extends FXView {

    @Override
    public void initialize() {
        super.initialize();

        setRoot(new HBox());
        getRoot().setId("event-manager");

        //test
        DatePicker eventStart = new DatePicker();

        //eventManageDragAndDropBarPart

        HBox activityManageBar = new HBox();
        activityManageBar.setId("activity-manage-bar");

        VBox actDragBar = new VBox();
        actDragBar.setId("actDragBar");

        VBox actDropBar = new VBox();
        actDropBar.setId("actDropBar");

        VBox actDrag = new VBox();
        actDrag.setId("source");

        VBox actDrop = new VBox();
        actDrop.setId("target");

        HBox addBar = new HBox();
        addBar.setId("addBar");

        VBox rightBar = new VBox();
        rightBar.setId("right-bar");
        rightBar.setSpacing(20);

        VBox leftBar = new VBox();
        leftBar.setId("left-bar");
        leftBar.setAlignment(Pos.TOP_CENTER);
        leftBar.setSpacing(20);

        VBox descriptionBox = new VBox();
        descriptionBox.setId("description-box");

        VBox descriptionHeadBox = new VBox();
        descriptionHeadBox.setAlignment(Pos.BASELINE_LEFT);

        VBox saveDescriptionVBox = new VBox();
        saveDescriptionVBox.setAlignment(Pos.BASELINE_RIGHT);

        VBox coTeamButtonVBOx = new VBox();
        coTeamButtonVBOx.setAlignment(Pos.CENTER);

        HBox startTimeBox = new HBox();
        HBox.setHgrow(startTimeBox, Priority.ALWAYS);
        startTimeBox.setAlignment(Pos.CENTER);
        startTimeBox.setSpacing(10);

        HBox endTimeBox = new HBox();
        HBox.setHgrow(endTimeBox, Priority.ALWAYS);
        endTimeBox.setAlignment(Pos.CENTER);
        endTimeBox.setSpacing(10);




        addBar.setMinWidth(Region.USE_COMPUTED_SIZE);

        //scrollPane

        ScrollPane scrollPane_actDrag = new ScrollPane();
        scrollPane_actDrag.setId("scrollPaneActDrag");
        scrollPane_actDrag.setContent(actDrag);
        scrollPane_actDrag.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane_actDrag.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane_actDrag.setFitToWidth(true);
        scrollPane_actDrag.setFitToHeight(true);

        ScrollPane scrollPane_actDrop = new ScrollPane();
        scrollPane_actDrop.setId("scrollPaneActDrop");
        scrollPane_actDrop.setContent(actDrop);
        scrollPane_actDrop.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane_actDrop.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane_actDrop.setFitToWidth(true);
        scrollPane_actDrop.setFitToHeight(true);

        //headLabel

        Label head = new Label("Activity");
        actDrag.getChildren().add(head);
        head.setId("head");
        actDragBar.getChildren().add(head);
        actDragBar.getChildren().add(actDrag);

        Label head_target = new Label("Activity");
        actDrop.getChildren().add(head_target);
        head_target.setId("head_target");

        Label headDescription = new Label("Description");
        headDescription.setId("head-description");
        descriptionHeadBox.getChildren().add(headDescription);
        descriptionBox.getChildren().add(descriptionHeadBox);

        //icon

        Text iconAdd = GlyphsDude.createIcon(FontAwesomeIcon.PLUS, "1em");

        //Button

        FXButton addButton = new FXButton("", iconAdd,Status.DEFAULT);
        addButton.setId("add-button");

        FXButton saveButton = new FXButton("Save");
        saveButton.setId("save");

        FXButton coTeamButton = new FXButton("Manage co-team");
        coTeamButton.setId("co-team-button");

        saveDescriptionVBox.getChildren().add(saveButton);

        //TextField

        FXTextField actNameTextField = new FXTextField("Activity name");
        actNameTextField.setId("act-name-text-field");
        actNameTextField.setBoxWidth(50);


        TextArea descriptionTextField = new TextArea();
        descriptionTextField.setId("description-text-field");

        descriptionBox.getChildren().add(descriptionTextField);
        descriptionBox.getChildren().add(saveDescriptionVBox);
        descriptionBox.setSpacing(10);

        addBar.getChildren().add(addButton);

        actDragBar.getChildren().add(scrollPane_actDrag);
        actDragBar.getChildren().add(addBar);

        actDropBar.getChildren().add(head_target);
        actDropBar.getChildren().add(scrollPane_actDrop);

        activityManageBar.getChildren().add(actDragBar);
        activityManageBar.getChildren().add(actDropBar);



        rightBar.getChildren().add(activityManageBar);
        rightBar.getChildren().add(descriptionBox);
        VBox editDescription = new VBox();

        editDescription.setId("edit-description");



        //Label
        Label headEditStartDate = new Label("Start Date");
        Label headEditEndDate = new Label("End Date");




        //editInformationEventPart

        VBox manageEventBar = new VBox();
        manageEventBar.setId("manage-event-bar");


        VBox editNameBar = new VBox();
        editNameBar.setSpacing(1);
        VBox editStartDateTimeBar = new VBox();
        editStartDateTimeBar.setSpacing(1);
        VBox editEndDateTimeBar = new VBox();
        editEndDateTimeBar.setSpacing(1);
        VBox editLocationBar = new VBox();
        editLocationBar.setSpacing(1);
        VBox photo = new VBox();
        photo.setId("photo");
        VBox editMaxMemberBar = new VBox();
        editMaxMemberBar.setId("edit-max-member-bar");



        //testFiled
        FXTextField eventNameTextField = new FXTextField("Event name");
        eventNameTextField.setRegex("\\w+","Not allow special characters");
        eventNameTextField.setId("event-name");

        FXTextField maxMemberTextField = new FXTextField("Max member");
        maxMemberTextField.setId("max-member");

        FXTextField locationTextField = new FXTextField("Location");
        locationTextField.setId("location");

        locationTextField.setRegex("\\w+","Not allow special characters");
        DatePicker startDate = new DatePicker();
        startDate.setId("start-date");

        FXTextField startTimeTextField = new FXTextField("Start");
        startTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
        startTimeTextField.setId("start-time-text-field-view");
        startTimeTextField.setBoxWidth(90);


        DatePicker endDate = new DatePicker();
        endDate.setId("end-date");

        FXTextField endTimeTextField = new FXTextField("End");
        endTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
        endTimeTextField.setId("end-time-text-field-view");
        endTimeTextField.setBoxWidth(90);


        eventNameTextField.setBoxHeight(10);
        locationTextField.setBoxHeight(10);

        //button


        manageEventBar.setAlignment(Pos.TOP_CENTER);


        editNameBar.getChildren().add(eventNameTextField);

        editStartDateTimeBar.getChildren().add(headEditStartDate);
        editStartDateTimeBar.getChildren().add(startDate);

        editEndDateTimeBar.getChildren().add(headEditEndDate);
        editEndDateTimeBar.getChildren().add(endDate);

        editLocationBar.getChildren().add(locationTextField);

        editMaxMemberBar.getChildren().add(maxMemberTextField);
        startTimeBox.getChildren().add(editStartDateTimeBar);
        startTimeBox.getChildren().add(startTimeTextField);
        endTimeBox.getChildren().add(editEndDateTimeBar);
        endTimeBox.getChildren().add(endTimeTextField);


        manageEventBar.getChildren().add(photo);
        manageEventBar.getChildren().add(editNameBar);
        manageEventBar.getChildren().add(startTimeBox);
        manageEventBar.getChildren().add(endTimeBox);
        manageEventBar.getChildren().add(editLocationBar);
        manageEventBar.getChildren().add(editMaxMemberBar);
        manageEventBar.getChildren().add(coTeamButton);
        manageEventBar.setSpacing(10);
        leftBar.getChildren().add(manageEventBar);

        getRoot().getChildren().add(leftBar);
        getRoot().getChildren().add(rightBar);

    }
}
