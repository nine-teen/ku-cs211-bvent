package cs211.project.models;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.Objects;

public class UserBlackList implements Identifiable<UserBlackList.UserBlackListId> {
    private final ObjectProperty<UserBlackListId> id = new SimpleObjectProperty<>(this, "id", new UserBlackListId());

    public UserBlackList() { }

    public UserBlackList(UserBlackListId id) {
        this.id.set(id);
    }

    public UserBlackListId getId() {
        return id.get();
    }

    public ObjectProperty<UserBlackListId> idProperty() {
        return id;
    }

    public static class UserBlackListId {
        private final StringProperty username = new SimpleStringProperty(this, "username");
        private final StringProperty refId = new SimpleStringProperty(this, "refId");

        public UserBlackListId() { }

        public UserBlackListId(String username, String refId) {
            this.username.set(username);
            this.refId.set(refId);
        }

        public String getUsername() {
            return username.get();
        }

        public String getRefId() {
            return refId.get();
        }

        public StringProperty usernameProperty() {
            return username;
        }

        public StringProperty refIdProperty() {
            return refId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            UserBlackListId that = (UserBlackListId) o;
            return getUsername().equals(that.getUsername()) && getRefId().equals(that.getRefId());
        }

        @Override
        public int hashCode() {
            return Objects.hash(getUsername(), getRefId());
        }
    }
}
