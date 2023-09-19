package cs211.project.controls;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;

import cs211.project.component.FXView;

public class FXNavigator extends FXView {
    public FXNavigator(String text) {
        this(new Label(text));
    }

    public FXNavigator(Region region) {
        setRoot(new HBox());
        getRoot().getStyleClass().add("fx-navigator");

        getRoot().getChildren().add(region);
    }
}
