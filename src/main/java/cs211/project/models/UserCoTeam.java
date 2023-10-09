package cs211.project.models;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.Objects;

public class UserCoTeam implements Identifiable<UserCoTeam.UserCoTeamId> {
    private final ObjectProperty<UserCoTeamId> id = new SimpleObjectProperty<>(this, "id", new UserCoTeamId());

    public UserCoTeam() { }

    public UserCoTeam(UserCoTeamId id) {
        this.id.set(id);
    }

    @Override
    public UserCoTeamId getId() {
        return id.get();
    }

    public ObjectProperty<UserCoTeamId> idProperty() {
        return id;
    }

    public static class UserCoTeamId {
        private final StringProperty username = new SimpleStringProperty(this, "username");
        private final StringProperty coTeamId = new SimpleStringProperty(this, "coTeamId");

        public UserCoTeamId() { }

        public UserCoTeamId(String username, String coTeamId) {
            this.username.set(username);
            this.coTeamId.set(coTeamId);
        }

        public String getUsername() {
            return username.get();
        }

        public String getCoTeamId() {
            return coTeamId.get();
        }

        public StringProperty usernameProperty() {
            return username;
        }

        public StringProperty coTeamIdProperty() {
            return coTeamId;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            UserCoTeamId that = (UserCoTeamId) o;
            return getUsername().equals(that.getUsername()) && getCoTeamId().equals(that.getCoTeamId());
        }

        @Override
        public int hashCode() {
            return Objects.hash(getUsername(), getCoTeamId());
        }
    }
}
