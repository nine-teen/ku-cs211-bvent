package cs211.project.controls;

import javafx.scene.layout.Pane;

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

    public FXHistoryCard(Pane body) {
        this(body, false, State.DEFAULT);
    }

    public FXHistoryCard(Pane body, Boolean clickAnimation) {
        this(body, clickAnimation, State.DEFAULT);
    }

    public FXHistoryCard(Pane body, Boolean clickAnimation, State historyState) {
        super(body, clickAnimation);
        getRoot().getStyleClass().remove("fx-card");
        getRoot().getStyleClass().add("fx-history-card");
        setHistoryState(historyState);
    }

    public void setHistoryState(State historyState) {
        getRoot().getStyleClass().remove(this.histortyState.getStyleClass());
        this.histortyState = historyState;
        getRoot().getStyleClass().add(historyState.getStyleClass());
    }

    public State getHistoryState() {
        return histortyState;
    }
}
