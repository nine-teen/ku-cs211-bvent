package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXCard;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.models.*;
import cs211.project.models.collection.*;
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
import javafx.scene.control.TextField;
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
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class CoTeamManagerController extends FXController {
    private boolean state = true;

    private Set<String> teamNames;
    
    private CoTeamCollection deletedCoTeams;
    
    public LocalDateTime tranToLocalDateTime(String date, String time) {
        return LocalDateTime.parse(date + " " + time, FXUtils.getDefaultDateTimeFormatter().getDateTimeFormatter());
    }
    
    private void save(CoTeamCollection coTeamCollection) throws IOException {
        
        CSVWriter<CoTeam> coTeamCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getCoTeam());
        coTeamCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getCoTeamCSVFields());
        coTeamCSVWriter.writeAll(coTeamCollection);
        coTeamCSVWriter.close();
        
        CSVReader<Event> eventCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getEvent());
        eventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());
        EventCollection eventCollection = new EventCollection();
        eventCSVReader.exportAll(Event::new, eventCollection);
        eventCSVReader.close();
        
        ActivityCollection tmp = new ActivityCollection();
        CSVReader<Activity> activityCSVReader = null;
        activityCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getActivity());
        activityCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
        activityCSVReader.exportAll(Activity::new, tmp);
        activityCSVReader.close();
        
        ActivityCollection forWrite = new ActivityCollection();
        for (Event event : eventCollection.getModelUnmodifiable()) {
            forWrite.addAll(tmp.getModelUnmodifiable().stream().filter(activity -> activity.getParentId().equals(event.getId())).toList());
        }
        for (CoTeam coTeam : coTeamCollection.getModelUnmodifiable()) {
            forWrite.addAll(tmp.getModelUnmodifiable().stream().filter(activity -> activity.getParentId().equals(coTeam.getId())).toList());
        }
        
        CSVWriter<Activity> activityCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getActivity());
        activityCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
        activityCSVWriter.writeAll(forWrite);
        activityCSVWriter.close();
        
        
        CSVReader<UserCoTeam> userCoTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
        userCoTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
        UserCoTeamCollection userCoTeamCollection = new UserCoTeamCollection();
        userCoTeamCSVReader.exportAll(UserCoTeam::new, userCoTeamCollection);
        userCoTeamCSVReader.close();
        
        UserCoTeamCollection forWrite3 = new UserCoTeamCollection();
        for (CoTeam coTeam : coTeamCollection.getModelUnmodifiable()) {
            forWrite3.addAll(userCoTeamCollection.getModelUnmodifiable().stream().filter(userCoTeam -> userCoTeam.getId().getCoTeamId().equals(coTeam.getId())).toList());
        }
        
        CSVWriter<UserCoTeam> userCoTeamCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
        userCoTeamCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
        userCoTeamCSVWriter.writeAll(forWrite3);
        userCoTeamCSVWriter.close();
        
        UserBlackListCollection userBlackListCollection = new UserBlackListCollection();
        CSVReader<UserBlackList> userBlackListCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserBlackList());
        userBlackListCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserBlackListCSVFields());
        userBlackListCSVReader.exportAll(UserBlackList::new, userBlackListCollection);
        userBlackListCSVReader.close();
        
        UserBlackListCollection forRemove = new UserBlackListCollection();
        for (CoTeam coTeam : deletedCoTeams.getModelUnmodifiable()) {
            forRemove.addAll(userBlackListCollection.getModelUnmodifiable().stream().filter(userBlackList -> userBlackList.getId().getRefId().equals(coTeam.getId())).toList());
        }
        UserBlackListCollection forWrite19 = new UserBlackListCollection();
        forWrite19.addAll(userBlackListCollection.getModelUnmodifiable());
        forRemove.getModelUnmodifiable().forEach(userBlackList -> forWrite19.remove(userBlackList.getId()));
        
        
        CSVWriter<UserBlackList> userBlackListCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUserBlackList());
        userBlackListCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserBlackListCSVFields());
        userBlackListCSVWriter.writeAll(forWrite19);
        userBlackListCSVWriter.close();
        
        
        MessageCollection messageCollection = new MessageCollection();
        CSVReader<Message> messageCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getMessage());
        messageCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getMessageCSVFields());
        messageCSVReader.exportAll(Message::new, messageCollection);
        messageCSVReader.close();
        
        MessageCollection forWrite11 = new MessageCollection();
        for (CoTeam coTeam : coTeamCollection.getModelUnmodifiable()) {
            forWrite11.addAll(messageCollection.getModelUnmodifiable().stream().filter(message -> message.getId().getCoTeamId().equals(coTeam.getId())).toList());
        }
        
        CSVWriter<Message> messageCSVWriter = null;
        messageCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getMessage());
        messageCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getMessageCSVFields());
        messageCSVWriter.writeAll(forWrite11);
        messageCSVWriter.close();
    }
    
    public FXCard createFXCard(CoTeam coTeam, Event event, CoTeamCollection coTeamCollection) {
        FXCard card = new FXCard(true);
        HBox baseCard = new HBox();
        HBox nameCoTeamBox = new HBox();
        HBox maxNumAndEditBox = new HBox();
        HBox dateAndTimeBox = new HBox();
        HBox.setHgrow(dateAndTimeBox, Priority.ALWAYS);
        dateAndTimeBox.setAlignment(Pos.BASELINE_RIGHT);
        maxNumAndEditBox.setAlignment(Pos.BASELINE_RIGHT);
        HBox.setHgrow(maxNumAndEditBox, Priority.ALWAYS);
        Label nameCoTeam = new Label(coTeam.getName());
        Integer maxNum = coTeam.getMaxMember();
        
        CSVReader<UserCoTeam> userCoTeamCSVReader = null;
        try {
            userCoTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
            userCoTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
            UserCoTeamCollection userCoTeamCollection = new UserCoTeamCollection();
            userCoTeamCSVReader.exportAll(UserCoTeam::new, userCoTeamCollection);
            userCoTeamCSVReader.close();
            Integer currentMember = userCoTeamCollection.getModelUnmodifiable().stream().filter(userCoTeam -> userCoTeam.getId().getCoTeamId().equals(coTeam.getId())).toArray().length;
            String maxNumString = maxNum.toString();
            String currentMemberString = currentMember.toString();
            Label maxNumAndEdit = new Label(currentMemberString + "/" + maxNumString);
            Label dateAndTimeLabel = new Label(coTeam.getTime().getStart().format(FXUtils.getDefaultDateTimeFormatter().getDateTimeFormatter()) + " - " + coTeam.getTime().getEnd().format(FXUtils.getDefaultDateTimeFormatter().getDateTimeFormatter()));
            dateAndTimeBox.getChildren().add(dateAndTimeLabel);
            
            FXButton coTeamToChatBt = new FXButton("Chat");
            
            coTeamToChatBt.setOnMouseClicked(mouseEvent -> {
                try {
                    save(coTeamCollection);
                    FXComponentRouter.set("chat", FXComponentRouter.Layout.CENTER, new CoTeamInformationController.Data(coTeam.getEventId(), coTeam.getId()));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
            
            
            nameCoTeamBox.getChildren().add(nameCoTeam);
            maxNumAndEditBox.getChildren().add(maxNumAndEdit);
            baseCard.getChildren().add(nameCoTeamBox);
            baseCard.getChildren().add(dateAndTimeBox);
            baseCard.getChildren().add(coTeamToChatBt);
            baseCard.getChildren().add(maxNumAndEditBox);
            
            card.getChildren().add(baseCard);
            card.getStyleClass().add("team-card");
            
            card.setOnMouseClicked(mouseEvent -> {
                try {
                    save(coTeamCollection);
                    
                    VBox dateMain = new VBox();
                    dateMain.setId("dateMainInCoTeam");
                    dateMain.setAlignment(Pos.TOP_CENTER);
                    dateMain.setSpacing(10);
                    dateMain.setStyle("-fx-background-color: #EEEEEE;" +
                            "-fx-padding: 10px;" +
                            "-fx-background-radius: 10;" +
                            "-fx-border-radius: 10;" +
                            "-fx-pref-width: 400px;" +
                            "-fx-min-width: 400px;" +
                            "-fx-max-width: 400px;" +
                            "-fx-min-height: 250px;" +
                            "-fx-pref-height: 250px;" +
                            "-fx-max-height: 250px;");
                    
                    Label label = new Label("Please fill start and end date for this co-team.");
                    label.setId("inPopLabelInCoTeam");
                    
                    label.setStyle("-fx-font-weight: bold;");
                    
                    FXButton doneButton = new FXButton("Done");
                    
                    dateMain.getProperties().put("completed", true);
                    
                    VBox startDateBox = new VBox();
                    startDateBox.setAlignment(Pos.CENTER);
                    
                    
                    VBox endDateBox = new VBox();
                    endDateBox.setAlignment(Pos.CENTER);
                    
                    
                    Label startDateLabel = new Label("Start");
                    Label endDateLabel = new Label("End");
                    
                    DatePicker startDate = new DatePicker();
                    startDate.setId("start-date-in-co-team");
                    startDate.setStyle("-fx-pref-width: 135px;" +
                            "    -fx-min-width: 135px;" +
                            "    -fx-max-width: 135px;");
                    
                    DatePicker endDate = new DatePicker();
                    endDate.setId("end-date-in-coTeam");
                    endDate.setStyle("-fx-pref-width: 135px;\n" +
                            "    -fx-min-width: 135px;\n" +
                            "    -fx-max-width: 135px;");
                    
                    
                    ActivityCollection tmp = new ActivityCollection();
                    CSVReader<Activity> activityCSVReader = null;
                    activityCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getActivity());
                    activityCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
                    activityCSVReader.exportAll(Activity::new, tmp);
                    activityCSVReader.close();
                    ActivityCollection activityCollection = new ActivityCollection();
                    activityCollection.addAll(tmp.getModelUnmodifiable().stream().filter(activity -> activity.getParentId().equals(coTeam.getId())).toList());
                    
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
                    
                    
                    doneButton.setOnMouseClicked(mouseEvent1 -> {
                        
                        if (startDate.getValue() == null || endDate.getValue() == null || startDate.getValue().toString().isEmpty() || endDate.getValue().toString().isEmpty()) {
                            doneButton.setStatus(Status.DANGER);
                        } else {
                            LocalDateTime endRegisTemp = coTeam.getTime().getEnd();
                            LocalDateTime start = tranToLocalDateTime(startDate.getValue().toString(), "23:59");
                            LocalDateTime end = tranToLocalDateTime(endDate.getValue().toString(), "23:59");
                            if (start.isBefore(endRegisTemp) || start.isAfter(end)) {
                                doneButton.setStatus(Status.DANGER);
                            } else {
                                FXComponentRouter.pop();
                                FXComponentRouter.set("coTeamScheduleManager", FXComponentRouter.Layout.CENTER, new Data(event.getId(), coTeam.getId(), new Interval<>(start, end)));
                                
                            }
                        }
                        
                    });
                    
                    FXComponentRouter.push(dateMain);
                    
                    
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        
        return card;
        
    }
    
    public record Data(String eventId, String coTeamId, Interval<LocalDateTime> interval) {
    }
    
    public FXCard createFXCardEditVer(CoTeam coTeam, VBox showTeam, CoTeamCollection coTeamCollection) {
        FXCard card = new FXCard();
        HBox baseCard = new HBox();
        HBox nameCoTeamBox = new HBox();
        HBox maxNumAndEditBox = new HBox();
        Text iconDeleted = GlyphsDude.createIcon(FontAwesomeIcon.TRASH, "1em");
        
        FXButton saveButton = new FXButton("Save");
        FXButton deleted = new FXButton("", iconDeleted, Status.DANGER);
        deleted.setId("deleted-button");
        maxNumAndEditBox.setAlignment(Pos.BASELINE_RIGHT);
        HBox.setHgrow(maxNumAndEditBox, Priority.ALWAYS);
        TextField textFieldName = new TextField();
        textFieldName.setText(coTeam.getName());
        Integer maxNum = coTeam.getMaxMember();
        
        CSVReader<UserCoTeam> userCoTeamCSVReader = null;
        try {
            userCoTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
            userCoTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
            UserCoTeamCollection userCoTeamCollection = new UserCoTeamCollection();
            userCoTeamCSVReader.exportAll(UserCoTeam::new, userCoTeamCollection);
            userCoTeamCSVReader.close();
            Integer currentMember = userCoTeamCollection.getModelUnmodifiable().stream().filter(userCoTeam -> userCoTeam.getId().getCoTeamId().equals(coTeam.getId())).toArray().length;
            String maxNumString = maxNum.toString();
            String currentMemberString = currentMember.toString();
            Label maxNumAndEdit = new Label(currentMemberString + "/" + maxNumString);
            
            
            nameCoTeamBox.getChildren().add(textFieldName);
            nameCoTeamBox.getChildren().add(saveButton);
            maxNumAndEditBox.getChildren().add(maxNumAndEdit);
            baseCard.getChildren().add(nameCoTeamBox);
            baseCard.getChildren().add(maxNumAndEditBox);
            baseCard.getChildren().add(deleted);
            
            card.getChildren().add(baseCard);
            card.getStyleClass().add("team-card");
            
            
            saveButton.setOnMouseClicked(mouseEvent -> {
                teamNames.remove(coTeam.getName());
                coTeam.setName(textFieldName.getText());
                teamNames.add(coTeam.getName());
                saveButton.setStatus(Status.SUCCESS);
            });
            
            deleted.setOnMouseClicked(mouseEvent -> {
                VBox warning = new VBox();
                warning.setId("warningPop");
                HBox exitBar = new HBox();
                exitBar.getStyleClass().add("exit-bar");
                VBox warningBox = new VBox();
                VBox.setVgrow(warningBox, Priority.ALWAYS);
                warningBox.setSpacing(30);
                warning.getProperties().put("completed", true);
                
                warningBox.setAlignment(Pos.CENTER);
                HBox.setHgrow(exitBar, Priority.ALWAYS);
                exitBar.setAlignment(Pos.BASELINE_RIGHT);
                
                HBox confirmButtonBox = new HBox();
                confirmButtonBox.setSpacing(60);
                
                confirmButtonBox.setAlignment(Pos.CENTER);
                
                String nameCoTeam = coTeam.getName();
                
                Label warningLabel = new Label("Do you want to deleted " + nameCoTeam + " team?");
                
                FXButton exitButton = new FXButton("x");
                exitButton.getStyleClass().add("exit-button");
                
                FXButton yesButton = new FXButton("Yes", Status.DEFAULT);
                yesButton.setId("yes-button");
                
                FXButton noButton = new FXButton("No", Status.DANGER);
                noButton.setId("no-button");
                
                confirmButtonBox.getChildren().add(yesButton);
                confirmButtonBox.getChildren().add(noButton);
                
                warningBox.getChildren().add(warningLabel);
                
                warningBox.getChildren().add(confirmButtonBox);
                
                exitBar.getChildren().add(exitButton);
                warning.getChildren().add(exitBar);
                warning.getChildren().add(warningBox);
                
                exitButton.setOnMouseClicked(mouseEvent1 -> {
                    FXComponentRouter.pop();
                });
                
                yesButton.setOnMouseClicked(mouseEvent1 -> {
                    showTeam.getChildren().remove(card);
                    coTeamCollection.remove(coTeam);
                    deletedCoTeams.add(coTeam);
                    teamNames.remove(coTeam.getName());
                    FXComponentRouter.pop();
                    
                });
                
                noButton.setOnMouseClicked(mouseEvent1 -> {
                    FXComponentRouter.pop();
                });
                
                FXComponentRouter.push(warning);
                
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        
        
        return card;
        
    }
    
    
    @Override
    public void initialize() {
        Platform.runLater(() -> {
            VBox showTeam = (VBox) getRoot().lookup("#show-team");
            showTeam.getChildren().clear();

            FXButton done = (FXButton) getRoot().lookup("#done-button");
            FXButton editButton = (FXButton) getRoot().lookup("#edit-button");
            editButton.setStatus(Status.DEFAULT);
            done.setStatus(Status.DEFAULT);
            state = true;

            teamNames = new HashSet<>();
            deletedCoTeams = new CoTeamCollection();

            FXButton backToEventManager = (FXButton) getRoot().lookup("#back-to-event-manager");

            if (getData() != null && getData() instanceof String) {
                try {
                    CSVReader<Event> eventCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getEvent());
                    eventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());
                    EventCollection eventCollection = new EventCollection();
                    eventCSVReader.exportAll(Event::new, eventCollection);
                    eventCSVReader.close();

                    Event event = eventCollection.find((String) getData());

                    CoTeamCollection coTeamCollection = new CoTeamCollection();
                    CSVReader<CoTeam> coTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getCoTeam());
                    coTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getCoTeamCSVFields());
                    coTeamCSVReader.exportAll(CoTeam::new, coTeamCollection);
                    coTeamCSVReader.close();


                    if (event != null) {
                        for (CoTeam coTeam : coTeamCollection.getModelUnmodifiable().stream().filter(coTeam -> coTeam.getEventId().equals(event.getId())).toList()) {
                            teamNames.add(coTeam.getName());
                            FXCard tempCard = createFXCard(coTeam, event, coTeamCollection);
                            showTeam.getChildren().add(tempCard);
                        }
                        
                        done.setOnMouseClicked(mouseEvent -> {
                            if (state) {
                                VBox coTeamManagePop = new VBox();
                                coTeamManagePop.setId("co-team-manage-pop");
                                coTeamManagePop.setAlignment(Pos.TOP_CENTER);
                                coTeamManagePop.setSpacing(20);
                                
                                coTeamManagePop.getProperties().put("completed", true);
                                
                                HBox exitBar = new HBox();
                                exitBar.getStyleClass().add("exit-bar");
                                HBox.setHgrow(exitBar, Priority.ALWAYS);
                                
                                FXButton exitButton = new FXButton("x");
                                exitButton.getStyleClass().add("exit-button");
                                exitBar.setAlignment(Pos.BASELINE_RIGHT);
                                
                                FXButton doneButtonInPop = new FXButton("Add");
                                
                                HBox dateTimePickerBox = new HBox();
                                dateTimePickerBox.setAlignment(Pos.CENTER);
                                
                                HBox textFieldBar = new HBox();
                                textFieldBar.setId("text-field-bar-in-pop");
                                textFieldBar.setAlignment(Pos.CENTER);
                                textFieldBar.setSpacing(10);
                                
                                HBox dateTimeBar = new HBox();
                                HBox.setHgrow(dateTimeBar, Priority.ALWAYS);
                                dateTimeBar.setAlignment(Pos.CENTER);
                                dateTimeBar.setSpacing(10);
                                
                                
                                HBox dateTimeRegisBar = new HBox();
                                HBox.setHgrow(dateTimeRegisBar, Priority.ALWAYS);
                                dateTimeRegisBar.setAlignment(Pos.CENTER);
                                dateTimeRegisBar.setSpacing(10);
                                
                                VBox startTimeRegisVBox = new VBox();
                                
                                VBox endTimeRegisVBox = new VBox();
                                
                                Label startTimeRegisLabel = new Label("Start Register ");
                                
                                Label endTimeRegisLabel = new Label("End Register");
                                
                                DatePicker startDateRegisPicker = new DatePicker();
                                startDateRegisPicker.getStyleClass().add("start-date-time-picker");
                                DatePicker endDateRegisPicker = new DatePicker();
                                endDateRegisPicker.getStyleClass().add("end-date-time-picker");
                                
                                startTimeRegisVBox.getChildren().add(startTimeRegisLabel);
                                startTimeRegisVBox.getChildren().add(startDateRegisPicker);
                                endTimeRegisVBox.getChildren().add(endTimeRegisLabel);
                                endTimeRegisVBox.getChildren().add(endDateRegisPicker);
                                
                                
                                exitBar.getChildren().add(exitButton);
                                
                                
                                FXTextField teamNameTextField = new FXTextField("Name");
                                teamNameTextField.setId("team-name-text-field");
                                teamNameTextField.setRegex(".+","Contain at least 1 letter");
                                FXTextField maxMemberTextField = new FXTextField("Max member");
                                maxMemberTextField.setRegex("\\d+", "Number only");
                                maxMemberTextField.setId("max-member-text-field");
                                
                                FXTextField startTimeRegisTextField = new FXTextField("Start");
                                startTimeRegisTextField.setRegex("\\d{2}:\\d{2}", "ex.00:00");
                                startTimeRegisTextField.getStyleClass().add("start-time-text-field");
                                startTimeRegisTextField.setBoxWidth(90);
                                
                                FXTextField endTimeRegisTextField = new FXTextField("End");
                                endTimeRegisTextField.setRegex("\\d{2}:\\d{2}", "ex.00:00");
                                endTimeRegisTextField.getStyleClass().add("end-time-text-field");
                                endTimeRegisTextField.setBoxWidth(90);
                                
                                dateTimeRegisBar.getChildren().add(startTimeRegisVBox);
                                dateTimeRegisBar.getChildren().add(endTimeRegisVBox);
                                dateTimeRegisBar.getChildren().add(startTimeRegisTextField);
                                dateTimeRegisBar.getChildren().add(endTimeRegisTextField);
                                
                                textFieldBar.getChildren().add(teamNameTextField);
                                textFieldBar.getChildren().add(maxMemberTextField);
                                
                                coTeamManagePop.getChildren().add(exitBar);
                                coTeamManagePop.getChildren().add(textFieldBar);
                                coTeamManagePop.getChildren().add(dateTimeBar);
                                coTeamManagePop.getChildren().add(dateTimeRegisBar);
                                coTeamManagePop.getChildren().add(doneButtonInPop);
                                
                                exitButton.setOnMouseClicked(mouseEvent1 -> {
                                    FXComponentRouter.pop();
                                });
                                
                                doneButtonInPop.setOnMouseClicked(mouseEvent1 -> {
                                    if (teamNames.contains(teamNameTextField.getTextField().getText().trim())) {
                                        teamNameTextField.setErrorText("Name duplicate");
                                        teamNameTextField.setStatus(Status.DANGER);
                                    } else if (teamNameTextField.getTextField().getText().isEmpty() || maxMemberTextField.getTextField().getText().isEmpty() || startDateRegisPicker.getValue().toString().isEmpty() || endDateRegisPicker.getValue().toString().isEmpty() || startTimeRegisTextField.getTextField().getText().isEmpty() || endTimeRegisTextField.getTextField().getText().isEmpty()) {
                                        doneButtonInPop.setStatus(Status.DANGER);
                                    }
                                    else {
                                        LocalDateTime startDateTimeRegis = tranToLocalDateTime(startDateRegisPicker.getValue().toString(), startTimeRegisTextField.getTextField().getText());
                                        LocalDateTime endDateTimeRegis = tranToLocalDateTime(endDateRegisPicker.getValue().toString(), endTimeRegisTextField.getTextField().getText());
                                        try {
                                            int maxMem = Integer.parseInt(maxMemberTextField.getTextField().getText());

                                            CoTeam coTeam = new CoTeam(eventCollection.generate(), event.getId(), teamNameTextField.getTextField().getText().trim(), maxMem, new Interval<>(startDateTimeRegis, endDateTimeRegis));
                                            FXCard card = createFXCard(coTeam, event, coTeamCollection);
                                            coTeamCollection.add(coTeam);
                                            showTeam.getChildren().add(card);

                                            teamNames.add(coTeam.getName());

                                            FXComponentRouter.pop();
                                        } catch (NumberFormatException numberFormatException) {
                                            doneButtonInPop.setStatus(Status.DANGER);
                                        }
                                    }
                                    
                                });
                                FXComponentRouter.push(coTeamManagePop);
                            } else {
                                VBox warningExitEditModeMain = new VBox();
                                warningExitEditModeMain.setAlignment(Pos.CENTER);
                                warningExitEditModeMain.setId("warningExitEditModeMain");
                                warningExitEditModeMain.getProperties().put("completed", true);
                                
                                Label warningExitEditModeLabel = new Label("Please exit edit mode.");
                                warningExitEditModeLabel.setId("warningExitEditModeLabel");
                                
                                warningExitEditModeMain.getChildren().add(warningExitEditModeLabel);
                                
                                FXComponentRouter.push(warningExitEditModeMain);
                            }
                            
                        });
                        
                        editButton.setOnMouseClicked(mouseEvent -> {
                            showTeam.getChildren().clear();
                            
                            if (coTeamCollection.getModelUnmodifiable().stream().filter(coTeam -> coTeam.getEventId().equals(event.getId())).toList().isEmpty())
                                editButton.setStatus(Status.DANGER);
                            else {
                                if (state) {
                                    for (CoTeam coTeam : coTeamCollection.getModelUnmodifiable().stream().filter(coTeam -> coTeam.getEventId().equals(event.getId())).toList()) {
                                        FXCard card = createFXCardEditVer(coTeam, showTeam, coTeamCollection);
                                        showTeam.getChildren().add(card);
                                        editButton.setStatus(Status.DANGER);
                                    }
                                    
                                    state = false;
                                } else {
                                    for (CoTeam coTeam : coTeamCollection.getModelUnmodifiable().stream().filter(coTeam -> coTeam.getEventId().equals(event.getId())).toList()) {
                                        FXCard tempCard = createFXCard(coTeam, event, coTeamCollection);
                                        showTeam.getChildren().add(tempCard);
                                        editButton.setStatus(Status.DEFAULT);
                                    }
                                    
                                    state = true;
                                    
                                }
                            }
                        });
                        
                        backToEventManager.setOnMouseClicked(mouseEvent -> {
                            try {
                                save(coTeamCollection);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }
                            FXComponentRouter.set("eventManager", FXComponentRouter.Layout.CENTER, event.getId());
                        });
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }
}
