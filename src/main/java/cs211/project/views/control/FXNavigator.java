package cs211.project.views.control;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;

import cs211.project.component.FXView;

public class FXNavigator extends FXView {
    public FXNavigator(String text) {
        this(new Label(text));
    }

    public FXNavigator(Region region) {
        root = new HBox();
        root.getStyleClass().add("fx-navigator");

        root.getChildren().add(region);
    }
}
