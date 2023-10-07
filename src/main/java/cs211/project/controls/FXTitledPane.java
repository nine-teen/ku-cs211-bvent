package cs211.project.controls;

import javafx.geometry.NodeOrientation;

import javafx.scene.Node;
import javafx.scene.control.TitledPane;

public class FXTitledPane extends TitledPane {
    {
        getStyleClass().add("fx-titled-pane");

        setExpanded(false);
        setNodeOrientation(NodeOrientation.RIGHT_TO_LEFT);

        setContentOrientation(NodeOrientation.LEFT_TO_RIGHT);
        contentProperty().addListener(((observableValue, node, t1) -> setContentOrientation(NodeOrientation.LEFT_TO_RIGHT)));
    }

    public FXTitledPane() { }

    public FXTitledPane(String title) {
        this(title, null);
    }

    public FXTitledPane(String title, Node content) {
        super(title, content);
    }

    public final void setContentOrientation(NodeOrientation orientation) {
        if (getContent() != null) getContent().setNodeOrientation(orientation);
    }
}
