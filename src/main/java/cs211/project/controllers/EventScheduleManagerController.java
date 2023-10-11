package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.*;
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
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;

public class EventScheduleManagerController extends FXController {
    private UserBlackListCollection userBlackListCollection;
    private UserBlackListCollection newBlackListCollection;
    private UserBlackListCollection userForUnban;
    private VBox showMember;


    public FXCard createUserCard(User user, VBox box, Event event){

        HBox base = new HBox();
        base.setSpacing(10);
        Circle photo = new Circle(15);

        Boolean check = true;

        DirectoryStream<Path> initial = null;
        try {
            initial = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getUser()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        for(Path path:initial){
            if (path.getFileName().toString().split("\\.")[0].equals(user.getId())){
                Image image = new Image(path.toUri().toString());
                photo.setFill(new ImagePattern(image));
                check = false;
            }
        }

        if(check){
            Image image = new Image(FXUtils.getDefaultImagePath().getDefaultUser());
            photo.setFill(new ImagePattern(image));
        }



        Text iconBan = GlyphsDude.createIcon(FontAwesomeIcon.BAN, "0.8em");
        FXButton banButton = new FXButton("",iconBan, Status.DANGER);
        banButton.getStyleClass().add("deleted-button-card");

        photo.getStyleClass().add("user-photo");

        VBox firstNameBox = new VBox();
        VBox.setVgrow(firstNameBox,Priority.ALWAYS);
        firstNameBox.setId("username-box");


        Label firstName = new Label(user.getFirstName());
        firstName.getStyleClass().add("username-label");

        firstName.setAlignment(Pos.BASELINE_LEFT);

        firstNameBox.getChildren().add(firstName);

        base.getChildren().add(photo);
        base.getChildren().add(firstNameBox);
        base.getChildren().add(banButton);

        base.setAlignment(Pos.CENTER);

        FXCard card = new FXCard(base);
        card.getStyleClass().add("user-card");

        banButton.setOnMouseClicked(mouseEvent -> {
            VBox warning = new VBox();
            warning.setId("warningPop");
            HBox exitBar = new HBox();
            exitBar.setId("exit-bar");
            VBox warningBox = new VBox();
            VBox.setVgrow(warningBox,Priority.ALWAYS);
            warningBox.setSpacing(30);
            warning.getProperties().put("completed", true);

            warningBox.setAlignment(Pos.CENTER);
            HBox.setHgrow(exitBar,Priority.ALWAYS);
            exitBar.setAlignment(Pos.BASELINE_RIGHT);

            HBox confirmButtonBox = new HBox();
            confirmButtonBox.setSpacing(60);

            confirmButtonBox.setAlignment(Pos.CENTER);

            String nameCoTeam = user.getFirstName();

            Label warningLabel = new Label("Do you want to ban " + nameCoTeam +"?");

            FXButton exitButton = new FXButton("x");
            exitButton.setId("exit-button");

            FXButton yesButton = new FXButton("Yes",Status.DEFAULT);
            yesButton.setId("yes-button");

            FXButton noButton = new FXButton("No",Status.DANGER);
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
                box.getChildren().remove(card);
                newBlackListCollection.add(new UserBlackList(new UserBlackList.UserBlackListId(user.getUsername(), event.getId())));
                userForUnban.remove(new UserBlackList.UserBlackListId(user.getUsername(), event.getId()));
                showMember.getChildren().add(createUserCardBan(user, box, event));
                FXComponentRouter.pop();

            });

            noButton.setOnMouseClicked(mouseEvent1 -> {
                FXComponentRouter.pop();
            });

            FXComponentRouter.push(warning);

    });

        return card;
    }

    public FXCard createUserCardBan(User user, VBox box, Event event){

        HBox base = new HBox();
        base.setSpacing(10);
        Circle photo = new Circle(15);

        Boolean check = true;

        DirectoryStream<Path> initial = null;
        try {
            initial = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getUser()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        for(Path path:initial){
            if (path.getFileName().toString().split("\\.")[0].equals(user.getId())){
                Image image = new Image(path.toUri().toString());
                photo.setFill(new ImagePattern(image));
                check = false;
            }
        }

        if(check){
            Image image = new Image(FXUtils.getDefaultImagePath().getDefaultUser());
            photo.setFill(new ImagePattern(image));
        }



        Text iconUnBan = GlyphsDude.createIcon(FontAwesomeIcon.ARROW_CIRCLE_ALT_RIGHT, "0.8em");
        FXButton banButton = new FXButton("",iconUnBan, Status.SUCCESS);
        banButton.getStyleClass().add("deleted-button-card");

        photo.getStyleClass().add("user-photo");

        VBox firstNameBox = new VBox();
        VBox.setVgrow(firstNameBox,Priority.ALWAYS);
        firstNameBox.setId("username-box");


        Label firstName = new Label(user.getFirstName());
        firstName.getStyleClass().add("username-label");

        firstName.setAlignment(Pos.BASELINE_LEFT);

        firstNameBox.getChildren().add(firstName);

        base.getChildren().add(photo);
        base.getChildren().add(firstNameBox);
        base.getChildren().add(banButton);

        base.setAlignment(Pos.CENTER);

        FXCard card = new FXCard(base);
        card.getStyleClass().add("user-card");

        banButton.setOnMouseClicked(mouseEvent -> {
            VBox warning = new VBox();
            warning.setId("warningPop");
            HBox exitBar = new HBox();
            exitBar.setId("exit-bar");
            VBox warningBox = new VBox();
            VBox.setVgrow(warningBox,Priority.ALWAYS);
            warningBox.setSpacing(30);
            warning.getProperties().put("completed", true);

            warningBox.setAlignment(Pos.CENTER);
            HBox.setHgrow(exitBar,Priority.ALWAYS);
            exitBar.setAlignment(Pos.BASELINE_RIGHT);

            HBox confirmButtonBox = new HBox();
            confirmButtonBox.setSpacing(60);

            confirmButtonBox.setAlignment(Pos.CENTER);

            String nameCoTeam = user.getFirstName();

            Label warningLabel = new Label("Do you want to unban " + nameCoTeam +"?");

            FXButton exitButton = new FXButton("x");
            exitButton.setId("exit-button");

            FXButton yesButton = new FXButton("Yes",Status.DEFAULT);
            yesButton.setId("yes-button");

            FXButton noButton = new FXButton("No",Status.DANGER);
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
                box.getChildren().remove(card);
                newBlackListCollection.remove(new UserBlackList.UserBlackListId(user.getUsername(), event.getId()));
                userForUnban.add(new UserBlackList(new UserBlackList.UserBlackListId(user.getUsername(), event.getId())));
                showMember.getChildren().add(createUserCard(user, box, event));
                FXComponentRouter.pop();

            });

            noButton.setOnMouseClicked(mouseEvent1 -> {
                FXComponentRouter.pop();
            });

            FXComponentRouter.push(warning);

        });

        return card;
    }

    public LocalDateTime tranToLocalDateTime(String date,String time){
        return LocalDateTime.parse(date + " "+ time,FXUtils.getDefaultDateTimeFormatter().getDateTimeFormatter());

    }

    public FXDateCard crateActCard(Activity activity, ActivityCollection activityCollection, VBox box){
        HBox base = new HBox();

        Text iconDeleted = GlyphsDude.createIcon(FontAwesomeIcon.TRASH, "0.8em");

        HBox nameBase = new HBox();
        HBox.setHgrow(nameBase, Priority.ALWAYS);
        FXButton deletedButton = new FXButton("",iconDeleted, Status.DANGER);

        deletedButton.getStyleClass().add("deleted-button-card");
        nameBase.getChildren().add(new Label(activity.getName()));
        base.getChildren().add(nameBase);


        LocalDateTime startTime = activity.getTime().getStart();
        LocalDateTime endTime = activity.getTime().getEnd();

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");


        Label startAndEndTime = new Label(startTime.format(timeFormatter)+ " - " + endTime.format(timeFormatter));

        base.getChildren().add(startAndEndTime);

        base.getChildren().add(deletedButton);
        FXDateCard card = new FXDateCard(base);

        card.getStyleClass().add("date-card");

        if(activity.getTime().getStart().getDayOfWeek().toString() == "SUNDAY"){
            card.setDateState(FXDateCard.State.SUNDAY);
        }else if(activity.getTime().getStart().getDayOfWeek().toString() == "MONDAY"){
            card.setDateState(FXDateCard.State.MONDAY);
        }else if(activity.getTime().getStart().getDayOfWeek().toString() == "TUESDAY"){
            card.setDateState(FXDateCard.State.TUESDAY);
        }else if(activity.getTime().getStart().getDayOfWeek().toString() == "WEDNESDAY"){
            card.setDateState(FXDateCard.State.WEDNESDAY);
        }else if(activity.getTime().getStart().getDayOfWeek().toString() == "THURSDAY"){
            card.setDateState(FXDateCard.State.THURSDAY);
        }else if(activity.getTime().getStart().getDayOfWeek().toString() == "FRIDAY"){
            card.setDateState(FXDateCard.State.FRIDAY);
        }else if(activity.getTime().getStart().getDayOfWeek().toString() == "SATURDAY"){
            card.setDateState(FXDateCard.State.SATURDAY);
        }

        deletedButton.setOnMouseClicked(mouseEvent -> {
            box.getChildren().remove(card);
            activityCollection.remove(activity);
        });

        card.setOnMouseClicked(mouseEvent -> {

            VBox description = new VBox();
            description.setId("description-pop");
            HBox exitBar = new HBox();
            exitBar.setId("exit-bar");
            VBox descriptionBox = new VBox();
            descriptionBox.setId("description-box");
            VBox.setVgrow(descriptionBox,Priority.ALWAYS);
            descriptionBox.setSpacing(30);
            description.getProperties().put("completed", true);

            VBox descriptionBoxLabel = new VBox();

            descriptionBoxLabel.setAlignment(Pos.CENTER);
            descriptionBoxLabel.setId("description-box-label");

            Label descriptionLabel = new Label(activity.getDescription());

            description.setAlignment(Pos.TOP_CENTER);
            HBox.setHgrow(exitBar,Priority.ALWAYS);
            exitBar.setAlignment(Pos.BASELINE_RIGHT);

            FXButton exitButton = new FXButton("x");
            exitButton.setId("exit-button");

            descriptionBox.getChildren().add(descriptionLabel);

            descriptionBoxLabel.getChildren().add(descriptionBox);


            exitBar.getChildren().add(exitButton);

            description.getChildren().add(exitBar);
            description.getChildren().add(descriptionBoxLabel);



            FXComponentRouter.push(description);


        });

        return card;
    }

    @Override
    public void initialize() {
        Platform.runLater(() -> {

            VBox showSchedule = (VBox) getRoot().lookup("#show-schedule");
            showSchedule.getChildren().clear();
            showSchedule.setSpacing(5);

            showMember = (VBox) getRoot().lookup("#show-member");
            showMember.getChildren().clear();


            if (getData() != null && getData() instanceof EventManagerController.Data data) {
                try {
                    userBlackListCollection = new UserBlackListCollection();
                    newBlackListCollection = new UserBlackListCollection();
                    userForUnban = new UserBlackListCollection();

                    CSVReader<Event> eventCSVReader = null;
                    eventCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getEvent());
                    eventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());
                    EventCollection eventCollection = new EventCollection();
                    eventCSVReader.exportAll(Event::new, eventCollection);
                    eventCSVReader.close();

                    CSVReader<Activity> activityCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getActivity());
                    activityCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
                    ActivityCollection activityCollection = new ActivityCollection();
                    activityCSVReader.exportAll(Activity::new, activityCollection);
                    activityCSVReader.close();

                    CSVReader<UserEvent> userEventCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserEvent());
                    userEventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserEventCSVFields());
                    UserEventCollection userEventCollection = new UserEventCollection();
                    userEventCSVReader.exportAll(UserEvent::new, userEventCollection);
                    userEventCSVReader.close();

                    CSVReader<UserBlackList> userBlackListCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserBlackList());
                    userBlackListCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserBlackListCSVFields());
                    userBlackListCSVReader.exportAll(UserBlackList::new, userBlackListCollection);
                    userBlackListCSVReader.close();

                    Event event = eventCollection.find(data.eventId());



                    FXButton saveAllButton = new FXButton("< Save and back to "+event.getName() + ".");
                    saveAllButton.setId("saveAllButton");

                    VBox buttonAndLabelBox = new VBox();
                    VBox buttonBox = new VBox();
                    buttonBox.setId("button-box");
                    VBox.setVgrow(buttonBox,Priority.ALWAYS);
                    buttonBox.setAlignment(Pos.BASELINE_LEFT);



                    buttonBox.getChildren().add(saveAllButton);

                    buttonAndLabelBox.getChildren().add(buttonBox);

                    Label scheduleLabel = new Label("Schedule");
                    scheduleLabel.setId("schedule-label");

                    VBox labelBox = new VBox(scheduleLabel);
                    VBox.setVgrow(labelBox,Priority.ALWAYS);
                    labelBox.setAlignment(Pos.CENTER);

                    buttonAndLabelBox.getChildren().add(labelBox);

                    showSchedule.getChildren().add(buttonAndLabelBox);

                    LocalDateTime temp = data.interval().getStart();

                    DateTimeFormatter format = DateTimeFormatter.ISO_DATE;

                    while(!(temp.toLocalDate().isAfter(data.interval().getEnd().toLocalDate()))){
                        VBox mainVBox = new VBox();
                        mainVBox.setId("main-vbox");
                        mainVBox.setAlignment(Pos.CENTER);

                        mainVBox.setSpacing(5);

                        Label date = new Label(temp.format(format) +" "+ temp.getDayOfWeek());

                        VBox vbox = new VBox();
                        vbox.setId("vbox");
                        vbox.setAlignment(Pos.CENTER);
                        vbox.setSpacing(10);

                        vbox.getChildren().add(date);

                        VBox scheduleBox = new VBox();

                        scheduleBox.setId("schedule-box");
                        scheduleBox.setSpacing(10);
                        scheduleBox.setAlignment(Pos.TOP_CENTER);

                        vbox.getChildren().add(scheduleBox);

                        FXButton addButton = new FXButton("Add");
                        addButton.setId("add-button");


                        ScrollPane scheduleBoxScrollPane = new ScrollPane();
                        scheduleBoxScrollPane.setContent(scheduleBox);
                        scheduleBoxScrollPane.setId("scheduleBoxScrollPane");

                        vbox.getChildren().add(scheduleBoxScrollPane);

                        showSchedule.getChildren().add(mainVBox);
                        showSchedule.getChildren().add(vbox);
                        for(Activity act: activityCollection.getModelUnmodifiable().stream().filter(activity -> activity.getParentId().equals(data.eventId())).sorted((Comparator.comparing(o -> o.getTime().getStart()))).toList()){
                            LocalDate localDateAct = LocalDate.parse(act.getTime().getStart().format(format));
                            LocalDate localDateTemp = LocalDate.parse(temp.format(format));
                            if(localDateAct.equals(localDateTemp)){
                                FXDateCard dateCard = crateActCard(act,activityCollection,scheduleBox);
                                scheduleBox.getChildren().add(dateCard);
                            }
                        }

                        LocalDateTime finalTemp = temp;
                        addButton.setOnMouseClicked(mouseEvent -> {
                            VBox addActivityPop = new VBox();
                            addActivityPop.setId("add-activity-pop");

                            addActivityPop.getProperties().put("completed", true);

                            addActivityPop.setAlignment(Pos.TOP_CENTER);

                            HBox exitBar = new HBox();
                            exitBar.getStyleClass().add("exit-bar");
                            HBox.setHgrow(exitBar,Priority.ALWAYS);

                            FXButton exitButton = new FXButton("x");
                            exitButton.getStyleClass().add("exit-button");
                            exitBar.setAlignment(Pos.BASELINE_RIGHT);

                            FXButton saveButton = new FXButton("Save");

                            FXTextField actNameTextField = new FXTextField("Activity name");
                            actNameTextField.setRegex(".+","Contain at least 1 letter");
                            actNameTextField.setId("act-name-text-field");


                            FXTextField startTimeTextField = new FXTextField("Start Time");
                            startTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","ex.00:00");
                            startTimeTextField.setId("start-time-text-field");
                            startTimeTextField.setBoxWidth(140);


                            FXTextField endTimeTextField = new FXTextField("End Time");
                            endTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","ex.00:00");
                            endTimeTextField.setId("end-time-text-field");
                            endTimeTextField.setBoxWidth(140);

                            TextArea description = new TextArea();
                            description.setId("description-area");

                            exitBar.getChildren().add(exitButton);

                            Label descriptionHead = new Label("Description");

                            HBox textFieldBar = new HBox();
                            textFieldBar.setId("text-field-bar-in-pop");
                            textFieldBar.setAlignment(Pos.CENTER);
                            textFieldBar.setSpacing(10);

                            textFieldBar.getChildren().add(actNameTextField);
                            textFieldBar.getChildren().add(startTimeTextField);
                            textFieldBar.getChildren().add(endTimeTextField);

                            addActivityPop.getChildren().add(exitBar);
                            addActivityPop.getChildren().add(textFieldBar);
                            addActivityPop.getChildren().add(descriptionHead);
                            addActivityPop.getChildren().add(description);
                            addActivityPop.getChildren().add(saveButton);

                            exitButton.setOnMouseClicked(mouseEvent1 -> {
                                FXComponentRouter.pop();
                            });

                            saveButton.setOnMouseClicked(mouseEvent1 -> {

                                if(actNameTextField.getTextField().getText().isEmpty() || startTimeTextField.getTextField().getText().isEmpty() || endTimeTextField.getTextField().getText().isEmpty() || description.getText().isEmpty()){
                                    saveButton.setStatus(Status.DANGER);
                                }else{
                                    DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
                                    LocalTime start = LocalTime.parse(startTimeTextField.getTextField().getText(),timeFormatter);
                                    LocalTime end = LocalTime.parse(endTimeTextField.getTextField().getText(),timeFormatter);
                                    if(start.isAfter(end)){
                                        saveButton.setStatus(Status.DANGER);
                                    }else{
                                        LocalDateTime startAct = tranToLocalDateTime(finalTemp.format(format),startTimeTextField.getTextField().getText());
                                        LocalDateTime endAct = tranToLocalDateTime(finalTemp.format(format),endTimeTextField.getTextField().getText());
                                        Activity activity = new Activity(activityCollection.generate(),data.eventId(),actNameTextField.getTextField().getText(),description.getText(), new Interval<>(startAct, endAct));
                                        activityCollection.add(activity);
                                        scheduleBox.getChildren().clear();
                                        for(Activity activity1:activityCollection.getModelUnmodifiable().stream().filter(activity1 -> activity1.getParentId().equals(data.eventId()) && activity1.getTime().getStart().toLocalDate().equals(finalTemp.toLocalDate())).sorted(Comparator.comparing(o -> o.getTime().getStart())).toList()){
                                            LocalDate localDateAct2 = LocalDate.parse(activity1.getTime().getStart().format(format));
                                            if(localDateAct2.equals(finalTemp.toLocalDate())){
                                                FXDateCard dateCard = crateActCard(activity1,activityCollection,scheduleBox);
                                                scheduleBox.getChildren().add(dateCard);
                                            }
                                        }

                                        FXComponentRouter.pop();
                                    }
                                }
                            });

                            FXComponentRouter.push(addActivityPop);

                        });

                        vbox.getChildren().add(addButton);

                        temp = temp.plusDays(1);

                    }

                    showMember.setSpacing(5);

                    VBox mainMemberVbox = new VBox();
                    mainMemberVbox.setId("main-member-vbox");



                    for(UserEvent userEvent:userEventCollection.getModelUnmodifiable().stream().filter(userEvent -> userEvent.getId().getEventId().equals(event.getId())).toList()){
                        CSVReader<User> userCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUser());
                        userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
                        UserCollection userCollection = new UserCollection();
                        userCSVReader.exportAll(User::new, userCollection);
                        userCSVReader.close();


                        User user = userCollection.find(userEvent.getId().getUsername());

                        FXCard userCard = createUserCard(user,showMember,event);
                        showMember.getChildren().add(userCard);
                    }


                    CSVReader<User> userCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUser());
                    userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
                    UserCollection userCollection = new UserCollection();
                    userCSVReader.exportAll(User::new, userCollection);
                    userCSVReader.close();

                    for(User user:userBlackListCollection.getModelUnmodifiable().stream().filter(userBlackList -> userBlackList.getId().getRefId().equals(event.getId())).map(userBlackList -> userCollection.find(userBlackList.getId().getUsername())).toList()){
                        FXCard userBanCard = createUserCardBan(user,showMember,event);
                        showMember.getChildren().add(userBanCard);
                    }



                    saveAllButton.setOnMouseClicked(mouseEvent -> {
                        try {
                            CSVWriter<Activity> activityCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getActivity());
                            activityCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
                            activityCSVWriter.writeAll(activityCollection);
                            activityCSVWriter.close();

                            for (UserBlackList userBlackList : newBlackListCollection.getModelUnmodifiable()) {
                                userEventCollection.remove(new UserEvent.UserEventId(userBlackList.getId().getUsername(), userBlackList.getId().getRefId()));
                            }
                            CSVWriter<UserEvent> userEventCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUserEvent());
                            userEventCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserEventCSVFields());
                            userEventCSVWriter.writeAll(userEventCollection);
                            userEventCSVWriter.close();

                            CSVReader<CoTeam> coTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getCoTeam());
                            coTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getCoTeamCSVFields());
                            CoTeamCollection coTeamCollection = new CoTeamCollection();
                            coTeamCSVReader.exportAll(CoTeam::new, coTeamCollection);
                            coTeamCSVReader.close();

                            UserBlackListCollection forRemove = new UserBlackListCollection();

                            for (UserBlackList userBlackList : newBlackListCollection.getModelUnmodifiable()) {
                                userBlackListCollection.getModelUnmodifiable().stream().filter(userBlackList1 -> userBlackList1.getId().getUsername().equals(userBlackList.getId().getUsername())).forEach(userBlackList1 -> {
                                    CoTeam coTeam = coTeamCollection.find(userBlackList1.getId().getRefId());
                                    if (coTeam != null && coTeam.getEventId().equals(event.getId()))
                                        forRemove.add(new UserBlackList(new UserBlackList.UserBlackListId(userBlackList.getId().getUsername(), userBlackList1.getId().getRefId())));
                                });
                            }

                            forRemove.getModelUnmodifiable().forEach(userBlackList -> userBlackListCollection.remove(userBlackList.getId()));

                            userBlackListCollection.addAll(newBlackListCollection.getModelUnmodifiable());
                            userForUnban.getModelUnmodifiable().forEach(userBlackList -> userBlackListCollection.remove(userBlackList.getId()));
                            CSVWriter<UserBlackList> userBlackListCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUserBlackList());
                            userBlackListCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserBlackListCSVFields());
                            userBlackListCSVWriter.writeAll(userBlackListCollection);
                            userBlackListCSVWriter.close();


                            CSVReader<UserCoTeam> userCoTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
                            userCoTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
                            UserCoTeamCollection userCoTeamCollection = new UserCoTeamCollection();
                            userCoTeamCSVReader.exportAll(UserCoTeam::new, userCoTeamCollection);
                            userCoTeamCSVReader.close();


                            UserCoTeamCollection fowWrite = new UserCoTeamCollection();
                            for (UserBlackList userBlackList : newBlackListCollection.getModelUnmodifiable()) {
                                fowWrite.addAll(userCoTeamCollection.getModelUnmodifiable().stream().filter(userCoTeam -> userCoTeam.getId().getUsername().equals(userBlackList.getId().getUsername()) && coTeamCollection.find(userCoTeam.getId().getCoTeamId()).getEventId().equals(event.getId())).toList());
                            }

                            UserCoTeamCollection forWrite2 = new UserCoTeamCollection();
                            forWrite2.addAll(userCoTeamCollection.getModelUnmodifiable());
                            fowWrite.getModelUnmodifiable().forEach(userCoTeam -> forWrite2.remove(userCoTeam.getId()));

                            CSVWriter<UserCoTeam> userCoTeamCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
                            userCoTeamCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
                            userCoTeamCSVWriter.writeAll(forWrite2);
                            userCoTeamCSVWriter.close();

                            FXComponentRouter.set("eventManager",FXComponentRouter.Layout.CENTER,data.eventId());
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

        });

    }
}