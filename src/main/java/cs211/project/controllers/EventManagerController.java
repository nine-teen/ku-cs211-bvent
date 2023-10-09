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

    public void setSaveButton(Event e, FXButton saveButton, FXTextField eventName, FXTextField location, FXTextField maxMemberTextField, FXTextField startTimeRegisTextFieldView, FXTextField endTimeRegisTextField, DatePicker startRegis, DatePicker endRegis, TextArea description, EventCollection eventCollection, String path){
        saveButton.setOnMouseClicked(mouseEvent -> {

            if (eventName.getTextField().getText().isEmpty() || location.getTextField().getText().isEmpty() || maxMemberTextField.getTextField().getText().isEmpty() || startTimeRegisTextFieldView.getTextField().getText().isEmpty() || endTimeRegisTextField.getTextField().getText().isEmpty() || startRegis.getValue().isAfter(endRegis.getValue()) || startRegis.getValue().toString().isEmpty() || endRegis.getValue().toString().isEmpty() || description.getText().isEmpty()) {
                saveButton.setStatus(Status.DANGER);
            } else {
                LocalDateTime startDateTimeRegis = tranToLocalDateTime(startRegis.getValue().toString(),startTimeRegisTextFieldView.getTextField().getText());
                LocalDateTime endDateTimeRegis = tranToLocalDateTime(endRegis.getValue().toString(),endTimeRegisTextField.getTextField().getText());
                Integer maxMemberTemp = Integer.parseInt(maxMemberTextField.getTextField().getText());
                Event event = null;
                if (e == null) {
                    event = new Event(eventCollection.generate(), BVent.getProperty().getUsername(), eventName.getTextField().getText(), description.getText(), location.getTextField().getText(), maxMemberTemp, new Interval<>(startDateTimeRegis, endDateTimeRegis));
                } else {
                    event = e;
                    event.setName(eventName.getTextField().getText());
                    event.setDescription(description.getText());
                    event.setLocation(location.getTextField().getText());
                    event.setMaxMember(maxMemberTemp);
                    event.setTime(new Interval<>(startDateTimeRegis, endDateTimeRegis));
                }

                try {
                    CSVWriter<Event> writer = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getEvent());
                    writer.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());
                    eventCollection.add(event);
                    writer.writeAll(eventCollection);
                    writer.close();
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
                CSVReader<Event> reader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getEvent());

                reader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());

                EventCollection eventCollection = new EventCollection();
                reader.exportAll(Event::new,eventCollection);
                reader.close();

                FXTextField eventName = (FXTextField) getRoot().lookup("#event-name") ;
                FXTextField location = (FXTextField) getRoot().lookup("#location");
                FXTextField maxMemberTextField = (FXTextField) getRoot().lookup("#max-member");
                FXTextField startTimeRegisTextFieldView = (FXTextField) getRoot().lookup("#start-time-regis-text-field-view");
                FXTextField endTimeRegisTextField = (FXTextField) getRoot().lookup("#end-time-regis-text-field-view");

                eventName.reset();
                location.reset();
                maxMemberTextField.reset();
                startTimeRegisTextFieldView.reset();
                endTimeRegisTextField.reset();

                TextArea description = (TextArea) getRoot().lookup("#description-text-field");
                description.clear();

                DatePicker startRegis = (DatePicker) getRoot().lookup("#start-regis-date");
                DatePicker endRegis = (DatePicker) getRoot().lookup("#end-regis-date");
                startRegis.setValue(null);
                endRegis.setValue(null);

                FXButton saveButton = (FXButton) getRoot().lookup("#save-button");
                FXButton goToCoTeam = (FXButton) getRoot().lookup("#go-to-co-team");
                FXButton goToSchedule = (FXButton) getRoot().lookup("#go-to-schedule");

                saveButton.setStatus(Status.DEFAULT);
                goToCoTeam.setStatus(Status.DEFAULT);
                goToSchedule.setStatus(Status.DEFAULT);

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


                setSaveButton(event, saveButton,eventName,location,maxMemberTextField,startTimeRegisTextFieldView,endTimeRegisTextField,startRegis,endRegis,description,eventCollection,"event");
                setSaveButton(event, goToSchedule,eventName,location,maxMemberTextField,startTimeRegisTextFieldView,endTimeRegisTextField,startRegis,endRegis,description,eventCollection,"eventScheduleManager");
                setSaveButton(event, goToCoTeam,eventName,location,maxMemberTextField,startTimeRegisTextFieldView,endTimeRegisTextField,startRegis,endRegis,description,eventCollection,"coTeamManager");

                goToSchedule.setOnMouseClicked(mouseEvent -> {
                    VBox dateMain = new VBox();
                    dateMain.setId("dateMain");
                    dateMain.setAlignment(Pos.TOP_CENTER);

                    Label label = new Label("Please fill start and end date for this co-team.");
                    label.setId("inPopLabel");

                    FXButton doneButton = new FXButton("Done");

                    dateMain.getProperties().put("completed", true);

                    VBox startDateBox = new VBox();
                    startDateBox.setSpacing(5);

                    VBox endDateBox = new VBox();
                    endDateBox.setSpacing(5);

                    HBox startDateTime = new HBox();
                    startDateTime.setSpacing(20);

                    HBox endDateTime = new HBox();
                    endDateTime.setSpacing(20);

                    FXTextField startTimeTextField = new FXTextField("Start");
                    startTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","ex.00:00");
                    startTimeTextField.setId("start-time-text-field-view");
                    startTimeTextField.setBoxWidth(120);

                    FXTextField endTimeTextField = new FXTextField("End");
                    endTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","ex.00:00");
                    endTimeTextField.setId("end-time-text-field-view");
                    endTimeTextField.setBoxWidth(120);

                    Label startDateLabel = new Label("Start");
                    Label endDateLabel = new Label("End");

                    DatePicker startDate = new DatePicker();
                    startDate.setId("start-date");

                    DatePicker endDate = new DatePicker();
                    endDate.setId("end-date");

                    startDateBox.getChildren().add(startDateLabel);
                    startDateBox.getChildren().add(startDate);

                    startDateTime.getChildren().add(startDateBox);
                    startDateTime.getChildren().add(startTimeTextField);
                    startDateTime.setAlignment(Pos.CENTER);

                    endDateBox.getChildren().add(endDateLabel);
                    endDateBox.getChildren().add(endDate);

                    endDateTime.getChildren().add(endDateBox);
                    endDateTime.getChildren().add(endTimeTextField);
                    endDateTime.setAlignment(Pos.CENTER);

                    dateMain.getChildren().add(label);
                    dateMain.getChildren().add(startDateTime);
                    dateMain.getChildren().add(endDateTime);
                    dateMain.getChildren().add(doneButton);

                    doneButton.setOnMouseClicked(mouseEvent1 -> {
                        LocalDateTime startRegisTemp = event.getTime().getStart();
                        LocalDateTime endRegisTemp = event.getTime().getEnd();
                        LocalDateTime start = tranToLocalDateTime(startDate.getValue().toString(),startTimeTextField.getTextField().getText());
                        LocalDateTime end = tranToLocalDateTime(endDate.getValue().toString(),endTimeTextField.getTextField().getText());

                        if(startDate.getValue().toString().isEmpty() || endDate.getValue().toString().isEmpty() || startTimeTextField.getTextField().getText().isEmpty() || endTimeTextField.getTextField().getText().isEmpty()){
                            doneButton.setStatus(Status.DANGER);
                        }else{
                            if(start.isBefore(startRegisTemp) || end.isBefore(endRegisTemp) || start.isAfter(end) || end.isBefore(start)){
                                doneButton.setStatus(Status.DANGER);
                            }else{
                                FXComponentRouter.set("eventScheduleManager",FXComponentRouter.Layout.CENTER);
                                FXComponentRouter.pop();
                            }
                        }

                    });

                    FXComponentRouter.push(dateMain);




                });

            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        });




    }
}
