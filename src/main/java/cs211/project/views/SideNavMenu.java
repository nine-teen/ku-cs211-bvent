package cs211.project.views;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import cs211.project.cs211661project.HelloApplication;

import cs211.project.component.FXView;

public class SideNavMenu extends FXView {
    private final HBox logo = new HBox();
    private final VBox head = new VBox();
    private final VBox body = new VBox();

    @Override
    public void initialize() {
        root.setId("sideNavMenu");

        root.getChildren().add(head);
        head.getStyleClass().add("head");

        head.getChildren().add(logo);
        logo.getStyleClass().add("logo");
        logo.getChildren().addAll(HelloApplication.app.LOGO, new Label(HelloApplication.app.NAME));

        root.getChildren().add(body);
        body.setId("sideNavMenu-body");
    }
}
