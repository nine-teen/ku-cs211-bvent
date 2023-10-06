package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXCard;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.models.CoTeam;
import cs211.project.models.Event;
import cs211.project.models.Interval;
import cs211.project.services.FXComponentRouter;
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

import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class CoTeamManagerController extends FXController {
    private boolean state = true;

    private DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm");

    public LocalDateTime tranToLocalDateTime(String date,String time){
        return LocalDateTime.parse(date + " "+ time,format);
    }
    public FXCard createFXCard(CoTeam coTeam, Event event){
        FXCard card = new FXCard();
        HBox baseCard = new HBox();
        HBox nameCoTeamBox = new HBox();
        HBox maxNumAndEditBox = new HBox();
        HBox dateAndTimeBox = new HBox();
        HBox.setHgrow(dateAndTimeBox,Priority.ALWAYS);
        dateAndTimeBox.setAlignment(Pos.BASELINE_RIGHT);
        maxNumAndEditBox.setAlignment(Pos.BASELINE_RIGHT);
        HBox.setHgrow(maxNumAndEditBox,Priority.ALWAYS);
        Label nameCoTeam = new Label(coTeam.getName());
        Integer maxNum = coTeam.getMaxMember();
        Integer currentMember = coTeam.getMembers().getModelUnmodifiable().size();
        String maxNumString = maxNum.toString();
        String currentMemberString = currentMember.toString();
        Label maxNumAndEdit = new Label(currentMemberString + "/" + maxNumString);
        Label dateAndTimeLabel = new Label(coTeam.getActivities().getTime().getStart().format(format)+ " - " +coTeam.getActivities().getTime().getEnd().format(format));
        dateAndTimeBox.getChildren().add(dateAndTimeLabel);

        nameCoTeamBox.getChildren().add(nameCoTeam);
        maxNumAndEditBox.getChildren().add(maxNumAndEdit);
        baseCard.getChildren().add(nameCoTeamBox);
        baseCard.getChildren().add(dateAndTimeBox);
        baseCard.getChildren().add(maxNumAndEditBox);

        card.getChildren().add(baseCard);
        card.getStyleClass().add("team-card");

        return  card;

    }


    public FXCard createFXCardEditVer(CoTeam coTeam, Event event, VBox showTeam){
        FXCard card = new FXCard();
        HBox baseCard = new HBox();
        HBox nameCoTeamBox = new HBox();
        HBox maxNumAndEditBox = new HBox();
        Text iconDeleted = GlyphsDude.createIcon(FontAwesomeIcon.TRASH, "1em");

        FXButton saveButton = new FXButton("Save");
        FXButton deleted = new FXButton("",iconDeleted,Status.DANGER);
        deleted.setId("deleted-button");
        maxNumAndEditBox.setAlignment(Pos.BASELINE_RIGHT);
        HBox.setHgrow(maxNumAndEditBox,Priority.ALWAYS);
        TextField textFieldName = new TextField();
        textFieldName.setText(coTeam.getName());
        Integer maxNum = coTeam.getMaxMember();
        Integer currentMember = coTeam.getMembers().getModelUnmodifiable().size();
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
            coTeam.setName(textFieldName.getText());
            saveButton.setStatus(Status.SUCCESS);
        });

        deleted.setOnMouseClicked(mouseEvent -> {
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

            String nameCoTeam = coTeam.getName();

            Label warningLabel = new Label("Do you want to deleted " + nameCoTeam +" team?");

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
                showTeam.getChildren().remove(card);
                event.getCoTeams().getModelUnmodifiable().remove(coTeam);
                FXComponentRouter.pop();

            });

            noButton.setOnMouseClicked(mouseEvent1 -> {
                FXComponentRouter.pop();
            });

            FXComponentRouter.push(warning);

//            card.setOnMouseClicked(mouseEvent1 -> {
//
//                VBox coTeamInformation
//
//            });


        });




        return  card;

    }


    @Override
    public void initialize() {
        Platform.runLater(() -> {
            VBox showTeam = (VBox) getRoot().lookup("#show-team");
            showTeam.getChildren().clear();

            FXButton done = (FXButton) getRoot().lookup("#done-button");
            FXButton editButton = (FXButton) getRoot().lookup("#edit-button");

            FXButton backToEventManager = (FXButton) getRoot().lookup("#back-to-event-manager");

            LocalDateTime x = LocalDateTime.of(2023, Month.OCTOBER, 8, 12, 30);
            LocalDateTime y = LocalDateTime.of(2023,Month.OCTOBER,10,12,40);

            LocalDateTime z = LocalDateTime.of(2023, Month.OCTOBER, 11, 12, 30);
            LocalDateTime a = LocalDateTime.of(2023,Month.OCTOBER,13,12,40);

            Event event = new Event("101","pool","Somchai","Event","Swimmng",5,new Interval<>(z, a));
            event.getCoTeams().add(new CoTeam("010","asd",5,new Interval<>(x,y)));
            event.getCoTeams().add(new CoTeam("011","sdf",5,new Interval<>(x,y)));
            event.getCoTeams().add(new CoTeam("111","dfd",10,new Interval<>(x,y)));

            for(CoTeam coTeam:event.getCoTeams().getModelUnmodifiable()){
                FXCard tempCard = createFXCard(coTeam,event);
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
                    HBox.setHgrow(exitBar,Priority.ALWAYS);

                    FXButton exitButton = new FXButton("x");
                    exitButton.getStyleClass().add("exit-button");
                    exitBar.setAlignment(Pos.BASELINE_RIGHT);

                    FXButton doneButtonInPop = new FXButton("Done");

                    HBox dateTimePickerBox = new HBox();
                    dateTimePickerBox.setAlignment(Pos.CENTER);

                    HBox textFieldBar = new HBox();
                    textFieldBar.setId("text-field-bar-in-pop");
                    textFieldBar.setAlignment(Pos.CENTER);
                    textFieldBar.setSpacing(10);

                    HBox textFieldBar2 = new HBox();
                    HBox.setHgrow(textFieldBar2,Priority.ALWAYS);
                    textFieldBar2.setAlignment(Pos.CENTER);
                    textFieldBar2.setSpacing(10);

                    VBox startTimeVBox = new VBox();

                    VBox endTimeVBox = new VBox();

                    Label startTimeLabel = new Label("Start date");
                    Label endTimeLabel = new Label("End date");

                    DatePicker startdatePicker = new DatePicker();
                    startdatePicker.setId("start-date-time-picker");
                    DatePicker endDatePicker = new DatePicker();
                    endDatePicker.setId("end-date-time-picker");

                    startTimeVBox.getChildren().add(startTimeLabel);
                    startTimeVBox.getChildren().add(startdatePicker);
                    endTimeVBox.getChildren().add(endTimeLabel);
                    endTimeVBox.getChildren().add(endDatePicker);



                    exitBar.getChildren().add(exitButton);


                    FXTextField teamNameTextField = new FXTextField("Name");
                    teamNameTextField.setId("team-name-text-field");
                    FXTextField maxMemberTextField = new FXTextField("Max member");
                    maxMemberTextField.setId("max-member-text-field");

                    FXTextField startTimeTextField = new FXTextField("Start");
                    startTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
                    startTimeTextField.setId("start-time-text-field");
                    startTimeTextField.setBoxWidth(90);

                    FXTextField endTimeTextField = new FXTextField("End");
                    endTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
                    endTimeTextField.setId("end-time-text-field");
                    endTimeTextField.setBoxWidth(90);

                    textFieldBar2.getChildren().add(startTimeVBox);
                    textFieldBar2.getChildren().add(endTimeVBox);
                    textFieldBar2.getChildren().add(startTimeTextField);
                    textFieldBar2.getChildren().add(endTimeTextField);

                    textFieldBar.getChildren().add(teamNameTextField);
                    textFieldBar.getChildren().add(maxMemberTextField);

                    coTeamManagePop.getChildren().add(exitBar);
                    coTeamManagePop.getChildren().add(textFieldBar);
                    coTeamManagePop.getChildren().add(textFieldBar2);
                    coTeamManagePop.getChildren().add(doneButtonInPop);

                    exitButton.setOnMouseClicked(mouseEvent1 -> {
                        FXComponentRouter.pop();
                    });

                    doneButtonInPop.setOnMouseClicked(mouseEvent1 -> {

                        if(teamNameTextField.getTextField().getText().isEmpty() || startTimeTextField.getTextField().getText().isEmpty() || endTimeTextField.getTextField().getText().isEmpty() || maxMemberTextField.getTextField().getText().isEmpty() || startdatePicker.getValue().toString().isEmpty() || endDatePicker.getValue().toString().isEmpty()){
                            doneButtonInPop.setStatus(Status.DANGER);

                        }else{
                            LocalDateTime startDateTime = tranToLocalDateTime(startdatePicker.getValue().toString(),startTimeTextField.getTextField().getText());
                            LocalDateTime endDateTime = tranToLocalDateTime(endDatePicker.getValue().toString(),endTimeTextField.getTextField().getText());
                            System.out.println(startDateTime);

//                            if(startDateTime.isAfter(event.getStart())  || endDateTime.isAfter(event.getEnd()) || endDateTime.isAfter(event.getStart())){
//                                doneButtonInPop.setStatus(Status.DANGER);
//                            }else{
//                                Integer maxMem = Integer.parseInt(maxMemberTextField.getTextField().getText());
//                                UUID id = UUID.randomUUID();
//
//                                CoTeam coTeam = new CoTeam(teamNameTextField.getTextField().getText(),id.toString(),event.getId(),startDateTime,endDateTime, maxMem);
//                                FXCard card = createFXCard(coTeam,event);
//                                 int tempNum = event.getCoTeams().getModels().size();
//                                 event.getCoTeams().getModels().add(coTeam);
//                                if(tempNum != event.getCoTeams().getModels().size()){
//                                    showTeam.getChildren().add(card);
//                                }
//
//                                FXComponentRouter.pop();
//
//                            }


                        }

                    });


                    FXComponentRouter.push(coTeamManagePop);

                }

            });

            editButton.setOnMouseClicked(mouseEvent -> {
                showTeam.getChildren().clear();

                if(state){
                    for(CoTeam coTeam:event.getCoTeams().getModelUnmodifiable()){
                        FXCard card = createFXCardEditVer(coTeam,event,showTeam);
                        showTeam.getChildren().add(card);
                        editButton.setStatus(Status.DANGER);
                    }

                    state = false;
                }else{
                    for(CoTeam coTeam:event.getCoTeams().getModelUnmodifiable()){
                        FXCard tempCard = createFXCard(coTeam,event);
                        showTeam.getChildren().add(tempCard);
                        editButton.setStatus(Status.DEFAULT);
                    }

                    state = true;

                }

            });

            backToEventManager.setOnMouseClicked(mouseEvent -> {
                FXComponentRouter.set("eventManager", FXComponentRouter.Layout.CENTER);
            });







            
        });
    }


}
