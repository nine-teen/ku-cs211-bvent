package cs211.project.models;

import javafx.beans.property.StringProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;

import cs211.project.services.FXLocalDateTimeInterval;

public class Activity implements Identifiable<String> {
    private final StringProperty id = new SimpleStringProperty(this, "id");

    private final StringProperty name = new SimpleStringProperty(this, "name");
    private final StringProperty description = new SimpleStringProperty(this, "description");

    private final ObjectProperty<FXLocalDateTimeInterval> time = new SimpleObjectProperty<>(this, "time");

    public Activity() { }

    public Activity(String id, String name, String description, FXLocalDateTimeInterval time) {
        this.id.set(id);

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

    public void setTime(FXLocalDateTimeInterval time) {
        this.time.set(time);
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

    public FXLocalDateTimeInterval getTime() {
        return time.get();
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

    public ObjectProperty<FXLocalDateTimeInterval> timeProperty() {
        return time;
    }
}
