package cs211.project.models;

import javafx.beans.property.*;

import cs211.project.models.collection.UserCollection;
import cs211.project.models.collection.CoTeamCollection;
import cs211.project.models.collection.ActivityCollection;

import cs211.project.services.FXLocalDateTimeInterval;

public class Event implements Identifiable<String> {
    public enum Status { UPCOMING, ONGOING, COMPLETED, CANCELLED }

    private final StringProperty id = new SimpleStringProperty(this, "id");

    private final StringProperty name = new SimpleStringProperty(this, "name");
    private final StringProperty description = new SimpleStringProperty(this, "description");
    private final StringProperty location = new SimpleStringProperty(this, "location");
    private final IntegerProperty maxMember = new SimpleIntegerProperty(this, "maxMember");

    private final ObjectProperty<FXLocalDateTimeInterval> registrationTime = new SimpleObjectProperty<>(this, "registrationTime");
    private final ObjectProperty<FXLocalDateTimeInterval> eventTime = new SimpleObjectProperty<>(this, "eventTime");
    private final ObjectProperty<Status> status = new SimpleObjectProperty<>(this, "status");

    private final ActivityCollection activities = new ActivityCollection();
    private final CoTeamCollection coTeams = new CoTeamCollection();
    private final UserCollection members = new UserCollection();

    public Event() { }

    public Event(String id, String name, String description, String location, int maxMember, FXLocalDateTimeInterval registrationTime, FXLocalDateTimeInterval eventTime) {
        this.id.set(id);

        setName(name);
        setDescription(description);
        setLocation(location);
        setMaxMember(maxMember);
        setRegistrationTime(registrationTime);
        setEventTime(eventTime);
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

    public void setRegistrationTime(FXLocalDateTimeInterval registrationTime) {
        this.registrationTime.set(registrationTime);
    }

    public void setEventTime(FXLocalDateTimeInterval eventTime) {
        this.eventTime.set(eventTime);
    }

    public void setStatus(Status status) {
        this.status.set(status);
    }

    @Override
    public String getId() {
        return id.get();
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

    public FXLocalDateTimeInterval getRegistrationTime() {
        return registrationTime.get();
    }

    public FXLocalDateTimeInterval getEventTime() {
        return eventTime.get();
    }

    public Status getStatus() {
        return status.get();
    }

    public ActivityCollection getActivities() {
        return activities;
    }

    public CoTeamCollection getCoTeams() {
        return coTeams;
    }

    public UserCollection getMembers() {
        return members;
    }

    public StringProperty idProperty() {
        return id;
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

    public ObjectProperty<FXLocalDateTimeInterval> registrationTimeProperty() {
        return registrationTime;
    }

    public ObjectProperty<FXLocalDateTimeInterval> eventTimeProperty() {
        return eventTime;
    }

    public ObjectProperty<Status> statusProperty() {
        return status;
    }
}
