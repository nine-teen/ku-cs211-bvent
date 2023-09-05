package cs211.project.controls;

import javafx.scene.Node;
import javafx.scene.control.Button;

public class FXButton extends Button {
    private Status status = Status.DEFAULT;

    {
        getStyleClass().add("fx-button");
    }

    public FXButton() {
        this(Status.DEFAULT);
    }

    public FXButton(Status status) {
        setStatus(status);
    }

    public FXButton(String text) {
        this(text, Status.DEFAULT);
    }

    public FXButton(String text, Status status) {
        super(text);
        setStatus(status);
    }

    public FXButton(String text, Node graphic) {
        this(text, graphic, Status.DEFAULT);
    }

    public FXButton(String text, Node graphic, Status status) {
        super(text, graphic);
        setStatus(status);
    }

    public void setStatus(Status status) {
        getStyleClass().remove(this.status.getStyleClass());
        getStyleClass().add(status.getStyleClass());

        this.status = status;
    }

    public Status getStatus() {
        return this.status;
    }
}
