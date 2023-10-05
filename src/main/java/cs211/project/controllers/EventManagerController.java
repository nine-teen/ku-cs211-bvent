package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXCard;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.models.Activity;
//import cs211.project.models.ActivityList;
import cs211.project.models.Event;
import cs211.project.services.FXComponentRouter;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;

public class EventManagerController extends FXController {

    private DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public LocalDateTime tranToLocalDateTime(String date,String time){
        return LocalDateTime.parse(date + " "+ time,format);

    }


    public void setOnDrag(FXCard card,Activity activity, VBox box,TransferMode mode,Event event){
        card.setOnDragDetected(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                Dragboard dragboard = card.startDragAndDrop(mode);
                card.getStyleClass().add("detected");
                ClipboardContent content = new ClipboardContent();
                content.put(Activity.FORMAT,activity);
                content.putString(activity.getId());
                dragboard.setContent(content);

                mouseEvent.consume();
            }
        });

        card.setOnDragDone(new EventHandler<DragEvent>() {
            @Override
            public void handle(DragEvent dragEvent) {
                if(dragEvent.getTransferMode() == TransferMode.MOVE){
                        box.getChildren().remove(card);
                }

                card.getStyleClass().add("drag-done");
            }
        });

    }

    public void setOnDragFromTarget(FXCard card,Activity activity, VBox box,TransferMode mode,Event event){
        card.setOnDragDetected(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                Dragboard dragboard = card.startDragAndDrop(mode);
                card.getStyleClass().add("detected");
                ClipboardContent content = new ClipboardContent();
                content.put(Activity.FORMAT,activity);
                content.putString(activity.getId());
                dragboard.setContent(content);

                mouseEvent.consume();
            }
        });

        card.setOnDragDone(new EventHandler<DragEvent>() {
            @Override
            public void handle(DragEvent dragEvent) {
                if(dragEvent.getTransferMode() == TransferMode.MOVE){
                    box.getChildren().remove(card);
                    event.getActivityList().removeActivity(activity);
                    event.getActivityList().addActivity(activity);

                }

                card.getStyleClass().add("drag-done");
            }
        });

    }


    public FXCard crateActCard(Activity activity,Event event,VBox box){
        HBox base = new HBox();

        Text iconDeleted = GlyphsDude.createIcon(FontAwesomeIcon.TRASH, "1em");

        HBox nameBase = new HBox();
        HBox.setHgrow(nameBase, Priority.ALWAYS);
        FXButton deletedButton = new FXButton("",iconDeleted,Status.DANGER);

        deletedButton.getStyleClass().add("deleted-button-card");
        nameBase.getChildren().add(new Label(activity.getName()));
        base.getChildren().add(nameBase);



        System.out.println(activity.getStart());
//        LocalDateTime startTime = activity.getStart();
//        LocalDateTime endTime = activity.getEnd();


//        Label startAndEndTime = new Label(startTime.toString()+ " - " + endTime.toString());


//        base.getChildren().add(startAndEndTime);

        LocalDateTime startTime = activity.getStart();
        LocalDateTime endTime = activity.getEnd();

        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

        System.out.println(startTime.truncatedTo(ChronoUnit.MINUTES));

        Label startAndEndTime = new Label(startTime.format(timeFormatter)+ " - " + endTime.format(timeFormatter));

        base.getChildren().add(startAndEndTime);

        base.getChildren().add(deletedButton);
        FXCard card = new FXCard(base);

        card.setOnMouseClicked(mouseEvent -> {

            VBox editActivityPop = new VBox();
            editActivityPop.setId("edit-activity-pop");

            editActivityPop.getProperties().put("completed", true);


            editActivityPop.setAlignment(Pos.TOP_CENTER);

            HBox exitBar = new HBox();
            exitBar.getStyleClass().add("exit-bar");
            HBox.setHgrow(exitBar,Priority.ALWAYS);

            FXButton exitButton = new FXButton("x");
            exitButton.getStyleClass().add("exit-button");
            exitBar.setAlignment(Pos.BASELINE_RIGHT);

            FXButton saveButton = new FXButton("Save");

            HBox dateTimePickerBox = new HBox();
            dateTimePickerBox.setAlignment(Pos.CENTER);

            DatePicker datePicker = new DatePicker(activity.getStart().toLocalDate());

            Label descriptionHead = new Label("Description");

            FXTextField actNameTextField = new FXTextField("Activity name");
            actNameTextField.setId("act-name-text-field");
            actNameTextField.setText(activity.getName());

            FXTextField startTimeTextField = new FXTextField("Start");
            startTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
            startTimeTextField.setId("start-time-text-field");
            startTimeTextField.setBoxWidth(90);

            startTimeTextField.setText(activity.getStart().format(timeFormatter));


            FXTextField endTimeTextField = new FXTextField("End");
            endTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
            endTimeTextField.setId("end-time-text-field");
            endTimeTextField.setText(activity.getEnd().format(timeFormatter));
            endTimeTextField.setBoxWidth(90);

            TextArea description = new TextArea();
            description.setId("description-area");
            description.setText(activity.getDescription());

            exitBar.getChildren().add(exitButton);
            dateTimePickerBox.getChildren().add(datePicker);

            HBox textFieldBar = new HBox();
            textFieldBar.setId("text-field-bar-in-pop");
            textFieldBar.setAlignment(Pos.CENTER);
            textFieldBar.setSpacing(10);

            textFieldBar.getChildren().add(actNameTextField);
            textFieldBar.getChildren().add(startTimeTextField);
            textFieldBar.getChildren().add(endTimeTextField);

            editActivityPop.getChildren().add(exitBar);
            editActivityPop.getChildren().add(textFieldBar);
            editActivityPop.getChildren().add(dateTimePickerBox);
            editActivityPop.getChildren().add(descriptionHead);
            editActivityPop.getChildren().add(description);
            editActivityPop.getChildren().add(saveButton);

            saveButton.setOnMouseClicked(mouseEvent1 -> {
                if(actNameTextField.getTextField().getText().isEmpty() || startTimeTextField.getTextField().getText().isEmpty() || endTimeTextField.getTextField().getText().isEmpty() || description.getText().isEmpty()){
                    saveButton.setStatus(Status.DANGER);
                }else{
                    if(event.getStart().isAfter(tranToLocalDateTime(datePicker.getValue().toString(),startTimeTextField.getTextField().getText())) || event.getEnd().isAfter(tranToLocalDateTime(datePicker.getValue().toString(),endTimeTextField.getTextField().getText()))){
                        saveButton.setStatus(Status.DANGER);
                    }else{
                        saveButton.setStatus(Status.SUCCESS);
                    }
                }
            });

            editActivityPop.setSpacing(20);

            exitButton.setOnMouseClicked(mouseEvent1 -> {
                FXComponentRouter.pop();
            });

//            saveButton.setOnMouseClicked(mouseEvent1 -> {
//                if()
//            });

            FXComponentRouter.push(editActivityPop);

        });

        deletedButton.setOnMouseClicked(mouseEvent -> {
            box.getChildren().remove(card);
            event.getActivityList().removeActivity(activity);
        });
        return card;
    }


    @Override
    public void initialize() {
        super.initialize();
        Platform.runLater(() -> {
            VBox source = (VBox) getRoot().lookup("#source");
            source.getChildren().clear();
            VBox target = (VBox) getRoot().lookup("#target");
            target.getChildren().clear();


            Button addButton = (Button) getRoot().lookup("#add-button").lookup(".button");
            FXButton saveButton = (FXButton) getRoot().lookup("#save");
            FXButton goToCoTeam = (FXButton) getRoot().lookup("#co-team-button") ;


//            TextField actName = (TextField) getRoot().lookup("#act-name-text-field").lookup(".text-field");
            FXTextField eventName = (FXTextField) getRoot().lookup("#event-name") ;
            FXTextField location = (FXTextField) getRoot().lookup("#location");
            FXTextField startTimeTextFieldView = (FXTextField) getRoot().lookup("#start-time-text-field-view");
            FXTextField endTimeTextFieldView = (FXTextField) getRoot().lookup("#end-time-text-field-view");
            FXTextField maxMemberTextField = (FXTextField) getRoot().lookup("#max-member");

            DatePicker start = (DatePicker) getRoot().lookup("#start-date");
            DatePicker end = (DatePicker) getRoot().lookup("#end-date");

            LocalDateTime x = LocalDateTime.of(1986, Month.APRIL, 8, 12, 30);
            LocalDateTime y = LocalDateTime.of(1999,Month.JANUARY,5,12,40);


            Activity act1 = new Activity("1","play","asdf","123",x,y);
            Activity act2 = new Activity("2","sleep","asdf","123",x,y);
            Activity act3 = new Activity("3","eat","asdf","123",x,y);


            Event event = new Event("101","Somchai","Event","Swiming","Pool",x,y,5);
            location.setText(event.getLocation());
            event.addActivity(act1);
            event.addActivity(act2);
            event.addActivity(act3);

            for(Activity activity:event.getActivityList().getActivityList()){
                FXCard actCard = crateActCard(activity,event,target);
                actCard.getStyleClass().add("act-card");
                target.getChildren().add(actCard);

                setOnDrag(actCard,activity,target,TransferMode.MOVE,event);



            }

            for(Activity activity:event.getActivityList().getActivityList()){
                FXCard actCard = crateActCard(activity,event,source);
                actCard.getStyleClass().add("act-card");
                source.getChildren().add(actCard);

               setOnDrag(actCard,activity,source,TransferMode.MOVE,event);
            }

            addButton.setOnMouseClicked(mouseEvent -> {
                VBox addPop = new VBox();
                addPop.setId("add-pop");
                addPop.getProperties().put("completed", true);

                addPop.setAlignment(Pos.TOP_CENTER);

                HBox exitBar = new HBox();
                exitBar.getStyleClass().add("exit-bar");

                HBox dateTimePickerBox = new HBox();
                dateTimePickerBox.setAlignment(Pos.CENTER);

                FXButton exitButton = new FXButton("x");
                exitButton.getStyleClass().add("exit-button");
                exitBar.setAlignment(Pos.BASELINE_RIGHT);

                FXButton addButtonInPop = new FXButton("Add");
                addButtonInPop.setId("add-button-in-pop");

                DatePicker datePicker = new DatePicker();


                HBox.setHgrow(exitBar,Priority.ALWAYS);


                exitBar.getChildren().add(exitButton);

                Label descriptionHead = new Label("Description");


                FXTextField actNameTextField = new FXTextField("Activity name");
                actNameTextField.setId("act-name-text-field");

                FXTextField startTimeTextField = new FXTextField("Start");
                startTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
                startTimeTextField.setId("start-time-text-field");
                startTimeTextField.setBoxWidth(90);

                FXTextField endTimeTextField = new FXTextField("End");
                endTimeTextField.setRegex("\\d{1,2}:\\d{1,2}","not allow this format");
                endTimeTextField.setId("end-time-text-field");
                endTimeTextField.setBoxWidth(90);

                TextArea description = new TextArea();
                description.setId("description-area");

                dateTimePickerBox.getChildren().add(datePicker);

                HBox textFieldBar = new HBox();
                textFieldBar.setId("text-field-bar-in-pop");
                textFieldBar.setAlignment(Pos.CENTER);
                textFieldBar.setSpacing(10);

                textFieldBar.getChildren().add(actNameTextField);
                textFieldBar.getChildren().add(startTimeTextField);
                textFieldBar.getChildren().add(endTimeTextField);

                addPop.getChildren().add(exitBar);
                addPop.getChildren().add(textFieldBar);
                addPop.getChildren().add(dateTimePickerBox);
                addPop.getChildren().add(descriptionHead);
                addPop.getChildren().add(description);
                addPop.getChildren().add(addButtonInPop);

                addPop.setSpacing(20);

                exitButton.setOnMouseClicked(mouseEvent1 -> {
                    FXComponentRouter.pop();
                });

                addButtonInPop.setOnMouseClicked(mouseEvent1 -> {

                    LocalDateTime startTest = tranToLocalDateTime(datePicker.getValue().toString(),startTimeTextField.getTextField().getText());
                    LocalDateTime endTest = tranToLocalDateTime(datePicker.getValue().toString(),endTimeTextField.getTextField().getText());
//                    LocalDateTime startDateTime  = LocalDateTime.parse(datePicker.getValue().toString() + " "+ startTimeTextField.getTextField().getText(),format);
//                    LocalDateTime endDateTime = LocalDateTime.parse(datePicker.getValue().toString() + " " + endTimeTextField.getTextField().getText(),format);

                    UUID id = UUID.randomUUID();
                    Activity activity1 = new Activity(id.toString(),actNameTextField.getTextField().getText(),description.getText(),event.getId(),startTest,endTest);
                    FXCard actCard1 = crateActCard(activity1,event,source);
                    actCard1.getStyleClass().add("act-card");
                    source.getChildren().add(actCard1);
                    setOnDrag(actCard1,activity1,source,TransferMode.MOVE,event);

                    if(actNameTextField.getTextField().getText().isEmpty() || startTimeTextField.getTextField().getText().isEmpty() || endTimeTextField.getTextField().getText().isEmpty() || description.getText().isEmpty()){
                        saveButton.setStatus(Status.DANGER);
                    }
                    FXComponentRouter.pop();
                });

                saveButton.setOnMouseClicked(mouseEvent1 -> {
                    if(actNameTextField.getTextField().getText().isEmpty() || startTimeTextField.getTextField().getText().isEmpty() || endTimeTextField.getTextField().getText().isEmpty() || description.getText().isEmpty()){
                        saveButton.setStatus(Status.DANGER);
                    }else{
                        if(event.getStart().isAfter(tranToLocalDateTime(datePicker.getValue().toString(),startTimeTextField.getTextField().getText())) || event.getEnd().isAfter(tranToLocalDateTime(datePicker.getValue().toString(),endTimeTextField.getTextField().getText()))){
                            saveButton.setStatus(Status.DANGER);
                        }else{
                            saveButton.setStatus(Status.SUCCESS);
                        }
                    }
                });

                FXComponentRouter.push(addPop);



            });

            target.setOnDragOver(new EventHandler<DragEvent>() {
                @Override
                public void handle(DragEvent dragEvent) {
                    dragEvent.acceptTransferModes(TransferMode.MOVE);
                    target.getStyleClass().clear();
                    target.getStyleClass().add("receive");

                    dragEvent.consume();
                }
            });

            target.setOnDragExited(new EventHandler<DragEvent>() {
                @Override
                public void handle(DragEvent dragEvent) {
                    target.getStyleClass().clear();
                    target.getStyleClass().add("exited");

                    dragEvent.consume();
                }
            });

            target.setOnDragDropped(new EventHandler<DragEvent>() {
                @Override
                public void handle(DragEvent dragEvent) {
                    Dragboard dragboard = dragEvent.getDragboard();
                    Activity activity = (Activity) dragboard.getContent(Activity.FORMAT);
                    boolean success = false;
                    String id = (String) dragboard.getString();
                    FXCard card = crateActCard(activity,event,target);
                    card.getStyleClass().add("act-card");
                    target.getChildren().add(card);

                    setOnDragFromTarget(card,activity,target,TransferMode.MOVE,event);

                    success = true;
                    dragEvent.setDropCompleted(success);

                    dragEvent.consume();
                }


            });

            saveButton.setOnMouseClicked(mouseEvent -> {

                        if (eventName.getTextField().getText().isEmpty() || location.getTextField().getText().isEmpty() || startTimeTextFieldView.getTextField().getText().isEmpty() || endTimeTextFieldView.getTextField().getText().isEmpty() || start.getValue().isAfter(end.getValue()) || maxMemberTextField.getTextField().getText().isEmpty()) {
                            saveButton.setStatus(Status.DANGER);
                        } else {
                            LocalDateTime startDateTime = tranToLocalDateTime(start.getValue().toString(),startTimeTextFieldView.getTextField().getText());
                            LocalDateTime endDateTime = tranToLocalDateTime(end.getValue().toString(),endTimeTextFieldView.getTextField().getText());

                            if(startDateTime.isAfter(endDateTime) || endDateTime.isBefore(startDateTime)){
                                saveButton.setStatus(Status.DANGER);
                            }else{
                                event.setStart(startDateTime);
                                event.setEnd(endDateTime);
                                saveButton.setStatus(Status.SUCCESS);
                            }
                        }



                    });


            goToCoTeam.setOnMouseClicked(mouseEvent -> {
                FXComponentRouter.set("coTeamManager", FXComponentRouter.Layout.CENTER);
            });

        });

    }
}

