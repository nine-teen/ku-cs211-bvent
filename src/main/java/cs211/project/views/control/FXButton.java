package cs211.project.views.control;

import cs211.project.component.FXView;
import javafx.scene.control.Button;

public class FXButton extends FXView {
    public enum State { DEFAULT, WARNING, SUCCESS, DANGER; }

    private final Button button = new Button();

    public FXButton() {
        this("", State.DEFAULT);
    }

    public FXButton(String text) {
        this(text, State.DEFAULT);
    }

    public FXButton(String text, State state) {
        initialize();
        setText(text);
        setState(state);
    }

    @Override
    public void initialize() {
        root.getChildren().add(button);
    }

    public void setText(String text) {
        button.setText(text);
    }

    public void setState(State state) {
        root.getStyleClass().clear();
        root.getStyleClass().add("fx-button");

        switch (state) {
            case DEFAULT -> root.getStyleClass().add("default");
            case WARNING -> root.getStyleClass().add("warning");
            case SUCCESS -> root.getStyleClass().add("success");
            case DANGER -> root.getStyleClass().add("danger");
        }
    }
}
