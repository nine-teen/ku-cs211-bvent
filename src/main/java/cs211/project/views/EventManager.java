package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXTextField;


import cs211.project.controls.Status;
import cs211.project.services.FXComponentLoader;
import de.jensd.fx.glyphs.GlyphIcon;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.geometry.Pos;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;

import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;


public class EventManager extends FXView {

    @Override
    public void initialize() {

        root = new HBox();
        root.setId("event-manager");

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


        addBar.setMinWidth(Region.USE_COMPUTED_SIZE);

        //scrollPane

        ScrollPane scrollPane_actDrag = new ScrollPane();
        scrollPane_actDrag.setId("scrollPaneActDrag");
        scrollPane_actDrag.setContent(actDrag);
        scrollPane_actDrag.setFitToWidth(true);

        ScrollPane scrollPane_actDrop = new ScrollPane();
        scrollPane_actDrop.setId("scrollPaneActDrop");
        scrollPane_actDrop.setContent(actDrop);
        scrollPane_actDrop.setFitToWidth(true);

        //headLabel

        Label head = new Label("Activity");
        actDrag.getChildren().add(head);
        head.setId("head");
        actDragBar.getChildren().add(head);
        actDragBar.getChildren().add(actDrag);

        Label head_target = new Label("Activity");
        actDrop.getChildren().add(head_target);
        head_target.setId("head_target");

        //Button

        FXButton addButton = new FXButton("Add", Status.DEFAULT);
        addButton.setId("add-button");

        FXButton saveButton = new FXButton("Save");
        saveButton.setId("save-button");





        //TextField

        FXTextField actNameTextField = new FXTextField("Activity name");
        actNameTextField.setId("act-name-text-field");
        actNameTextField.setBoxWidth(50);


        addBar.getChildren().add(actNameTextField);
        addBar.getChildren().add(addButton);

        actDragBar.getChildren().add(scrollPane_actDrag);
        actDragBar.getChildren().add(addBar);

        actDropBar.getChildren().add(head_target);
        actDropBar.getChildren().add(scrollPane_actDrop);
        actDropBar.getChildren().add(saveButton);

        activityManageBar.getChildren().add(actDragBar);
        activityManageBar.getChildren().add(actDropBar);


        //Label
        Label headEditName = new Label("Edit name");
        Label headEditStartDate = new Label("Start Date");
        Label headEditEndDate = new Label("End Date");
        Label headEditLocation = new Label("Location");



        //editInformationEventPart

        VBox manageEventBar = new VBox();
        manageEventBar.setId("manage-event-bar");


        VBox editNameBar = new VBox();
        editNameBar.setSpacing(1);
        VBox editStartTimeBar = new VBox();
        editStartTimeBar.setSpacing(1);
        VBox editEndTimeBar = new VBox();
        editEndTimeBar.setSpacing(1);
        VBox editLocationBar = new VBox();
        editLocationBar.setSpacing(1);

        HBox profileEdit = new HBox();

        Circle photo = new Circle(20);

        //testFiled
        FXTextField eventName = new FXTextField("Event name");
        eventName.setRegex("\\w+","Not allow special characters");
        eventName.setId("event-name");
        FXTextField location = new FXTextField("Location");
        location.setId("location");
        location.setRegex("\\w+","Not allow special characters");
        DatePicker startTime = new DatePicker();
        startTime.setId("start-time");
        DatePicker endTime = new DatePicker();
        endTime.setId("end-time");

        eventName.setBoxHeight(10);
        location.setBoxHeight(10);

        //button
        FXButton doneButton = new FXButton("Done");
        doneButton.setId("done-button");
        manageEventBar.setAlignment(Pos.TOP_CENTER);


        editNameBar.getChildren().add(headEditName);
        editNameBar.getChildren().add(eventName);

        editStartTimeBar.getChildren().add(headEditStartDate);
        editStartTimeBar.getChildren().add(startTime);

        editEndTimeBar.getChildren().add(headEditEndDate);
        editEndTimeBar.getChildren().add(endTime);

        editLocationBar.getChildren().add(headEditLocation);
        editLocationBar.getChildren().add(location);


        profileEdit.getChildren().add(photo);
        profileEdit.getChildren().add(editNameBar);

        manageEventBar.getChildren().add(profileEdit);
        manageEventBar.getChildren().add(editStartTimeBar);
        manageEventBar.getChildren().add(editEndTimeBar);
        manageEventBar.getChildren().add(editLocationBar);
        manageEventBar.getChildren().add(doneButton);
        manageEventBar.setSpacing(20);




        root.getChildren().add(manageEventBar);
        root.getChildren().add(activityManageBar);

    }
}
