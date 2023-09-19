package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXCard;
import cs211.project.models.Activity;
import cs211.project.services.FXDragAndDrop;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class Test extends FXView {

    public void initialize(){


        HBox root = new HBox();
        setRoot(root);

        FXDragAndDrop fxDragAndDrop = new FXDragAndDrop(Activity.FORMAT);

        VBox source = new VBox();
        VBox target = new VBox();
        target.setMinSize(50,50);
        target.setStyle("-fx-background-color: red");
        target.setId("target");

        ArrayList<Activity> activityArrayList = new ArrayList<Activity>();
        ArrayList<Activity> dataDrop = new ArrayList<Activity>();

        Activity act1 = new Activity("1","play");
        Activity act2 = new Activity("2","sleep");
        Activity act3 = new Activity("3","eat");

        activityArrayList.add(act1);
        activityArrayList.add(act2);
        activityArrayList.add(act3);


        FXCard activityCard = new FXCard(new VBox(new Label(act1.getName())));
        activityCard.getRoot().getStyleClass().add("act-card");
        source.getChildren().add(activityCard.getRoot());


        EventHandler<MouseEvent> onDragDetected = new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                Dragboard dragboard = activityCard.getRoot().startDragAndDrop(TransferMode.MOVE);
                ClipboardContent content = new ClipboardContent();

                content.put(Activity.FORMAT,act2);
                dragboard.setContent(content);
                mouseEvent.consume();
            }
        };

        EventHandler<DragEvent> onDragDone = new EventHandler<DragEvent>() {
            @Override
            public void handle(DragEvent dragEvent) {
                target.getChildren().remove(activityCard.getRoot());
                activityCard.getRoot().getStyleClass().add("drag-done");

            }
        };
        FXDragAndDrop test = new FXDragAndDrop(onDragDetected);

        for(Activity el:activityArrayList){
            FXCard activityCard2 = new FXCard(new VBox(new Label(el.getName())));
            activityCard2.getRoot().getStyleClass().add("act-card");
            source.getChildren().add(activityCard2.getRoot());

            test.setDrag(activityCard2.getRoot(),el);
        }

        Button bt = new Button("test");
        source.getChildren().add(bt);

        EventHandler<MouseEvent> onDragDetectedRegion = new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent mouseEvent) {
                Dragboard dragboard = bt.startDragAndDrop(TransferMode.MOVE);
                ClipboardContent content = new ClipboardContent();

                content.putString(bt.getText());
                dragboard.setContent(content);

                mouseEvent.consume();

            }
        };

        EventHandler<DragEvent> onDragOver = new EventHandler<DragEvent>() {
            @Override
            public void handle(DragEvent dragEvent) {
                dragEvent.acceptTransferModes(TransferMode.MOVE);
                target.getStyleClass().clear();
                target.getStyleClass().add("receive");

                dragEvent.consume();

            }
        };

        EventHandler<DragEvent> onDragDrop = new EventHandler<DragEvent>() {
            @Override
            public void handle(DragEvent dragEvent) {
                Dragboard dragboard = dragEvent.getDragboard();
                Activity activity = (Activity) dragboard.getContent(Activity.FORMAT);
                FXCard actCard = new FXCard(new VBox(new Label(activity.getName())));
                actCard.getRoot().getStyleClass().add("act-card");
                target.getChildren().add(actCard.getRoot());


                test.setDrag(actCard.getRoot(), dragEvent.getDragboard());


            }
        };




        test.FXsetOnDragDrop(onDragDrop);
        test.FXsetOnDragOver(onDragOver);
        test.setDropSpace(target);
        FXDragAndDrop testRegion = new FXDragAndDrop(onDragDetectedRegion);

        testRegion.setDrag(bt);


        root.getChildren().add(source);
        root.getChildren().add(target);



    }

}
