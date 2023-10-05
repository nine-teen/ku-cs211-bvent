package cs211.project.models;

import javafx.beans.property.StringProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;

import cs211.project.models.collection.UserCollection;
import cs211.project.models.collection.ActivityCollection;

public class CoTeam implements Identifiable<String> {
    private final StringProperty id = new SimpleStringProperty(this, "id");

    private final StringProperty name = new SimpleStringProperty(this, "name");
    private final IntegerProperty maxMember = new SimpleIntegerProperty(this, "maxMember");

    private final ActivityCollection activities = new ActivityCollection();
    private final UserCollection members = new UserCollection();

    public CoTeam() { }

    public CoTeam(String id, String name, int maxMember) {
        this.id.set(id);

        setName(name);
        setMaxMember(maxMember);
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public void setMaxMember(int maxMember) {
        this.maxMember.set(maxMember);
    }

    @Override
    public String getId() {
        return id.get();
    }

    public String getName() {
        return name.get();
    }

    public int getMaxMember() {
        return maxMember.get();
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

    public StringProperty nameProperty() {
        return name;
    }

    public IntegerProperty maxMemberProperty() {
        return maxMember;
    }
}
