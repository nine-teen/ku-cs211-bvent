package cs211.project.models;

import javafx.scene.control.Label;
import javafx.scene.input.DataFormat;

import java.io.Serializable;

public class Activity implements Serializable {
    private String name;
    private String description;
    private String id;
    private String eventId;

    public static final DataFormat FORMAT = new DataFormat("cs211.project.models.Activity");

    public Activity(String id, String actName){
        this.name = actName;
        this.id = id;
    }

    public Activity(String id, String name, String description, String eventId){
        this.name = name;
        this.id = id;
        this.eventId =eventId;
        this.description = description;
    }

    public boolean isId(String id){
        return this.id.equals(id);
    }

    public boolean isName(String name){
        return this.name.equals(name);
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getEventId() {
        return eventId;
    }

    public String getDescription() {
        return description;
    }

}
