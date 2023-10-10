package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.cs211661project.BVent;
import cs211.project.models.*;
import cs211.project.models.collection.ActivityCollection;
import cs211.project.models.collection.EventCollection;
import cs211.project.services.CSVReader;
import cs211.project.services.CSVWriter;
import cs211.project.services.FXComponentRouter;
import cs211.project.services.FXUtils;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;

public class EventManagerController extends FXController {
    private File file;
    private Rectangle photo;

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


                if(file != null){
                    String[] p = file.getPath().split("\\.");

                    File output = new File(FXUtils.getDefaultImagePath().getEvent()+event.getId()+"."+p[1]);
                    output.getParentFile().mkdirs();
                    try {
                        DirectoryStream<Path> stream = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getEvent()));
                        for (Path entry : stream) {
                            if (entry.getFileName().toString().split("\\.")[0].equals(event.getId()))
                                Files.delete(entry);
                        }

                        Files.copy(file.toPath(),output.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    } catch (IOException ee) {
                        throw new RuntimeException(ee);
                    }

                }

                if(path != null){
                    if (path.equals("eventScheduleManager")) {
                        VBox dateMain = new VBox();
                        dateMain.setId("dateMain");
                        dateMain.setAlignment(Pos.TOP_CENTER);
                        dateMain.setSpacing(10);

                        Label label = new Label("Please fill start and end date for this co-team.");
                        label.setId("inPopLabel");

                        FXButton doneButton = new FXButton("Done");

                        dateMain.getProperties().put("completed", true);

                        VBox startDateBox = new VBox();
                        startDateBox.setAlignment(Pos.CENTER);

                        VBox endDateBox = new VBox();
                        endDateBox.setAlignment(Pos.CENTER);

                        Label startDateLabel = new Label("Start");
                        Label endDateLabel = new Label("End");

                        DatePicker startDate = new DatePicker();
                        startDate.setId("start-date");

                        DatePicker endDate = new DatePicker();
                        endDate.setId("end-date");

                        ActivityCollection tmp = new ActivityCollection();
                        try {
                            CSVReader<Activity> activityCSVReader = null;
                            activityCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getActivity());
                            activityCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
                            activityCSVReader.exportAll(Activity::new, tmp);
                            activityCSVReader.close();

                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }
                        ActivityCollection activityCollection = new ActivityCollection();
                        Event finalEvent = event;
                        activityCollection.addAll(tmp.getModelUnmodifiable().stream().filter(activity -> activity.getParentId().equals(finalEvent.getId())).toList());

                        if (!activityCollection.getTime().getStart().isEqual(LocalDateTime.MAX) && !activityCollection.getTime().getEnd().isEqual(LocalDateTime.MAX)) {
                            startDate.setValue(activityCollection.getTime().getStart().toLocalDate());
                            endDate.setValue(activityCollection.getTime().getEnd().toLocalDate());
                        }

                        startDateBox.getChildren().add(startDateLabel);
                        startDateBox.getChildren().add(startDate);

                        endDateBox.getChildren().add(endDateLabel);
                        endDateBox.getChildren().add(endDate);

                        dateMain.getChildren().add(label);
                        dateMain.getChildren().add(startDateBox);
                        dateMain.getChildren().add(endDateBox);
                        dateMain.getChildren().add(doneButton);

                        Event ee = event;

                        doneButton.setOnMouseClicked(mouseEvent1 -> {

                            if(startDate.getValue() == null || endDate.getValue() == null || startDate.getValue().toString().isEmpty() || endDate.getValue().toString().isEmpty()){
                                doneButton.setStatus(Status.DANGER);
                            }else{
                                LocalDateTime endRegisTemp = ee.getTime().getEnd();
                                LocalDateTime start = tranToLocalDateTime(startDate.getValue().toString(),"23:59");
                                LocalDateTime end = tranToLocalDateTime(endDate.getValue().toString(),"23:59");
                                if(start.isBefore(endRegisTemp) || start.isAfter(end)){
                                    doneButton.setStatus(Status.DANGER);
                                }else{
                                    FXComponentRouter.pop();
                                    FXComponentRouter.set("eventScheduleManager",FXComponentRouter.Layout.CENTER, new Data(ee.getId(), new Interval<>(start, end)));
                                }
                            }

                        });

                        FXComponentRouter.push(dateMain);
                    } else {
                        FXComponentRouter.set("sideNavMenu", FXComponentRouter.Layout.LEFT);
                        FXComponentRouter.set(path,FXComponentRouter.Layout.CENTER, event.getId());
                    }
                }
            }
        });


    }

    public record Data(String eventId, Interval<LocalDateTime> interval) {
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
                FXButton editPhoto = (FXButton) getRoot().lookup("#editPhotoButton");
                FXButton deletedButton = (FXButton) getRoot().lookup("#deletedButton");
                photo = (Rectangle) getRoot().lookup("#photo");
                photo.setFill(null);


                file = null;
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

                editPhoto.setOnMouseClicked(mouseEvent -> {
                    FileChooser fileChooser = new FileChooser();
                    fileChooser.setTitle("Photo");
                    fileChooser.setInitialDirectory(new File("C:\\"));
                    fileChooser.getExtensionFilters().addAll((new FileChooser.ExtensionFilter("GIF image","*.gif")),(new FileChooser.ExtensionFilter("JPG image","*.jpg")),(new FileChooser.ExtensionFilter("PNG image","*.png")));
                    file = fileChooser.showOpenDialog(FXComponentRouter.getStage());
                    Image image = new Image(file.getPath());
                    photo.setFill(new ImagePattern(image));


                });

                if (getData() == null || !(getData() instanceof String) || eventCollection.find((String) getData()) == null) {
                    event = null;
                } else {
                    Boolean check = true;
                    event = eventCollection.find((String) getData());

                    DirectoryStream<Path> initial = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getEvent()));
                    for(Path path:initial){
                        if (path.getFileName().toString().split("\\.")[0].equals(event.getId())){
                            Image image = new Image(path.toUri().toString());
                            photo.setFill(new ImagePattern(image));
                            check = false;
                        }
                        if(check){
                            photo.setFill(null);
                        }
                    }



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

                deletedButton.setOnMouseClicked(mouseEvent -> {
                    VBox warning = new VBox();
                    warning.setId("warningPopInEventManager");
                    VBox warningBox = new VBox();
                    VBox.setVgrow(warningBox, Priority.ALWAYS);
                    warningBox.setSpacing(30);
                    warning.getProperties().put("completed", true);

                    warningBox.setAlignment(Pos.CENTER);

                    HBox confirmButtonBox = new HBox();
                    confirmButtonBox.setSpacing(60);

                    confirmButtonBox.setAlignment(Pos.CENTER);


                    Label warningLabel = new Label("Do you want to deleted this event?");
                    warningLabel.setId("warningLabelEventManager");


                    FXButton yesButton = new FXButton("Yes",Status.DEFAULT);
                    yesButton.setId("yes-button-event-manager");

                    FXButton noButton = new FXButton("No",Status.DANGER);
                    noButton.setId("no-button-event-manager");

                    confirmButtonBox.getChildren().add(yesButton);
                    confirmButtonBox.getChildren().add(noButton);

                    warningBox.getChildren().add(warningLabel);

                    warningBox.getChildren().add(confirmButtonBox);


                    warning.getChildren().add(warningBox);

                    yesButton.setOnMouseClicked(mouseEvent1 -> {

                    });

                    noButton.setOnMouseClicked(mouseEvent1 -> {
                        FXComponentRouter.pop();
                    });

                    FXComponentRouter.push(warning);

                });

            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        });




    }
}
