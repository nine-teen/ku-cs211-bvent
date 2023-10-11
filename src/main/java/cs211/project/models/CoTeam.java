package cs211.project.models;

import java.time.LocalDateTime;

import java.util.Objects;

import javafx.beans.property.*;

import cs211.project.models.collection.UserCollection;
import cs211.project.models.collection.ActivityCollection;

public class CoTeam implements StringIdentifiable {
    private final StringProperty id = new SimpleStringProperty(this, "id");
    private final StringProperty eventId = new SimpleStringProperty(this, "eventId");

    private final StringProperty name = new SimpleStringProperty(this, "name");
    private final IntegerProperty maxMember = new SimpleIntegerProperty(this, "maxMember");

    private final ObjectProperty<Interval<LocalDateTime>> time = new SimpleObjectProperty<>(this, "time");
    private final ObjectProperty<Event.Status> status = new SimpleObjectProperty<>(this, "status");

    private final ActivityCollection activities = new ActivityCollection();
    private final UserCollection members = new UserCollection();

    public CoTeam() { }

    public CoTeam(String id, String eventId, String name, int maxMember, Interval<LocalDateTime> time) {
        this.id.set(id);
        this.eventId.set(eventId);

        setName(name);
        setMaxMember(maxMember);
        setTime(time);
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public void setMaxMember(int maxMember) {
        this.maxMember.set(maxMember);
    }

    public void setStatus(Event.Status status) {
        this.status.set(status);
    }

    public void setTime(Interval<LocalDateTime> time) {
        this.time.set(time);
    }

    @Override
    public String getId() {
        return id.get();
    }

    public String getEventId() {
        return eventId.get();
    }

    public String getName() {
        return name.get();
    }

    public int getMaxMember() {
        return maxMember.get();
    }

    public Event.Status getStatus() {
        return status.get();
    }

    public Interval<LocalDateTime> getTime() {
        return time.get();
    }

    public ActivityCollection getActivities() {
        return activities;
    }

    public UserCollection getMembers() {
        return members;
    }

    public StringProperty idProperty() {
        return id;
    }

    public StringProperty eventIdProperty() {
        return eventId;
    }

    public StringProperty nameProperty() {
        return name;
    }

    public IntegerProperty maxMemberProperty() {
        return maxMember;
    }

    public ObjectProperty<Event.Status> statusProperty() {
        return status;
    }

    public ObjectProperty<Interval<LocalDateTime>> timeProperty() {
        return time;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CoTeam coTeam = (CoTeam) o;
        return Objects.equals(id, coTeam.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
