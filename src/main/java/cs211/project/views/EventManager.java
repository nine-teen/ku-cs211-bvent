package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXTextField;


import de.jensd.fx.glyphs.GlyphIcon;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;


public class EventManager extends FXView {

    @Override
    public void initialize() {

        root = new HBox();
        root.setId("event-manager");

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

        FXButton addButton = new FXButton("Add", FXButton.State.DEFAULT);
        addButton.getRoot().setId("add-button");



        //TextField

        FXTextField actNameTextField = new FXTextField("Activity name");
        actNameTextField.getRoot().setId("act-name-text-field");

        addBar.getChildren().add(actNameTextField.getRoot());
        addBar.getChildren().add(addButton.getRoot());

        actDragBar.getChildren().add(scrollPane_actDrag);
        actDragBar.getChildren().add(addBar);

        actDropBar.getChildren().add(head_target);
        actDropBar.getChildren().add(scrollPane_actDrop);

        activityManageBar.getChildren().add(actDragBar);
        activityManageBar.getChildren().add(actDropBar);

        VBox test = new VBox();
        test.getChildren().add(new Label("test"));

        //Label
        Label headEditName = new Label("Edit name");
        Label headEditDate = new Label("Date");
        Label headEditLocation = new Label("Location");



        //editInformationEventPart

        VBox manageEventInformation = new VBox();
        manageEventInformation.setId("manage-event-information");
        manageEventInformation.setSpacing(10);

        HBox editEventNameBar = new HBox();
        editEventNameBar.setId("edit-event-name-bar");
        editEventNameBar.setSpacing(5);

        HBox editEventDateBar = new HBox();
        editEventDateBar.setId("edit-event-date-bar");
        editEventDateBar.setSpacing(5);

        HBox editEventLocationBar = new HBox();
        editEventLocationBar.setId("edit-event-location-bar");
        editEventLocationBar.setSpacing(5);

        VBox editNameEventVBox = new VBox();
        editNameEventVBox.setId("edit-name-event-vbox");
        editNameEventVBox.setSpacing(8);

        VBox editDateVBox = new VBox();
        editDateVBox.setId("edit-date-vbox");
        editDateVBox.setSpacing(8);

        VBox editLocationVBox = new VBox();
        editLocationVBox.setId("edit-location-vbox");
        editDateVBox.setSpacing(8);

        //button

        FXButton editEventNameButton = new FXButton("Event name", FXButton.State.DEFAULT);
        FXButton editDateButton = new FXButton("Date", FXButton.State.DEFAULT);
        FXButton editLocationButton = new FXButton("Location", FXButton.State.DEFAULT);
        FXButton saveButton = new FXButton("Done", FXButton.State.DANGER);


        //textField

        FXTextField eventNameTextField = new FXTextField("Event name");
        FXTextField eventDateTextField = new FXTextField("Date");
        FXTextField eventLocationTextField = new FXTextField("Location");

        //text

        Text dateIcon = GlyphsDude.createIcon(FontAwesomeIcon.CALENDAR);
        Text locationIcon = GlyphsDude.createIcon(FontAwesomeIcon.LOCATION_ARROW);

        //add

        editEventNameBar.getChildren().add(eventNameTextField.getRoot());
        editEventNameBar.getChildren().add(editEventNameButton.getRoot());

        editEventDateBar.getChildren().add(dateIcon);
        editEventDateBar.getChildren().add(eventDateTextField.getRoot());
        editEventDateBar.getChildren().add(editDateButton.getRoot());

        editEventLocationBar.getChildren().add(locationIcon);
        editEventLocationBar.getChildren().add(eventLocationTextField.getRoot());
        editEventLocationBar.getChildren().add(editLocationButton.getRoot());


        editNameEventVBox.getChildren().add(headEditName);
        editNameEventVBox.getChildren().add(editEventNameBar);

        editDateVBox.getChildren().add(headEditDate);
        editDateVBox.getChildren().add(editEventDateBar);

        editLocationVBox.getChildren().add(headEditLocation);
        editLocationVBox.getChildren().add(editEventLocationBar);

        manageEventInformation.getChildren().add(editNameEventVBox);
        manageEventInformation.getChildren().add(editDateVBox);
        manageEventInformation.getChildren().add(editLocationVBox);



        root.getChildren().add(activityManageBar);

    }
}
