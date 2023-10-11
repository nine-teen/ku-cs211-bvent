package cs211.project.models;

import java.time.LocalDateTime;

import java.util.Objects;

import javafx.beans.property.*;

public class Activity implements StringIdentifiable ,Comparable<Activity>{
    private final StringProperty id = new SimpleStringProperty(this, "id");
    private final StringProperty parentId = new SimpleStringProperty(this, "parentId");

    private final StringProperty name = new SimpleStringProperty(this, "name");
    private final StringProperty description = new SimpleStringProperty(this, "description");
    private final BooleanProperty finished = new SimpleBooleanProperty(this, "finished");

    private final ObjectProperty<Interval<LocalDateTime>> time = new SimpleObjectProperty<>(this, "time");

    public Activity() { }

    public Activity(String id, String parentId, String name, String description, Interval<LocalDateTime> time) {
        this.id.set(id);
        this.parentId.set(parentId);

        setName(name);
        setDescription(description);
        setTime(time);
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public void setDescription(String description) {
        this.description.set(description);
    }

    public void setFinished(boolean finished) {
        this.finished.set(finished);
    }

    public void setTime(Interval<LocalDateTime> time) {
        this.time.set(time);
    }

    @Override
    public String getId() {
        return id.get();
    }

    public String getParentId() {
        return parentId.get();
    }

    public String getName() {
        return name.get();
    }

    public String getDescription() {
        return description.get();
    }

    public boolean isFinished() {
        return finished.get();
    }

    public Interval<LocalDateTime> getTime() {
        return time.get();
    }

    public StringProperty idProperty() {
        return id;
    }

    public StringProperty parentIdProperty() {
        return parentId;
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty descriptionProperty() {
        return description;
    }

    public BooleanProperty finishedProperty() {
        return finished;
    }

    public ObjectProperty<Interval<LocalDateTime>> timeProperty() {
        return time;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Activity activity = (Activity) o;
        return Objects.equals(id, activity.id);
    }

    public void update() {
        LocalDateTime now = LocalDateTime.now();
        this.finished.set(now.isAfter(getTime().getEnd()));
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public int compareTo(Activity other) {
        return this.getTime().getStart().compareTo(other.getTime().getStart());
    }
}
