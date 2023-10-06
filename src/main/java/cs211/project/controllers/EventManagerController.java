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
        FXTextField startTimeTextFieldView = (FXTextField) getRoot().lookup("#start-time-text-field-view");
        FXTextField endTimeTextFieldView = (FXTextField) getRoot().lookup("#end-time-text-field-view");
        FXTextField maxMemberTextField = (FXTextField) getRoot().lookup("#max-member");

        DatePicker start = (DatePicker) getRoot().lookup("#start-date");
        DatePicker end = (DatePicker) getRoot().lookup("#end-date");

        FXButton saveButton = (FXButton) getRoot().lookup("#save-button");

        LocalDateTime x = LocalDateTime.of(1986, Month.APRIL, 8, 12, 30);
        LocalDateTime y = LocalDateTime.of(1999,Month.JANUARY,5,12,40);

        Event event = new Event("101","pool","Somchai","Event","Swiming",5,new Interval<>(x, y));




        saveButton.setOnMouseClicked(mouseEvent -> {

            if (eventName.getTextField().getText().isEmpty() || location.getTextField().getText().isEmpty() || startTimeTextFieldView.getTextField().getText().isEmpty() || endTimeTextFieldView.getTextField().getText().isEmpty() || start.getValue().isAfter(end.getValue()) || maxMemberTextField.getTextField().getText().isEmpty()) {
                saveButton.setStatus(Status.DANGER);
            } else {
                LocalDateTime startDateTime = tranToLocalDateTime(start.getValue().toString(),startTimeTextFieldView.getTextField().getText());
                LocalDateTime endDateTime = tranToLocalDateTime(end.getValue().toString(),endTimeTextFieldView.getTextField().getText());

                if(startDateTime.isAfter(endDateTime) || endDateTime.isBefore(startDateTime)){
                    saveButton.setStatus(Status.DANGER);
                }else{
//                    event.setStart(startDateTime);
//                    event.setEnd(endDateTime);
                    saveButton.setStatus(Status.SUCCESS);
                }
            }



        });


    }
}
