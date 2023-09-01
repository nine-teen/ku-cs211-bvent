package cs211.project.models;

import javafx.scene.control.Label;
import javafx.scene.input.DataFormat;

import java.io.Serializable;

public class Activity implements Serializable {
    private String actName = "";
    private String description = "";
    private String id = "";

    public static final DataFormat FORMAT = new DataFormat("cs211.project.models.Activity");

    public Activity(String id, String actName){
        this.actName = actName;
        this.id = id;
    }

    public Activity(String id, String actName, String des){
        this.actName = actName;
        this.id = id;
        this.description = des;
    }

    public String getActName() {
        return actName;
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }
}
