package cs211.project.views.control;

import cs211.project.component.FXView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class FXCard extends FXView {

    public enum State {
        DEFAULT(""),
        WARNING("warning"),
        SUCCESS("success"),
        DANGER("danger");

        private final String styleClass;

        State(String styleClass) {
            this.styleClass = styleClass;
        }
    }
    
    public enum OnClick {
        TRUE,
        FASLE;
    }
    protected final StackPane stackPane = new StackPane();
    protected VBox body = new VBox();
    protected final Timeline scaleDownTimeline = new Timeline();
    protected final Timeline scaleUpTimeline = new Timeline();
    
    private State state = State.DEFAULT;

    public FXCard(VBox body) {
        this(body,OnClick.FASLE,State.DEFAULT);
    }
    
    public FXCard(VBox body,OnClick onclick){
        this(body,onclick,State.DEFAULT);
    }

    public FXCard(VBox body,OnClick onclick, State state) {
        this.body = body;
        root.setPadding(new Insets(10));
        root.getStyleClass().add("fx-card");
        root.getChildren().add(stackPane);
        VBox.setVgrow(body, Priority.SOMETIMES);
        stackPane.getStyleClass().add("stack-pane");

        body.getStyleClass().add("body");
        stackPane.getChildren().add(body);

        if(onclick == OnClick.TRUE) {
            setupBehavior();
        }

        setState(state);
    
    }

    private void setupBehavior() {
        KeyFrame scaleDownFrame = new KeyFrame(Duration.millis(3), event -> {
            double currentScaleX = root.getScaleX();
            double currentScaleY = root.getScaleY();
            if (currentScaleX > 0.95 && currentScaleY > 0.95) {
                root.setScaleX(currentScaleX - 0.001);
                root.setScaleY(currentScaleY - 0.001);
            } else {
                scaleDownTimeline.stop();
            }
        });

        KeyFrame scaleUpFrame = new KeyFrame(Duration.millis(3), event -> {
            double currentScaleX = root.getScaleX();
            double currentScaleY = root.getScaleY();
            if (currentScaleX < 1.0 && currentScaleY < 1.0) {
                root.setScaleX(currentScaleX + 0.001);
                root.setScaleY(currentScaleY + 0.001);
            } else {
                scaleUpTimeline.stop();
            }
        });

        scaleDownTimeline.getKeyFrames().add(scaleDownFrame);
        scaleDownTimeline.setCycleCount(Timeline.INDEFINITE);

        scaleUpTimeline.getKeyFrames().add(scaleUpFrame);
        scaleUpTimeline.setCycleCount(Timeline.INDEFINITE);

        EventHandler<MouseEvent> mousePressedHandler = event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                scaleDownTimeline.play();
                event.consume();
            }
        };

        EventHandler<MouseEvent> mouseReleasedHandler = event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                scaleDownTimeline.stop();
                scaleUpTimeline.play();
                event.consume();
            }
        };

        root.addEventFilter(MouseEvent.MOUSE_PRESSED, mousePressedHandler);
        root.addEventFilter(MouseEvent.MOUSE_RELEASED, mouseReleasedHandler);
    }

    public void setState(State state) {
        root.getStyleClass().remove(this.state.styleClass);

        this.state = state;
        root.getStyleClass().add(state.styleClass);
    }

    public State getState() {
        return state;
    }

}
