package cs211.project.controls;

import javafx.scene.Node;
import javafx.scene.layout.Pane;

public class FXDateCard extends FXCard {

    public enum State {
        DEFAULT(""),
        MONDAY("monday"),
        TUESDAY("tuesday"),
        WEDNESDAY("wednesday"),
        THURSDAY("thursday"),
        FRIDAY("friday"),
        SATURDAY("saturday"),
        SUNDAY("sunday");

        private final String styleClass;

        State(String styleClass) {
            this.styleClass = styleClass;
        }

        public String getStyleClass() {
            return styleClass;
        }
    }

    protected State dateState = State.DEFAULT;

    public FXDateCard(Node body) {
        this(body, false, State.DEFAULT);
    }

    public FXDateCard(Node body, Boolean clickAnimation) {
        this(body, clickAnimation, State.DEFAULT);
    }

    public FXDateCard(Node body, Boolean clickAnimation, State dateState) {
        super(body, clickAnimation);
        getStyleClass().remove("fx-card");
        getStyleClass().add("fx-date-card");
        setDateState(dateState);
    }

    public void setDateState(State dateState) {
        getStyleClass().remove(this.dateState.getStyleClass());
        this.dateState = dateState;
        getStyleClass().add(dateState.getStyleClass());
    }

    public State getDateState() {
        return dateState;
    }
}
