package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.*;
import cs211.project.models.*;
import cs211.project.services.FXComponentRouter;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class CoTeamScheduleManagerController extends FXController {

    private DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public FXCard createUserCard(User user, VBox box, cs211.project.models.CoTeam coTeam){

        HBox base = new HBox();
        base.setSpacing(10);
        Circle photo = new Circle(15);

        Text iconBan = GlyphsDude.createIcon(FontAwesomeIcon.BAN, "0.8em");
        FXButton banButton = new FXButton("",iconBan, Status.DANGER);
        banButton.getStyleClass().add("deleted-button-card");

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
                coTeam.getMembers().remove(user);
                FXComponentRouter.pop();

            });

            noButton.setOnMouseClicked(mouseEvent1 -> {
                FXComponentRouter.pop();
            });

            FXComponentRouter.push(warning);

        });

        return card;
    }

    public LocalDateTime tranToLocalDateTime(String date, String time){
        return LocalDateTime.parse(date + " "+ time,format);

    }

    public FXDateCard crateActCard(Activity activity, cs211.project.models.CoTeam coTeam, VBox box){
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
            coTeam.getActivities().remove(activity);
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
        Platform.runLater(()->{
            VBox showSchedule = (VBox) getRoot().lookup("#show-schedule");
            showSchedule.getChildren().clear();
            showSchedule.setSpacing(5);

            Label scheduleLabel = new Label("Schedule");
            scheduleLabel.setId("schedule-label");

            showSchedule.getChildren().add(scheduleLabel);


            VBox showMember = (VBox) getRoot().lookup("#show-member");
            showMember.getChildren().clear();


            LocalDateTime x = LocalDateTime.of(2000, Month.JANUARY, 5, 12, 30);
            LocalDateTime y = LocalDateTime.of(2000,Month.JANUARY,8,12,40);
            LocalDateTime x2 = LocalDateTime.of(2000, Month.JANUARY, 6, 12, 30);
            LocalDateTime x3 = LocalDateTime.of(2000, Month.JANUARY, 7, 12, 30);
            LocalDateTime x4 = LocalDateTime.of(2000, Month.JANUARY, 8, 12, 30);

//
//            Activity act1 = new Activity("1","play","asdf",new Interval<>(x,y));
//            Activity act2 = new Activity("2","sleep","asdf",new Interval<>(x2,y));
//            Activity act3 = new Activity("3","eat","asdf",new Interval<>(x3,y));
//            Activity act4 = new Activity("4","dance","asdf",new Interval<>(x4,y));


            CoTeam coTeam = (new CoTeam("010","","asd",5,new Interval<>(x,y)));

//            coTeam.getActivities().add(act1);
//            coTeam.getActivities().add(act2);
//            coTeam.getActivities().add(act3);
//            coTeam.getActivities().add(act4);

//        event.getActivities().getModels().add(act1);
//        event.getActivities().getModels().add(act2);
//        event.getActivities().getModels().add(act3);
//        event.getActivities().getModels().add(act4);
//
            coTeam.getMembers().add(new User("somsark","pornchai","1234555","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","1234556","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","1234557","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","1234550","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","1234566","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","12345w56","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","12345d57","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","1234v558","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","1234s555","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","123e4556","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","1234d557","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","123a4558","pass"));




            LocalDateTime temp = x;

            DateTimeFormatter format = DateTimeFormatter.ISO_DATE;

            while(!(temp.isAfter(y))){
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

                showSchedule.setAlignment(Pos.CENTER);

                showSchedule.getChildren().add(mainVBox);
                showSchedule.getChildren().add(vbox);
                for(Activity act: coTeam.getActivities().getModelUnmodifiable()){
                    LocalDate localDateAct = LocalDate.parse(act.getTime().getStart().format(format));
                    LocalDate localDateTemp = LocalDate.parse(temp.format(format));
                    if(localDateAct.equals(localDateTemp)){
                        FXDateCard dateCard = crateActCard(act,coTeam,scheduleBox);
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
                    actNameTextField.setId("act-name-text-field");


                    FXTextField startTimeTextField = new FXTextField("Start Time");
                    startTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
                    startTimeTextField.setId("start-time-text-field");
                    startTimeTextField.setBoxWidth(140);


                    FXTextField endTimeTextField = new FXTextField("End Time");
                    endTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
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
                            UUID id = UUID.randomUUID();
                            DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_DATE;
                            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
                            LocalTime start = LocalTime.parse(startTimeTextField.getTextField().getText(),timeFormatter);
                            LocalTime end = LocalTime.parse(endTimeTextField.getTextField().getText(),timeFormatter);
                            if(start.isAfter(end)){
                                saveButton.setStatus(Status.DANGER);
                            }else{
                                LocalDateTime startAct = tranToLocalDateTime(finalTemp.format(format),startTimeTextField.getTextField().getText());
                                LocalDateTime endAct = tranToLocalDateTime(coTeam.getTime().getEnd().format(dateFormatter),endTimeTextField.getTextField().getText());
                                Activity activity = new Activity(id.toString(),"fjsal;kfjsdal;fjskl;fjfl;aj;f",actNameTextField.getTextField().getText(),description.getText(),new Interval<LocalDateTime>(startAct,endAct));
                                for(Activity act: coTeam.getActivities().getModelUnmodifiable()){
                                    LocalDate localDateAct = LocalDate.parse(act.getTime().getStart().format(format));
                                    LocalDate localDateTemp = activity.getTime().getStart().toLocalDate();
                                    if(localDateAct.equals(localDateTemp)){
                                        scheduleBox.getChildren().clear();
                                        coTeam.getActivities().add(activity);
                                        coTeam.getActivities().add(activity);
                                        List<Activity> activityArrayList = coTeam.getActivities().getModelUnmodifiable().stream().sorted(Comparator.comparing(o -> o.getTime().getStart())).toList();
                                        for(Activity activity1:activityArrayList){
                                            LocalDate localDateAct2 = LocalDate.parse(activity1.getTime().getStart().format(format));
                                            LocalDate localDateTemp2 = LocalDate.parse(finalTemp.format(format));
                                            if(localDateAct2.equals(localDateTemp2)){
                                                FXDateCard dateCard = crateActCard(activity1,coTeam,scheduleBox);
                                                scheduleBox.getChildren().add(dateCard);
                                            }
                                        }
                                        FXComponentRouter.pop();
                                    }
                                }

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


            for(User user:coTeam.getMembers().getModelUnmodifiable()){
                FXCard userCard = createUserCard(user,showMember,coTeam);
                showMember.getChildren().add(userCard);
            }

        });


}
}
