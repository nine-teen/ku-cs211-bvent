package cs211.project.views.control;

import cs211.project.component.FXView;
import javafx.scene.control.Button;

public class FXButton extends FXView {
    public enum State {
        DEFAULT(""),
        WARNING("warning"),
        SUCCESS("success"),
        DANGER("danger");

        private final String styleClass;

        State(String styleClass) {
            this.styleClass = styleClass;
        }
    }

    private final Button button = new Button();

    private State state = State.DEFAULT;

    public FXButton() {
        this("");
    }

    public FXButton(String text) {
        this(text, State.DEFAULT);
    }

    public FXButton(String text, State state) {
        root.getStyleClass().add("fx-button");

        root.getChildren().add(button);

        setText(text);
        setState(state);
    }

    public void setText(String text) {
        button.setText(text);
    }

    public void setState(State state) {
        root.getStyleClass().remove(this.state.styleClass);

        this.state = state;
        root.getStyleClass().add(state.styleClass);
    }

    public State getState() {
        return state;
    }
}
