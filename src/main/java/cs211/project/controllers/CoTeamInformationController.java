package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.*;
import cs211.project.cs211661project.BVent;
import cs211.project.models.*;
import cs211.project.models.collection.ActivityCollection;
import cs211.project.models.collection.CoTeamCollection;
import cs211.project.models.collection.UserCoTeamCollection;
import cs211.project.models.collection.UserCollection;
import cs211.project.services.CSVReader;
import cs211.project.services.CSVWriter;
import cs211.project.services.FXComponentRouter;
import cs211.project.services.FXUtils;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CoTeamInformationController extends FXController {


    public FXCard createUserCard(User user){

        HBox base = new HBox();
        base.setSpacing(10);
        Circle photo = new Circle(15);

        boolean check = true;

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
        photo.getStyleClass().add("user-photo");

        VBox firstNameBox = new VBox();
        VBox.setVgrow(firstNameBox, Priority.ALWAYS);
        firstNameBox.setId("username-box");


        Label firstName = new Label(user.getFirstName());
        firstName.getStyleClass().add("username-label");

        firstName.setAlignment(Pos.BASELINE_LEFT);

        firstNameBox.getChildren().add(firstName);

        base.getChildren().add(photo);
        base.getChildren().add(firstNameBox);

        base.setAlignment(Pos.CENTER);

        FXCard card = new FXCard(base);
        card.getStyleClass().add("user-card");


        return card;
    }

    public LocalDateTime tranToLocalDateTime(String date, String time){
        return LocalDateTime.parse(date + " "+ time, FXUtils.getDefaultDateTimeFormatter().getDateTimeFormatter());

    }

    public FXDateCard crateActCard(Activity activity){
        HBox base = new HBox();

        HBox nameBase = new HBox();
        HBox.setHgrow(nameBase, Priority.ALWAYS);

        nameBase.getChildren().add(new Label(activity.getName()));
        base.getChildren().add(nameBase);

        LocalDateTime now = LocalDateTime.now();
        activity.setFinished(now.isAfter(activity.getTime().getEnd()));

        LocalDateTime startTime = activity.getTime().getStart();
        LocalDateTime endTime = activity.getTime().getEnd();

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");


        Label startAndEndTime = new Label(startTime.format(timeFormatter)+ " - " + endTime.format(timeFormatter));

        base.getChildren().add(startAndEndTime);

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
        if(activity.isFinished()){
            card.getStyleClass().clear();
            card.getStyleClass().add("finish-act");
        }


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

            exitButton.setOnAction(actionEvent -> FXComponentRouter.pop());



            FXComponentRouter.push(description);


        });

        return card;
    }


    public record Data(String eventId, String coTeamId) {
    }

    @Override
    public void initialize() {
        Platform.runLater(()->{
            VBox showSchedule = (VBox) getRoot().lookup("#show-schedule");
            showSchedule.getChildren().clear();
            showSchedule.setSpacing(5);




            if (getData() != null && getData() instanceof CoTeamController.Data data) {

                CSVReader<Activity> activityCSVReader = null;
                try {
                    activityCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getActivity());
                    activityCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getActivityCSVFields());
                    ActivityCollection activityCollection2 = new ActivityCollection();
                    activityCSVReader.exportAll(Activity::new, activityCollection2);
                    activityCSVReader.close();

                    CSVReader<UserCoTeam> userCoTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
                    userCoTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
                    UserCoTeamCollection tmp2 = new UserCoTeamCollection();
                    userCoTeamCSVReader.exportAll(UserCoTeam::new, tmp2);
                    userCoTeamCSVReader.close();
                    UserCoTeamCollection userCoTeamCollection = new UserCoTeamCollection();
                    userCoTeamCollection.addAll(tmp2.getModelUnmodifiable().stream().filter(userCoTeam -> userCoTeam.getId().getCoTeamId().equals(data.coTeamId())).toList());

                    CoTeamCollection coTeamCollection = new CoTeamCollection();
                    CSVReader<CoTeam> coTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getCoTeam());
                    coTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getCoTeamCSVFields());
                    coTeamCSVReader.exportAll(CoTeam::new, coTeamCollection);
                    coTeamCSVReader.close();

                    CoTeam coTeam = coTeamCollection.find(data.coTeamId());

                    FXButton backButton = new FXButton("< Back");
                    backButton.setId("backButton");

                    VBox buttonAndLabelBox = new VBox();
                    VBox buttonBox = new VBox();
                    buttonBox.setId("button-box");
                    VBox.setVgrow(buttonBox,Priority.ALWAYS);
                    buttonBox.setAlignment(Pos.BASELINE_LEFT);

                    buttonBox.getChildren().add(backButton);

                    buttonAndLabelBox.getChildren().add(buttonBox);

                    Label scheduleLabel = new Label(coTeam.getName() + "'s Schedule");
                    scheduleLabel.setId("schedule-label");

                    VBox labelBox = new VBox(scheduleLabel);
                    VBox.setVgrow(labelBox,Priority.ALWAYS);
                    labelBox.setAlignment(Pos.CENTER);

                    buttonAndLabelBox.getChildren().add(labelBox);

                    showSchedule.getChildren().add(buttonAndLabelBox);

                    backButton.setOnMouseClicked(mouseEvent -> {
                        FXComponentRouter.set("coTeam", FXComponentRouter.Layout.CENTER, data.eventId());
                    });




                    Label joinLabel = new Label("Join");
                    joinLabel.setId("join-label");
                    Label chatLabel = new Label("Chat");
                    chatLabel.setId("chat-label");


                    VBox joinOrChatBox = (VBox)  getRoot().lookup("#join-or-chat-vbox");


                    VBox showMember = (VBox) getRoot().lookup("#show-member");
                    showMember.getChildren().clear();

                    joinOrChatBox.getChildren().clear();
                    if (userCoTeamCollection.find(new UserCoTeam.UserCoTeamId(BVent.getProperty().getUsername(), data.coTeamId())) != null) {
                        joinOrChatBox.getChildren().add(chatLabel);
                        joinOrChatBox.setOnMouseClicked(mouseEvent -> FXComponentRouter.set("chat", FXComponentRouter.Layout.CENTER, new CoTeamInformationController.Data(data.eventId(), data.coTeamId())));
                    }
                    else {
                        joinOrChatBox.getChildren().add(joinLabel);
                        joinOrChatBox.setOnMouseClicked(mouseEvent -> {
                            LocalDateTime now = LocalDateTime.now();
                                if (now.isBefore(coTeam.getTime().getStart())) {
                                    VBox warningMain = new VBox();
                                    warningMain.setAlignment(Pos.CENTER);
                                    warningMain.getStyleClass().add("warningBox");
                                    warningMain.getProperties().put("completed", true);

                                    Label warningFullLabel = new Label("This event is not yet available to join.");

                                    warningMain.getChildren().add(warningFullLabel);

                                    FXComponentRouter.push(warningMain);
                                } else if (now.isAfter(coTeam.getTime().getEnd())){
                                    VBox warningMain = new VBox();
                                    warningMain.setAlignment(Pos.CENTER);
                                    warningMain.getStyleClass().add("warningBox");
                                    warningMain.getProperties().put("completed", true);

                                    Label warningFullLabel = new Label("This event registration time has ended");

                                    warningMain.getChildren().add(warningFullLabel);

                                    FXComponentRouter.push(warningMain);
                                } else if (userCoTeamCollection.getModelUnmodifiable().size() >= coTeam.getMaxMember()) {
                                VBox warningMain = new VBox();
                                warningMain.setAlignment(Pos.CENTER);
                                warningMain.setId("warningMain");
                                warningMain.getProperties().put("completed", true);

                                Label warningFullLabel = new Label("This event is full.");
                                warningFullLabel.setId("warningFullLabel");

                                warningMain.getChildren().add(warningFullLabel);

                                FXComponentRouter.push(warningMain);
                            } else {
                                CSVWriter<UserCoTeam> userCoTeamCSVWriter = null;
                                try {
                                    userCoTeamCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
                                    userCoTeamCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
                                    tmp2.add(new UserCoTeam(new UserCoTeam.UserCoTeamId(BVent.getProperty().getUsername(), coTeam.getId())));
                                    userCoTeamCSVWriter.writeAll(tmp2);
                                    userCoTeamCSVWriter.close();

                                    FXComponentRouter.set("", FXComponentRouter.Layout.CENTER);
                                    FXComponentRouter.set("coTeamInformation", FXComponentRouter.Layout.CENTER, new CoTeamController.Data(data.eventId(), data.coTeamId()));
                                } catch (IOException e) {
                                    throw new RuntimeException(e);
                                }

                            }
                        });
                    }

                    if (userCoTeamCollection.find(new UserCoTeam.UserCoTeamId(BVent.getProperty().getUsername(), data.coTeamId())) != null) {

                        ActivityCollection activityCollection = new ActivityCollection();
                        activityCollection.addAll(activityCollection2.getModelUnmodifiable().stream().filter(activity -> activity.getParentId().equals(data.coTeamId())).toList());
                        if (!activityCollection.getTime().getStart().equals(LocalDateTime.MIN) && !activityCollection.getTime().getEnd().equals(LocalDateTime.MAX)) {
                            LocalDateTime temp = activityCollection.getTime().getStart();

                            DateTimeFormatter format = DateTimeFormatter.ISO_DATE;

                            while(!(temp.toLocalDate().isAfter(activityCollection.getTime().getEnd().toLocalDate()))){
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


                                ScrollPane scheduleBoxScrollPane = new ScrollPane();
                                scheduleBoxScrollPane.setContent(scheduleBox);
                                scheduleBoxScrollPane.setId("scheduleBoxScrollPane");

                                vbox.getChildren().add(scheduleBoxScrollPane);

                                showSchedule.getChildren().add(mainVBox);
                                showSchedule.getChildren().add(vbox);
                                for(Activity act: activityCollection.getModelUnmodifiable()){
                                    LocalDate localDateAct = LocalDate.parse(act.getTime().getStart().format(format));
                                    LocalDate localDateTemp = LocalDate.parse(temp.format(format));
                                    if(localDateAct.equals(localDateTemp)){
                                        FXDateCard dateCard = crateActCard(act);
                                        scheduleBox.getChildren().add(dateCard);
                                    }
                                }



                                temp = temp.plusDays(1);

                            }
                        }

                        showMember.setSpacing(5);

                        VBox mainMemberVbox = new VBox();
                        mainMemberVbox.setId("main-member-vbox");



                        CSVReader<User> userCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUser());
                        userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
                        UserCollection userCollection = new UserCollection();
                        userCSVReader.exportAll(User::new, userCollection);
                        userCSVReader.close();
                        for(User user:userCoTeamCollection.getModelUnmodifiable().stream().map(userCoTeam -> userCollection.find(userCoTeam.getId().getUsername())).toList()){
                            FXCard userCard = createUserCard(user);
                            showMember.getChildren().add(userCard);
                        }
                    }

                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }


        });


    }
}
