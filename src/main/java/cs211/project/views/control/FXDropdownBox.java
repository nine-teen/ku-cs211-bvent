package cs211.project.views.control;

import javafx.animation.KeyValue;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import javafx.scene.text.Text;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Region;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

import cs211.project.component.FXView;

public class FXDropdownBox extends FXView {
    public enum State { OPEN, CLOSE }

    private final Text icon = GlyphsDude.createIcon(FontAwesomeIcon.CHEVRON_RIGHT, ".7em");
    protected final Timeline timeline = new Timeline();

    private final HBox iconBox = new HBox();
    private final VBox body = new VBox();
    private final FXIconNavigator head;

    private State state;

    public FXDropdownBox(FXIconNavigator head) {
        this(head, State.CLOSE);
    }

    public FXDropdownBox(FXIconNavigator head, State state) {
        this.head = head;

        root.getStyleClass().add("dropdown-box");

        final KeyFrame start = new KeyFrame(
                Duration.ZERO,
                new KeyValue(icon.rotateProperty(), 0)
        );
        final KeyFrame end = new KeyFrame(
                Duration.millis(50),
                new KeyValue(icon.rotateProperty(), 90)
        );
        timeline.getKeyFrames().addAll(start, end);

        root.getChildren().add(head.getRoot());
        head.getRoot().getStyleClass().add("head");
        head.getRoot().setOnMouseClicked(mouseEvent -> {
            switch (this.state) {
                case OPEN -> setState(State.CLOSE);
                case CLOSE -> setState(State.OPEN);
            }
        });

        head.getRoot().getChildren().add(0, iconBox);
        iconBox.getStyleClass().add("icon-box");

        iconBox.getChildren().add(icon);

        body.getStyleClass().add("body");

        setState(state);
        clear();
    }

    public void add(Region element) {
        body.getChildren().add(element);
        iconBox.setVisible(true);
    }

    public void clear() {
        body.getChildren().clear();
        iconBox.setVisible(false);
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

    public FXIconNavigator getHead() {
        return head;
    }
}
