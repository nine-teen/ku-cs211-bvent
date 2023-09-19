package cs211.project.controls;

import javafx.scene.control.Label;
import javafx.scene.text.Text;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;

public class FXIconNavigator extends FXNavigator {
    private final HBox iconBox = new HBox();

    private Text icon;

    public FXIconNavigator(Text icon, String text) {
        this(icon, new Label(text));
    }

    public FXIconNavigator(Text icon, Region region) {
        super(region);
        getRoot().getStyleClass().add("fx-icon-navigator");

        getRoot().getChildren().add(0, iconBox);
        iconBox.getStyleClass().add("icon-box");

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
