package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXCard;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.cs211661project.BVent;
import cs211.project.models.*;
import cs211.project.models.collection.EventCollection;
import cs211.project.models.collection.UserCollection;
import cs211.project.models.collection.UserEventCollection;
import cs211.project.services.CSVReader;
import cs211.project.services.CSVWriter;
import cs211.project.services.FXComponentRouter;
import cs211.project.services.FXUtils;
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

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class EventManagerController extends FXController {
    public LocalDateTime tranToLocalDateTime(String date, String time) {
        return LocalDateTime.parse(date + " " + time, FXUtils.getDefaultDateTimeFormatter().getDateTimeFormatter());

    }

    public void setSaveButton(Event e, UserEventCollection userEventCollection, FXButton saveButton, FXTextField eventName, FXTextField location, FXTextField maxMemberTextField, FXTextField startTimeRegisTextFieldView, FXTextField endTimeRegisTextField, DatePicker startRegis, DatePicker endRegis, TextArea description, EventCollection eventCollection, String path){
        saveButton.setOnMouseClicked(mouseEvent -> {

            if (eventName.getTextField().getText().isEmpty() || location.getTextField().getText().isEmpty() || maxMemberTextField.getTextField().getText().isEmpty() || startTimeRegisTextFieldView.getTextField().getText().isEmpty() || endTimeRegisTextField.getTextField().getText().isEmpty() || startRegis.getValue().isAfter(endRegis.getValue()) || startRegis.getValue().toString().isEmpty() || endRegis.getValue().toString().isEmpty() || description.getText().isEmpty()) {
                saveButton.setStatus(Status.DANGER);
            } else {
                LocalDateTime startDateTimeRegis = tranToLocalDateTime(startRegis.getValue().toString(),startTimeRegisTextFieldView.getTextField().getText());
                LocalDateTime endDateTimeRegis = tranToLocalDateTime(endRegis.getValue().toString(),endTimeRegisTextField.getTextField().getText());
                Integer maxMemberTemp = Integer.parseInt(maxMemberTextField.getTextField().getText());
                Event event = null;
                if (e == null) {
                    event = new Event(eventCollection.generate(), eventName.getTextField().getText(), description.getText(), location.getTextField().getText(), maxMemberTemp, new Interval<>(startDateTimeRegis, endDateTimeRegis));
                } else {
                    event = e;
                    event.setName(eventName.getTextField().getText());
                    event.setDescription(description.getText());
                    event.setLocation(location.getTextField().getText());
                    event.setMaxMember(maxMemberTemp);
                    event.setTime(new Interval<>(startDateTimeRegis, endDateTimeRegis));
                }

                try {
                    CSVWriter<Event> writer = new CSVWriter<>(new FileWriter(FXUtils.getDefaultDataSourcePath().getEvent()));
                    writer.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());
                    eventCollection.add(event);
                    writer.writeAll(eventCollection);
                    writer.close();

                    CSVWriter<UserEvent> userEventCSVWriter = new CSVWriter<>(new FileWriter(FXUtils.getDefaultDataSourcePath().getUserEvent()));
                    userEventCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserEventCSVFields());
                    userEventCollection.add(new UserEvent(new UserEvent.UserEventId(BVent.getProperty().getUsername(), event.getId())));
                    userEventCSVWriter.writeAll(userEventCollection);
                    userEventCSVWriter.close();
                } catch (IOException ioException) {
                    throw new RuntimeException(ioException);
                }
                saveButton.setStatus(Status.SUCCESS);
                if(path != null){
                    FXComponentRouter.set("sideNavMenu", FXComponentRouter.Layout.LEFT);
                    FXComponentRouter.set(path,FXComponentRouter.Layout.CENTER, event.getId());
                }
            }
        });


    }

    public void initialize() {

        Platform.runLater(()->{
            try {
                CSVReader<Event> reader = new CSVReader<>(new FileReader(FXUtils.getDefaultDataSourcePath().getEvent()));

                reader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());

                EventCollection eventCollection = new EventCollection();
                reader.exportAll(Event::new,eventCollection);
                reader.close();

                FXTextField eventName = (FXTextField) getRoot().lookup("#event-name") ;
                FXTextField location = (FXTextField) getRoot().lookup("#location");
                FXTextField maxMemberTextField = (FXTextField) getRoot().lookup("#max-member");
                FXTextField startTimeRegisTextFieldView = (FXTextField) getRoot().lookup("#start-time-regis-text-field-view");
                FXTextField endTimeRegisTextField = (FXTextField) getRoot().lookup("#end-time-regis-text-field-view");

                eventName.getTextField().clear();
                eventName.setStatus(Status.DEFAULT);
                location.getTextField().clear();
                location.setStatus(Status.DEFAULT);
                maxMemberTextField.getTextField().clear();
                maxMemberTextField.setStatus(Status.DEFAULT);
                startTimeRegisTextFieldView.getTextField().clear();
                startTimeRegisTextFieldView.setStatus(Status.DEFAULT);
                endTimeRegisTextField.getTextField().clear();
                endTimeRegisTextField.setStatus(Status.DEFAULT);

                TextArea description = (TextArea) getRoot().lookup("#description-text-field");
                description.clear();

                DatePicker startRegis = (DatePicker) getRoot().lookup("#start-regis-date");
                DatePicker endRegis = (DatePicker) getRoot().lookup("#end-regis-date");
                startRegis.setValue(null);
                endRegis.setValue(null);

                FXButton saveButton = (FXButton) getRoot().lookup("#save-button");
                FXButton goToCoTeam = (FXButton) getRoot().lookup("#go-to-co-team");
                FXButton goToSchedule = (FXButton) getRoot().lookup("#go-to-schedule");

                CSVReader<UserEvent> userEventCSVReader = new CSVReader<>(new FileReader(FXUtils.getDefaultDataSourcePath().getUserEvent()));
                userEventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserEventCSVFields());
                UserEventCollection userEventCollection = new UserEventCollection();
                userEventCSVReader.exportAll(UserEvent::new, userEventCollection);
                userEventCSVReader.close();
                Event event;

                if (getData() == null || !(getData() instanceof String) || eventCollection.find((String) getData()) == null) {
                    event = null;
                } else {
                    event = eventCollection.find((String) getData());


                    Integer maxMember = event.getMaxMember();
                    eventName.setText(event.getName());
                    location.setText(event.getLocation());
                    maxMemberTextField.setText(maxMember.toString());
                    startRegis.setValue(event.getTime().getStart().toLocalDate());
                    endRegis.setValue(event.getTime().getEnd().toLocalDate());
                    startTimeRegisTextFieldView.setText(event.getTime().getStart().toLocalTime().toString());
                    endTimeRegisTextField.setText(event.getTime().getEnd().toLocalTime().toString());
                    description.setText(event.getDescription());
                }


                setSaveButton(event, userEventCollection, saveButton,eventName,location,maxMemberTextField,startTimeRegisTextFieldView,endTimeRegisTextField,startRegis,endRegis,description,eventCollection,"event");
                setSaveButton(event, userEventCollection, goToSchedule,eventName,location,maxMemberTextField,startTimeRegisTextFieldView,endTimeRegisTextField,startRegis,endRegis,description,eventCollection,"eventScheduleManager");
                setSaveButton(event, userEventCollection, goToCoTeam,eventName,location,maxMemberTextField,startTimeRegisTextFieldView,endTimeRegisTextField,startRegis,endRegis,description,eventCollection,"coTeamManager");

            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        });




    }
}
