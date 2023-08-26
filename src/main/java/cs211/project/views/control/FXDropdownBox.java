package cs211.project.views.control;

import javafx.animation.KeyValue;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import javafx.scene.text.Text;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Region;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

import cs211.project.component.FXView;

public class FXDropdownBox extends FXView {
    public enum State { OPEN, CLOSE }

    private final Text chevronRight = GlyphsDude.createIcon(FontAwesomeIcon.CHEVRON_RIGHT, ".7em");
    protected final Timeline timeline = new Timeline();

    private final Label label = new Label();
    private final HBox chevronRightBox = new HBox();
    private final HBox iconBox = new HBox();
    private final HBox head = new HBox();
    private final VBox body = new VBox();

    private Text icon;
    private State state;

    public FXDropdownBox(String text, Text icon) {
        this(text, icon, State.CLOSE);
    }

    public FXDropdownBox(String text, Text icon, State state) {
        root.getStyleClass().add("dropdown-box");

        final KeyFrame start = new KeyFrame(
                Duration.ZERO,
                new KeyValue(chevronRight.rotateProperty(), 0)
        );
        final KeyFrame end = new KeyFrame(
                Duration.millis(50),
                new KeyValue(chevronRight.rotateProperty(), 90)
        );
        timeline.getKeyFrames().addAll(start, end);

        root.getChildren().add(head);
        head.getStyleClass().add("head");
        head.setOnMouseClicked(mouseEvent -> {
            switch (this.state) {
                case OPEN -> setState(State.CLOSE);
                case CLOSE -> setState(State.OPEN);
            }
        });

        head.getChildren().add(chevronRightBox);
        chevronRightBox.getStyleClass().add("chevron-right-box");

        chevronRightBox.getChildren().add(chevronRight);

        head.getChildren().add(iconBox);
        iconBox.getStyleClass().add("icon-box");

        head.getChildren().add(label);

        body.getStyleClass().add("body");

        setLabel(text);
        setIcon(icon);
        setState(state);
        clear();
    }

    public void add(Region element) {
        body.getChildren().add(element);
        chevronRightBox.setVisible(true);
    }

    public void clear() {
        body.getChildren().clear();
        chevronRightBox.setVisible(false);
    }

    public void setLabel(String text) {
        label.setText(text);
    }

    public void setIcon(Text icon) {
        this.icon = icon;

        iconBox.getChildren().clear();
        iconBox.getChildren().add(icon);
    }

    public void setState(State state) {
        if (this.state != state) {
            this.state = state;

            switch (state) {
                case OPEN -> {
                    root.getChildren().add(body);
                    root.getStyleClass().add("focus");
                    timeline.setRate(1);
                }
                case CLOSE -> {
                    root.getChildren().remove(body);
                    root.getStyleClass().remove("focus");
                    timeline.setRate(-1);
                }
            }
            timeline.play();
        }
    }

    public Text getIcon() {
        return icon;
    }
}
