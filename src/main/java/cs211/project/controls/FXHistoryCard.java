package cs211.project.controls;

import javafx.scene.Node;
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
    
    public FXHistoryCard(Node body) {
        this(body, false, State.DEFAULT);
    }

    public FXHistoryCard(Node body, Boolean clickAnimation) {
        this(body, clickAnimation, State.DEFAULT);
    }

    public FXHistoryCard(Node body, Boolean clickAnimation, State historyState) {
        super(body, clickAnimation);
        getStyleClass().remove("fx-card");
        getStyleClass().add("fx-history-card");
        setHistoryState(historyState);
    }

    public void setHistoryState(State historyState) {
        getStyleClass().remove(this.histortyState.getStyleClass());
        this.histortyState = historyState;
        getStyleClass().add(historyState.getStyleClass());
    }

    public State getHistoryState() {
        return histortyState;
    }
}
