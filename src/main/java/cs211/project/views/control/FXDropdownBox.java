package cs211.project.views.control;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Region;

import java.util.ArrayList;

import cs211.project.component.FXView;

public class FXDropdownBox extends FXView {
    private final Button headButton = new Button();
    private final HBox head = new HBox();
    private final VBox body = new VBox();

    public FXDropdownBox() {
        // head button
        head.getStyleClass().add("head");
        head.getChildren().add(headButton);
        root.getChildren().add(head);

        body.getStyleClass().add("body");
        root.getChildren().add(body);

        root.getStyleClass().add("dropdown-box");
    }

    public void add(Region element) {
        body.getChildren().add(element);
    }

    public void add(ArrayList<Region> elements) {
        body.getChildren().addAll(elements);
    }

    public void clear() {
        body.getChildren().clear();
    }

    public void setHeadLabel(String text) {
        headButton.setText(text);
    }
}
