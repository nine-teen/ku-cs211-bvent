package cs211.project.controls;

import javafx.scene.Node;
import javafx.scene.control.Button;

public class FXButton extends Button implements StateTransformable {
    private State state = State.DEFAULT;

    {
        getStyleClass().add("fx-button");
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
        getStyleClass().remove(this.state.getStyleClass());
        getStyleClass().add(state.getStyleClass());

        this.state = state;
    }

    @Override
    public State getState() {
        return this.state;
    }
}
