package cs211.project.views;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;

import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.ScrollPane;

import javafx.geometry.Orientation;

import cs211.project.component.FXView;

public class AccountManagement extends FXView {
    private final VBox root = new VBox();

    private final VBox head = new VBox();
    private final HBox header = new HBox();

    private final VBox body = new VBox();

    private final VBox userCollectionBox = new VBox();
    private final ScrollPane userCollectionScrollPane = new ScrollPane();

    @Override
    public void initialize() {
        super.initialize();
        setRoot(root);
        root.setId("accountManagement");
        root.setSpacing(20);

        root.getChildren().addAll(head, new Separator(Orientation.HORIZONTAL), body);
        head.getStyleClass().add("head");

        head.getChildren().add(header);
        header.getStyleClass().add("header");

        header.getChildren().add(new Label("Account Management"));

        body.getChildren().add(userCollectionScrollPane);
        userCollectionScrollPane.setFitToWidth(true);
        userCollectionScrollPane.setFitToHeight(true);
        VBox.setVgrow(userCollectionScrollPane, Priority.ALWAYS);

        userCollectionScrollPane.setContent(userCollectionBox);
        userCollectionBox.setId("userCollectionBox");
        userCollectionBox.setSpacing(10);
    }
}
