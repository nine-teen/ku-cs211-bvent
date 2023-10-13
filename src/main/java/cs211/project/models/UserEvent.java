package cs211.project.models;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.Objects;

public class UserEvent implements Identifiable<UserEvent.UserEventId> {
    private final ObjectProperty<UserEventId> id = new SimpleObjectProperty<>(this, "id", new UserEventId());

    public UserEvent() { }

    public UserEvent(UserEventId id) {
        this.id.set(id);
    }

    @Override
    public UserEventId getId() {
        return id.get();
    }

    public ObjectProperty<UserEventId> idProperty() {
        return id;
    }

    public static class UserEventId {
        private final StringProperty username = new SimpleStringProperty(this, "username");
        private final StringProperty eventId = new SimpleStringProperty(this, "eventId");

        public UserEventId() { }

        public UserEventId(String username, String eventId) {
            this.username.set(username);
            this.eventId.set(eventId);
        }

        public String getUsername() {
            return username.get();
        }

        public String getEventId() {
            return eventId.get();
        }

        public StringProperty usernameProperty() {
            return username;
        }

        public StringProperty eventIdProperty() {
            return eventId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            UserEventId that = (UserEventId) o;
            return getUsername().equals(that.getUsername()) && getEventId().equals(that.getEventId());
        }

        @Override
        public int hashCode() {
            return Objects.hash(getUsername(), getEventId());
        }
    }
}
