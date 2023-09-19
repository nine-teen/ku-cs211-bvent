package cs211.project.component;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

import javafx.scene.layout.Pane;

public abstract class FXComponent {
    private final ObjectProperty<Pane> root = new SimpleObjectProperty<>();

    public abstract void initialize();

    protected void setRoot(Pane root) {
        this.root.set(root);
    }

    public Pane getRoot() {
        return root.get();
    }

    public ObjectProperty<Pane> rootProperty() {
        return root;
    }
}
