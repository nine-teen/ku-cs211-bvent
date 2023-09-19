package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXCard;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.models.Activity;
import cs211.project.models.ActivityList;
import cs211.project.models.Event;
import cs211.project.services.FXComponentRouter;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;

public class EventManagerController extends FXController {

    public FXCard crateActCard(Activity activity,Event event){
        HBox base = new HBox();
        base.getChildren().add(new Label(activity.getName()));
        base.setAlignment(Pos.CENTER);
        FXCard card = new FXCard(base);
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
            TextField actName = (TextField) getRoot().lookup("#act-name-text-field").lookup(".text-field");
            FXButton saveButton = (FXButton) getRoot().lookup("#save");
            FXButton goToCoTeam = (FXButton) getRoot().lookup("#co-team-button") ;
            FXTextField eventName = (FXTextField) getRoot().lookup("#event-name") ;
            FXTextField location = (FXTextField) getRoot().lookup("#location");
            DatePicker start = (DatePicker) getRoot().lookup("#start-time");
            DatePicker end = (DatePicker) getRoot().lookup("#end-time");

            Activity act1 = new Activity("1","play");
            Activity act2 = new Activity("2","sleep");
            Activity act3 = new Activity("3","eat");


            Event event = new Event("101","Somchai","Event","Swiming","Pool",5);
            actName.setText(event.getName());
            location.setText(event.getLocation());
            event.addActivity(act1);
            event.addActivity(act2);
            event.addActivity(act3);

            for(Activity activity:event.getActivityList().getActivityList()){
                FXCard actCard = crateActCard(activity,event);
                actCard.getStyleClass().add("act-card");
                target.getChildren().add(actCard);

            }



            for(Activity activity:event.getActivityList().getActivityList()){
                FXCard actCard = crateActCard(activity,event);
                actCard.getStyleClass().add("act-card");
                source.getChildren().add(actCard);

                actCard.setOnDragDetected(new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent mouseEvent) {
                        Dragboard dragboard = actCard.startDragAndDrop(TransferMode.MOVE);
                        actCard.getStyleClass().add("detected");
                        ClipboardContent content = new ClipboardContent();
                        content.put(Activity.FORMAT,activity);
                        content.putString(event.getId());
                        dragboard.setContent(content);

                        mouseEvent.consume();
                    }
                });

                actCard.setOnDragDone(new EventHandler<DragEvent>() {
                    @Override
                    public void handle(DragEvent dragEvent) {
                        actCard.getStyleClass().add("drag-done");
                    }
                });

            }

            addButton.setOnMouseClicked(mouseEvent -> {
                UUID id = UUID.randomUUID();
                Activity activity1 = new Activity(id.toString(),actName.getText());
                FXCard actCard1 = crateActCard(activity1,event);
                actCard1.getStyleClass().add("act-card");
                int numAct = event.getActivityList().getSize();
                event.addActivity(activity1);
                if(numAct != event.getActivityList().getSize()){
                    source.getChildren().add(actCard1);
                }
                actCard1.setOnDragDetected(new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent mouseEvent) {
                        Dragboard dragboard = actCard1.startDragAndDrop(TransferMode.MOVE);
                        actCard1.getStyleClass().add("detected");
                        ClipboardContent content = new ClipboardContent();
                        content.put(Activity.FORMAT,activity1);
                        content.putString(event.getId());
                        dragboard.setContent(content);

                        mouseEvent.consume();
                    }
                });

                actCard1.setOnDragDone(new EventHandler<DragEvent>() {
                    @Override
                    public void handle(DragEvent dragEvent) {
                        actCard1.getStyleClass().add("drag-done");
                    }
                });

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
                    String id = (String) dragboard.getString();
                    FXCard card = crateActCard(activity,event);
                    card.getStyleClass().add("act-card");
                    target.getChildren().add(card);


                }
            });
            saveButton.setOnMouseClicked(mouseEvent -> {
                        if (eventName.getTextField().getText().isEmpty() || location.getTextField().getText().isEmpty() || start.getValue().isAfter(end.getValue())) {
                            saveButton.setStatus(Status.DANGER);
                        } else {
                            event.setName(actName.getText());
                            event.setStart(start.getValue());
                            event.setEnd(end.getValue());
                            saveButton.setStatus(Status.SUCCESS);
                        }
                    });


            goToCoTeam.setOnMouseClicked(mouseEvent -> {
                FXComponentRouter.set("coTeamManager", FXComponentRouter.Layout.CENTER);
            });






        });

    }
}

