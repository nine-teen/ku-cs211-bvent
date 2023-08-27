package cs211.project.component;

import javafx.scene.layout.VBox;
import javafx.scene.layout.Pane;

import cs211.project.cs211661project.HelloApplication;
import cs211.project.cs211661project.ApplicationVariableConfig;

public class FXComponent {
    protected Pane root = new VBox();
    protected ApplicationVariableConfig.Role role;

    public FXComponent() {
        role = HelloApplication.app.role;
    }

    public void initialize() { }

    public void setRoot(Pane root) {
        this.root = root;
    }

    public Pane getRoot() {
        return root;
    }
}
