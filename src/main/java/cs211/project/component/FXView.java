package cs211.project.component;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

import javafx.scene.layout.StackPane;

public class FXView extends FXComponent {
    private final BooleanProperty loaded = new SimpleBooleanProperty(this, "loaded");

    @Override
    public void initialize() {
        setRoot(new StackPane());
    }

    public void setLoaded(boolean loaded) {
        this.loaded.set(loaded);
    }

    public boolean isLoaded() {
        return loaded.get();
    }

    public BooleanProperty loadedProperty() {
        return loaded;
    }
}
