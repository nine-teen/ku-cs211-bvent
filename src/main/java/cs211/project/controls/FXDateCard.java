package cs211.project.controls;

import javafx.scene.Node;
import javafx.scene.layout.Pane;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
    public static State getStateForDate(LocalDateTime date) {
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        
        switch (dayOfWeek) {
            case MONDAY:
                return State.MONDAY;
            case TUESDAY:
                return State.TUESDAY;
            case WEDNESDAY:
                return State.WEDNESDAY;
            case THURSDAY:
                return State.THURSDAY;
            case FRIDAY:
                return State.FRIDAY;
            case SATURDAY:
                return State.SATURDAY;
            case SUNDAY:
                return State.SUNDAY;
            default:
                return State.DEFAULT;
        }
    }
}
