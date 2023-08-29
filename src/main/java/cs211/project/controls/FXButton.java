package cs211.project.controls;

import javafx.scene.Node;
import javafx.scene.control.Button;

public class FXButton extends Button implements StateTransformable {
    private State state;

    {
        this.getStyleClass().add("fx-button");
    }

    public FXButton() {
        this(State.DEFAULT);
    }

    public FXButton(State state) {
        setState(state);
    }

    public FXButton(String text) {
        this(text, State.DEFAULT);
    }

    public FXButton(String text, State state) {
        super(text);
        setState(state);
    }

    public FXButton(String text, Node graphic) {
        this(text, graphic, State.DEFAULT);
    }

    public FXButton(String text, Node graphic, State state) {
        super(text, graphic);
        setState(state);
    }

    @Override
    public void setState(State state) {
        this.state = state;

        switch (state) {
            case SUCCESS -> this.getStyleClass().add("success");
            case WARNING -> this.getStyleClass().add("warning");
            case DANGER -> this.getStyleClass().add("danger");
        }
    }

    @Override
    public State getState() {
        return this.state;
    }
}
