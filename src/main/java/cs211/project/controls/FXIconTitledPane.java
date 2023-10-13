package cs211.project.controls;

import javafx.scene.Node;

public class FXIconTitledPane extends FXTitledPane {
    {
        getStyleClass().add("fx-icon-titled-pane");
    }

    public FXIconTitledPane(String title, Node icon) {
        this(title, icon, null);
    }

    public FXIconTitledPane(String title, Node icon, Node content) {
        super(title, content);
        setIcon(icon);
    }

    public final void setIcon(Node icon) {
        setGraphic(icon);
    }
}
