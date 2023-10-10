package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.cs211661project.BVent;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class SideNavMenu extends FXView {
    private final VBox root = new VBox();

    private final HBox head = new HBox();

    private final ScrollPane bodyScroll = new ScrollPane();

    private final VBox body = new VBox();
    private final VBox navBox = new VBox();

    @Override
    public void initialize() {
        super.initialize();
        setRoot(root);
        root.setId("sideNavMenu");

        root.getChildren().addAll(head, new Separator(), bodyScroll);
        root.setSpacing(20);

        bodyScroll.setContent(body);
        bodyScroll.setFitToWidth(true);
        bodyScroll.setFitToHeight(true);
        VBox.setVgrow(bodyScroll, Priority.ALWAYS);

        Text icon = BVent.getProperty().getIcon();
        icon.getStyleClass().add("icon");

        head.getStyleClass().add("head");
        head.getChildren().addAll(icon, new Label(BVent.getProperty().getName()));
        head.setAlignment(Pos.CENTER_LEFT);
        head.setSpacing(10);

        body.getChildren().add(navBox);
        navBox.setId("navBox");
        navBox.setSpacing(15);
    }
}
