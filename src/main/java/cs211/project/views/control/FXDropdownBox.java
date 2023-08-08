package cs211.project.views.control;

import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Region;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import java.util.ArrayList;

import cs211.project.component.FXView;

public class FXDropdownBox extends FXView {
    public enum State {
        OPEN(true),
        CLOSE(false);

        private final boolean openStatus;

        State(boolean isOpen) {
            this.openStatus = isOpen;
        }
    }

    private State state;
    private final Button button = new Button();
    private final HBox head = new HBox();
    private final VBox body = new VBox();

    public FXDropdownBox() {
        this("", State.CLOSE);
    }

    public FXDropdownBox(String text) {
        this(text, State.CLOSE);
    }

    public FXDropdownBox(State state) {
        this("", state);
    }

    public FXDropdownBox(String text, State state) {
        initialize();
        setHeadLabel(text);
        setState(state);
    }

    @Override
    public void initialize() {
        root.getStyleClass().add("dropdown-box");

        // Head
        root.getChildren().add(head);
        head.getStyleClass().add("head");
        head.getChildren().add(button);

        // Body
        button.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                if (state.openStatus)
                    setState(State.CLOSE);
                else
                    setState(State.OPEN);
            }
        });

        root.getChildren().add(body);
        body.getStyleClass().add("body");
    }

    public void setHeadLabel(String text) {
        button.setText(" + " + text);
    }

    public void add(Region element) {
        body.getChildren().add(element);
    }

    public void add(ArrayList<Region> elements) {
        body.getChildren().addAll(elements);
    }

    public void clear() {
        body.getChildren().clear();
    }

    public void setState(State state) {
        this.state = state;

        if (state.openStatus) {
            if (!root.getChildren().contains(body))
                root.getChildren().add(body);
        } else
            root.getChildren().remove(body);
    }
}
