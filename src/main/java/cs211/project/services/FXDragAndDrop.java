package cs211.project.services;

import cs211.project.controls.FXCard;
import javafx.event.EventHandler;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.*;
import javafx.scene.layout.Region;

public class FXDragAndDrop {
    private static DataFormat dataFormat;
    private EventHandler<DragEvent> onDragDone;
    private EventHandler<MouseEvent> onDragDetected;
    private EventHandler<DragEvent> onDragDrop;
    private EventHandler<DragEvent> onDragOver;
    private EventHandler<DragEvent> onDragExited;
    private Region regionItem;

    private Object object;

    private final ScrollPane scrollPane = new ScrollPane();


    public FXDragAndDrop(DataFormat dataFormat){
        this.dataFormat = dataFormat;
    }

    public FXDragAndDrop(EventHandler<MouseEvent> onDragDetected){
        this.onDragDetected = onDragDetected;
    }
    public FXDragAndDrop(EventHandler<DragEvent> onDragDrop, EventHandler<DragEvent> onDragExited, EventHandler<DragEvent> onDragOver){
        this.onDragDrop = onDragDrop;
        this.onDragExited = onDragExited;
        this.onDragOver = onDragOver;
    }

    public void FXsetOnDragDrop(EventHandler<DragEvent> onDragDrop) {
        this.onDragDrop = onDragDrop;
    }

    public void FXsetOnDragOver(EventHandler<DragEvent> onDragOver) {
        this.onDragOver = onDragOver;
    }

    public void setDrag(Region region, Object object){
        region.setOnDragDetected(onDragDetected);
        region.setOnDragDone(onDragDone);
    }

    public void setDrag(Region region){
        region.setOnDragDetected(onDragDetected);
        region.setOnDragDone(onDragDone);
    }


    public void setDropSpace(Region box){
        box.setOnDragDropped(onDragDrop);
        box.setOnDragOver(onDragOver);
        box.setOnDragExited(onDragExited);
    }

}
