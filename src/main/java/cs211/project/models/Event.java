package cs211.project.models;

import java.time.LocalDateTime;

import java.util.Objects;

import javafx.beans.property.*;

import cs211.project.models.collection.UserCollection;
import cs211.project.models.collection.CoTeamCollection;
import cs211.project.models.collection.ActivityCollection;

public class Event implements StringIdentifiable {
    public enum Status { UPCOMING, ONGOING, COMPLETED}

    private final StringProperty id = new SimpleStringProperty(this, "id");
    private final StringProperty username = new SimpleStringProperty(this, "username");
    
    private final StringProperty name = new SimpleStringProperty(this, "name");
    private final StringProperty description = new SimpleStringProperty(this, "description");
    private final StringProperty location = new SimpleStringProperty(this, "location");
    private final IntegerProperty maxMember = new SimpleIntegerProperty(this, "maxMember");
    private final BooleanProperty cancelled = new SimpleBooleanProperty(this, "cancelled");

    private final ObjectProperty<Interval<LocalDateTime>> time = new SimpleObjectProperty<>(this, "time");
    private final ObjectProperty<Status> status = new SimpleObjectProperty<>(this, "status");
    private final ActivityCollection activities = new ActivityCollection();
    private final UserCollection members = new UserCollection();

    public Event() { }

    public Event(String id, String username, String name, String description, String location, int maxMember, Interval<LocalDateTime> time) {
        this.id.set(id);
        this.username.set(username);

        setName(name);
        setDescription(description);
        setLocation(location);
        setMaxMember(maxMember);
        setTime(time);
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public void setDescription(String description) {
        this.description.set(description);
    }

    public void setLocation(String location) {
        this.location.set(location);
    }

    public void setMaxMember(int maxMember) {
        this.maxMember.set(maxMember);
    }

    public void setCancelled(boolean cancelled) {
        this.cancelled.set(cancelled);
    }

    public void setTime(Interval<LocalDateTime> time) {
        this.time.set(time);
    }

    public void setStatus(Status status) {
        this.status.set(status);
    }
    
    @Override
    public String getId() {
        return id.get();
    }

    public String getUsername() {
        return username.get();
    }

    public String getName() {
        return name.get();
    }

    public String getDescription() {
        return description.get();
    }

    public String getLocation() {
        return location.get();
    }

    public int getMaxMember() {
        return maxMember.get();
    }

    public boolean isCancelled() {
        return cancelled.get();
    }

    public Interval<LocalDateTime> getTime() {
        return time.get();
    }

    public Status getStatus() {
        update();
        return status.get();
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

    public StringProperty usernameProperty() {
        return username;
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty descriptionProperty() {
        return description;
    }

    public StringProperty locationProperty() {
        return location;
    }

    public IntegerProperty maxMemberProperty() {
        return maxMember;
    }

    public BooleanProperty cancelledProperty() {
        return cancelled;
    }

    public ObjectProperty<Interval<LocalDateTime>> timeProperty() {
        return time;
    }

    public ObjectProperty<Status> statusProperty() {
        return status;
    }

    public void update() {
        LocalDateTime now = LocalDateTime.now();

        if (now.isBefore(getTime().getStart()))
            setStatus(Status.UPCOMING);
        else if (now.isAfter(getTime().getEnd()))
            setStatus(Status.COMPLETED);
        else
            setStatus(Status.ONGOING);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Event event = (Event) o;
        return Objects.equals(id, event.id);
    }

    @Override
    public String toString() {
        return "Event{" +
                "id=" + id +
                ", name=" + name +
                ", description=" + description +
                ", location=" + location +
                ", maxMember=" + maxMember +
                ", time=" + time +
                ", status=" + status +
                ", activities=" + activities +
                ", members=" + members +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
