package cs211.project.services;

import javafx.scene.layout.Priority;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.ColumnConstraints;

public class FXUtil {
    public static final RowConstraints filledRowConstraints = new RowConstraints();
    public static final ColumnConstraints filledColumnConstraints = new ColumnConstraints();

    static {
        filledRowConstraints.setVgrow(Priority.ALWAYS);
        filledColumnConstraints.setHgrow(Priority.ALWAYS);
    }
}
