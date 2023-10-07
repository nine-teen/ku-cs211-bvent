package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXCard;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.models.Activity;
import cs211.project.models.Event;
import cs211.project.models.Interval;
import cs211.project.services.FXComponentRouter;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class EventManagerController extends FXController {
    private DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public LocalDateTime tranToLocalDateTime(String date, String time) {
        return LocalDateTime.parse(date + " " + time, format);

    }

    public void initialize() {

        FXTextField eventName = (FXTextField) getRoot().lookup("#event-name") ;
        FXTextField location = (FXTextField) getRoot().lookup("#location");
        FXTextField startTimeTextField = (FXTextField) getRoot().lookup("#start-time-text-field-view");
        FXTextField endTimeTextField = (FXTextField) getRoot().lookup("#end-time-text-field-view");
        FXTextField maxMemberTextField = (FXTextField) getRoot().lookup("#max-member");
        FXTextField startTimeRegisTextFieldView = (FXTextField) getRoot().lookup("#start-time-regis-text-field-view");
        FXTextField endTimeRegisTextField = (FXTextField) getRoot().lookup("#end-time-regis-text-field-view");

        TextArea description = (TextArea) getRoot().lookup("#description-text-field");


        DatePicker start = (DatePicker) getRoot().lookup("#start-date");
        DatePicker end = (DatePicker) getRoot().lookup("#end-date");
        DatePicker startRegis = (DatePicker) getRoot().lookup("#start-regis-date");
        DatePicker endRegis = (DatePicker) getRoot().lookup("#end-regis-date");

        FXButton saveButton = (FXButton) getRoot().lookup("#save-button");

        LocalDateTime x = LocalDateTime.of(1986, Month.APRIL, 8, 12, 30);
        LocalDateTime y = LocalDateTime.of(1999,Month.JANUARY,5,12,40);

        Event event = new Event("101","Somchai","pool","Event","Swimming",5,new Interval<>(x, y));

        Integer maxMember = event.getMaxMember();
        eventName.setText(event.getName());
        location.setText(event.getLocation());
        maxMemberTextField.setText(maxMember.toString());
        startRegis.setValue(event.getTime().getStart().toLocalDate());
        endRegis.setValue(event.getTime().getEnd().toLocalDate());
        startTimeRegisTextFieldView.setText(event.getTime().getStart().toLocalTime().toString());
        endTimeRegisTextField.setText(event.getTime().getEnd().toLocalTime().toString());
        description.setText(event.getDescription());




        saveButton.setOnMouseClicked(mouseEvent -> {

            if (eventName.getTextField().getText().isEmpty() || location.getTextField().getText().isEmpty() || startTimeTextField.getTextField().getText().isEmpty() || endTimeTextField.getTextField().getText().isEmpty() || start.getValue().isAfter(end.getValue()) || maxMemberTextField.getTextField().getText().isEmpty() || startTimeRegisTextFieldView.getTextField().getText().isEmpty() || endTimeRegisTextField.getTextField().getText().isEmpty() || startRegis.getValue().isAfter(endRegis.getValue()) || start.getValue().toString().isEmpty() || end.getValue().toString().isEmpty() || startRegis.getValue().toString().isEmpty() || endRegis.getValue().toString().isEmpty() || description.getText().isEmpty()) {
                saveButton.setStatus(Status.DANGER);
            } else {
                LocalDateTime startDateTime = tranToLocalDateTime(startRegis.getValue().toString(),startTimeRegisTextFieldView.getTextField().getText());
                LocalDateTime endDateTime = tranToLocalDateTime(endRegis.getValue().toString(),endTimeRegisTextField.getTextField().getText());
                LocalDateTime startDateTimeRegis = tranToLocalDateTime(startRegis.getValue().toString(),startTimeRegisTextFieldView.getTextField().getText());
                LocalDateTime endDateTimeRegis = tranToLocalDateTime(endRegis.getValue().toString(),endTimeRegisTextField.getTextField().getText());
                if(startDateTime.isAfter(endDateTime) || endDateTime.isBefore(startDateTime) || startDateTimeRegis.isAfter(startDateTime) || endDateTimeRegis.isAfter(endDateTime)){
                    saveButton.setStatus(Status.DANGER);
                }else{
                    Integer maxMemberTemp = Integer.parseInt(maxMemberTextField.getTextField().getText());
                    event.setName(eventName.getTextField().getText());
                    event.setLocation(location.getTextField().getText());
                    event.setDescription(description.getText());
                    event.setMaxMember(maxMemberTemp);
                    event.setTime(new Interval<>(startDateTime,endDateTime));
                    saveButton.setStatus(Status.SUCCESS);
                }
            }
        });


    }
}
