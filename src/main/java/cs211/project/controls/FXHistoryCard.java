package cs211.project.controls;

import cs211.project.models.Event;
import javafx.scene.Node;
import javafx.scene.layout.Pane;

public class FXHistoryCard extends FXCard {
    protected Event.Status status;
    
    public FXHistoryCard(Node body, Boolean clickAnimation, Event.Status status) {
        super(body, clickAnimation);
        getStyleClass().remove("fx-card");
        getStyleClass().add("fx-history-card");
        setStatus(status);
    }

    public void setStatus(Event.Status status) {
        this.status = status;
        this.getStyleClass().clear();

        getStyleClass().add("fx-history-card");
        switch (status) {
            case UPCOMING -> getStyleClass().add("up-coming");
            case ONGOING -> getStyleClass().add("on-going");
            case COMPLETED -> getStyleClass().add("completed");
            case CANCELLED -> getStyleClass().add("cancelled");
        }
    }

    public Event.Status getStatus() {
        return status;
    }
}
