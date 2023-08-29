package cs211.project.views.control;

import javafx.scene.layout.VBox;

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

    public FXDateCard(VBox body) {
        this(body, false, State.DEFAULT);
    }

    public FXDateCard(VBox body, Boolean clickAnimation) {
        this(body, clickAnimation, State.DEFAULT);
    }

    public FXDateCard(VBox body, Boolean clickAnimation, State dateState) {
        super(body, clickAnimation);
        root.getStyleClass().remove("fx-card");
        root.getStyleClass().add("fx-date-card");
        setDateState(dateState);
    }

    public void setDateState(State dateState) {
        root.getStyleClass().remove(this.dateState.getStyleClass());
        this.dateState = dateState;
        root.getStyleClass().add(dateState.getStyleClass());
    }

    public State getDateState() {
        return dateState;
    }
}
