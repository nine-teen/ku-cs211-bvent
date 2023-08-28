package cs211.project.views.control;

import javafx.scene.layout.VBox;


public class FXHistoryCard extends FXCard {

    public enum State {
        DEFAULT(""),
        DONE("done"),
        IN_PROGRESS("in-progress"),
        NOT_YET("not-yet"); 

        private final String styleClass;

        State(String styleClass) {
            this.styleClass = styleClass;
        }

        public String getStyleClass() {
            return styleClass;
        }
    }

    protected State histortyState = State.DEFAULT;

    public FXHistoryCard(VBox body) {
        this(body, false, State.DEFAULT);
    }

    public FXHistoryCard(VBox body, Boolean clickAnimation) {
        this(body, clickAnimation, State.DEFAULT);
    }

    public FXHistoryCard(VBox body, Boolean clickAnimation, State historyState) {
        super(body, clickAnimation);
        root.getStyleClass().remove("fx-card");
        root.getStyleClass().add("fx-history-card");
        setHistoryState(historyState);
    }

    public void setHistoryState(State historyState) {
        root.getStyleClass().remove(this.histortyState.getStyleClass());
        this.histortyState = historyState;
        root.getStyleClass().add(historyState.getStyleClass());
    }

    public State getHistoryState() {
        return histortyState;
    }
}
