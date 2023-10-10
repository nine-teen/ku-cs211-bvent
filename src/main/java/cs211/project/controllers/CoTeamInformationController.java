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
import javafx.scene.control.ScrollPane;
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

public class CoTeamInformationController extends FXController {

    private DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public FXCard createUserCard(User user, VBox box, cs211.project.models.CoTeam coTeam){

        HBox base = new HBox();
        base.setSpacing(10);
        Circle photo = new Circle(15);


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
        return LocalDateTime.parse(date + " "+ time,format);

    }

    public FXDateCard crateActCard(Activity activity, cs211.project.models.CoTeam coTeam, VBox box){
        HBox base = new HBox();

        Text iconDeleted = GlyphsDude.createIcon(FontAwesomeIcon.TRASH, "0.8em");

        HBox nameBase = new HBox();
        HBox.setHgrow(nameBase, Priority.ALWAYS);

        nameBase.getChildren().add(new Label(activity.getName()));
        base.getChildren().add(nameBase);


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

            //chat or join

            Label joinLabel = new Label("Join");
            joinLabel.setId("join-label");
            Label chatLabel = new Label("Chat");
            chatLabel.setId("chat-label");

            showSchedule.getChildren().add(scheduleLabel);

            VBox joinOrChatBox = (VBox)  getRoot().lookup("#join-or-chat-vbox");


            VBox showMember = (VBox) getRoot().lookup("#show-member");
            showMember.getChildren().clear();

            joinOrChatBox.getChildren().add(chatLabel);


            LocalDateTime x = LocalDateTime.of(2000, Month.JANUARY, 5, 12, 30);
            LocalDateTime y = LocalDateTime.of(2000,Month.JANUARY,8,12,40);
            LocalDateTime x2 = LocalDateTime.of(2000, Month.JANUARY, 6, 12, 30);
            LocalDateTime x3 = LocalDateTime.of(2000, Month.JANUARY, 7, 12, 30);
            LocalDateTime x4 = LocalDateTime.of(2000, Month.JANUARY, 8, 12, 30);


            Activity act1 = new Activity("1","PoPo","play","asdf",new Interval<>(x,y));
            Activity act2 = new Activity("2","PoPo","sleep","asdf",new Interval<>(x,y));
            Activity act3 = new Activity("3","PoPo","eat","asdf",new Interval<>(x,y));
            Activity act4 = new Activity("4","PoPo","dance","asdf",new Interval<>(x,y));
            Activity act5 = new Activity("5","PoPo","dance","asdf",new Interval<>(x,y));
            Activity act6 = new Activity("6","PoPo","dance","asdf",new Interval<>(x,y));


            CoTeam coTeam = (new CoTeam("010","","asd",5,new Interval<>(x,y)));

            coTeam.getActivities().add(act1);
            coTeam.getActivities().add(act2);
            coTeam.getActivities().add(act3);
            coTeam.getActivities().add(act4);
            coTeam.getActivities().add(act5);
            coTeam.getActivities().add(act6);


//
            coTeam.getMembers().add(new User("somsark","pornchai","1234555","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","1234556","pass"));
            coTeam.getMembers().add(new User("somsark","pornchai","1234557","pass"));
//            coTeam.getMembers().add(new User("somsark","pornchai","1234550","pass"));
//            coTeam.getMembers().add(new User("somsark","pornchai","1234566","pass"));
//            coTeam.getMembers().add(new User("somsark","pornchai","12345w56","pass"));
//            coTeam.getMembers().add(new User("somsark","pornchai","12345d57","pass"));
//            coTeam.getMembers().add(new User("somsark","pornchai","1234v558","pass"));
//            coTeam.getMembers().add(new User("somsark","pornchai","1234s555","pass"));
//            coTeam.getMembers().add(new User("somsark","pornchai","123e4556","pass"));
//            coTeam.getMembers().add(new User("somsark","pornchai","1234d557","pass"));
//            coTeam.getMembers().add(new User("somsark","pornchai","123a4558","pass"));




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


                ScrollPane scheduleBoxScrollPane = new ScrollPane();
                scheduleBoxScrollPane.setContent(scheduleBox);
                scheduleBoxScrollPane.setId("scheduleBoxScrollPane");

                vbox.getChildren().add(scheduleBoxScrollPane);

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
