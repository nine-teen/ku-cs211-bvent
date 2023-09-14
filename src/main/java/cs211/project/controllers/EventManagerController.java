package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXCard;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.models.Activity;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.*;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.Objects;

public class EventManagerController extends FXController {

    @Override
    public void initialize() {
        Platform.runLater(() -> {
            VBox source = (VBox) root.lookup("#source");
            VBox target = (VBox) root.lookup("#target");
            Button addButton = (Button) root.lookup("#add-button").lookup(".button");
            Button saveButton = (Button) root.lookup("#save-button").lookup(".button");
            TextField actName = (TextField) root.lookup("#act-name-text-field").lookup(".text-field");
            FXButton doneButton = (FXButton) root.lookup("#done-button");
            FXTextField eventName = (FXTextField) root.lookup("#event-name") ;
            FXTextField location = (FXTextField) root.lookup("#location");
            DatePicker start = (DatePicker) root.lookup("#start-time");
            DatePicker end = (DatePicker) root.lookup("#end-time");



            ArrayList<Activity> activityArrayList = new ArrayList<Activity>();
            ArrayList<Activity> dataDrop = new ArrayList<Activity>();

            Activity act1 = new Activity("1","play");
            Activity act2 = new Activity("2","sleep");
            Activity act3 = new Activity("3","eat");

            activityArrayList.add(act1);
            activityArrayList.add(act2);
            activityArrayList.add(act3);

            for(Activity el:activityArrayList){
                FXCard activityCard = new FXCard(new VBox(new Label(el.getName())));
                activityCard.getRoot().getStyleClass().add("act-card");
                source.getChildren().add(activityCard.getRoot());

                activityCard.getRoot().setOnDragDetected(new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent mouseEvent) {
                        Dragboard dragboard = activityCard.getRoot().startDragAndDrop(TransferMode.MOVE);
                        ClipboardContent content = new ClipboardContent();
                        activityCard.getRoot().getStyleClass().add("detected");

                        content.put(Activity.FORMAT,el);
                        content.putString(el.getId());
;                       dragboard.setContent(content);

                        mouseEvent.consume();
                    }
                });

                activityCard.getRoot().setOnDragDone(new EventHandler<DragEvent>() {
                    @Override
                    public void handle(DragEvent dragEvent) {
                        source.getChildren().remove(activityCard.getRoot());
                        activityCard.getRoot().getStyleClass().add("drag-done");
                    }
                });
            }

            doneButton.setOnMouseClicked(mouseEvent -> {
                if(eventName.getTextField().getText().isEmpty() || location.getTextField().getText().isEmpty() || start.getValue().isAfter(end.getValue())){
                    doneButton.setStatus(Status.DANGER);
                }else{
                    doneButton.setStatus(Status.SUCCESS);

                }

            });

            addButton.setOnMouseClicked(mouseEvent -> {
                if(!Objects.equals(actName.getText(), "")){

                    String actNameString = actName.getText().trim();


                    Activity actTemp = new Activity("0",actNameString);

                    FXCard activityCard = new FXCard(new VBox(new Label(actNameString)));
                    activityCard.getRoot().getStyleClass().add("act-card");

                    source.getChildren().add(activityCard.getRoot());

                    activityCard.getRoot().setOnDragDetected(new EventHandler<MouseEvent>() {
                        @Override
                        public void handle(MouseEvent mouseEvent) {
                            Dragboard dragboard = activityCard.getRoot().startDragAndDrop(TransferMode.MOVE);
                            activityCard.getRoot().getStyleClass().add("detected");
                            ClipboardContent content = new ClipboardContent();

                            content.put(Activity.FORMAT,actTemp);
                            dragboard.setContent(content);

                            mouseEvent.consume();
                        }
                    });

                    activityCard.getRoot().setOnDragDone(new EventHandler<DragEvent>() {
                        @Override
                        public void handle(DragEvent dragEvent) {
                            source.getChildren().remove(activityCard.getRoot());
                            activityCard.getRoot().getStyleClass().add("drag-done");
                        }
                    });

                }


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
                    FXCard actCard = new FXCard(new VBox(new Label(activity.getName())));
                    actCard.getRoot().getStyleClass().add("act-card");
                    target.getChildren().add(actCard.getRoot());
                    target.getChildren().add(new Label(id));

                    actCard.getRoot().setOnDragDetected(new EventHandler<MouseEvent>() {
                        @Override
                        public void handle(MouseEvent mouseEvent) {
                            Dragboard dragboard = actCard.getRoot().startDragAndDrop(TransferMode.LINK);
                            actCard.getRoot().getStyleClass().add("detected-deleted");
                            ClipboardContent content = new ClipboardContent();

                            content.put(Activity.FORMAT,activity);
                            dragboard.setContent(content);

                            mouseEvent.consume();
                        }
                    });

                    actCard.getRoot().setOnDragDone(new EventHandler<DragEvent>() {
                        @Override
                        public void handle(DragEvent dragEvent) {
                            target.getChildren().remove(actCard.getRoot());
                            actCard.getRoot().getStyleClass().add("drag-done");
                        }
                    });


                    dragEvent.consume();
                }
            });




        });
    }
}
