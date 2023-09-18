package cs211.project.controls;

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

    public FXDateCard(Pane body) {
        this(body, false, State.DEFAULT);
    }

    public FXDateCard(Pane body, Boolean clickAnimation) {
        this(body, clickAnimation, State.DEFAULT);
    }

    public FXDateCard(Pane body, Boolean clickAnimation, State dateState) {
        super(body, clickAnimation);
        getRoot().getStyleClass().remove("fx-card");
        getRoot().getStyleClass().add("fx-date-card");
        setDateState(dateState);
    }

    public void setDateState(State dateState) {
        getRoot().getStyleClass().remove(this.dateState.getStyleClass());
        this.dateState = dateState;
        getRoot().getStyleClass().add(dateState.getStyleClass());
    }

    public State getDateState() {
        return dateState;
    }
}
