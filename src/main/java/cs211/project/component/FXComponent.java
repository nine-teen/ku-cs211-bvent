package cs211.project.component;

import javafx.scene.layout.VBox;
import javafx.scene.layout.Pane;

public class FXComponent {
    protected Pane root = new VBox();

    public void initialize() { }

    public void setRoot(Pane root) {
        this.root = root;
    }

    public Pane getRoot() {
        return root;
    }
}
