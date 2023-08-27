package cs211.project.views.control;

import javafx.scene.text.Text;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;

import cs211.project.component.FXView;

public class FXNavigator extends FXView {
    private final HBox iconBox = new HBox();

    private Text icon;

    public FXNavigator(Text icon, Region region) {
        root = new HBox();

        root.getStyleClass().add("fx-navigator");

        root.getChildren().addAll(iconBox, region);
        iconBox.getStyleClass().add("iconBox");

        setIcon(icon);
    }

    public void setIcon(Text icon) {
        this.icon = icon;

        iconBox.getChildren().clear();
        iconBox.getChildren().add(icon);
    }

    public Text getIcon() {
        return icon;
    }
}
