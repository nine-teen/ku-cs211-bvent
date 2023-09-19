package cs211.project.controls;

import cs211.project.component.FXView;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.value.ObservableValue;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class FXCard extends FXView {

    protected String fxCardId;
    protected EventHandler<MouseEvent> onCardClicked;
    protected final StackPane stackPane = new StackPane();
    protected final Timeline scaleDownTimeline = new Timeline();
    protected final Timeline scaleUpTimeline = new Timeline();
    protected Pane body;
    public FXCard() {}
    
    public FXCard(Pane body) {
        this(body,false);
    }

    public FXCard(Pane body,Boolean clickAnimation) {
        this.body = body;
        getRoot().getStyleClass().add("fx-card");
        getRoot().getChildren().add(stackPane);
        VBox.setVgrow(body, Priority.SOMETIMES);
        stackPane.getStyleClass().add("stack-pane");

        body.getStyleClass().add("body");
        stackPane.getChildren().add(body);

        if(clickAnimation) {
            setupBehavior();
        }

        getRoot().setOnMouseClicked(event -> {
            if (onCardClicked != null) {
                onCardClicked.handle(event);
            }
        });
    }

    protected void setupBehavior() {
        KeyFrame scaleDownFrame = new KeyFrame(Duration.millis(3), event -> {
            double currentScaleX = getRoot().getScaleX();
            double currentScaleY = getRoot().getScaleY();
            if (currentScaleX > 0.95 && currentScaleY > 0.95) {
                getRoot().setScaleX(currentScaleX - 0.001);
                getRoot().setScaleY(currentScaleY - 0.001);
            } else {
                scaleDownTimeline.stop();
            }
        });

        KeyFrame scaleUpFrame = new KeyFrame(Duration.millis(3), event -> {
            double currentScaleX = getRoot().getScaleX();
            double currentScaleY = getRoot().getScaleY();
            if (currentScaleX < 1.0 && currentScaleY < 1.0) {
                getRoot().setScaleX(currentScaleX + 0.001);
                getRoot().setScaleY(currentScaleY + 0.001);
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

        DropShadow dropShadow = new DropShadow();
        dropShadow.setRadius(20);
        dropShadow.setSpread(0.03);
        dropShadow.setColor(Color.web("#bcbcbc"));
        getRoot().hoverProperty().addListener((ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean show) -> {
            if (show) {
                getRoot().setEffect(dropShadow);
            } else {
                getRoot().setEffect(null);
            }
        });
        getRoot().addEventFilter(MouseEvent.MOUSE_PRESSED, mousePressedHandler);
        getRoot().addEventFilter(MouseEvent.MOUSE_RELEASED, mouseReleasedHandler);
    }

    public void setBody(Pane body){
        this.body = body;
        body.getStyleClass().add("body");
        stackPane.getChildren().clear();
        stackPane.getChildren().add(body);
    }

    public void setFxCardId(String fxCardId) {
        this.fxCardId = fxCardId;
    }

    public String getFxCardId() {
        return fxCardId;
    }
    public void setOnCardClicked(EventHandler<MouseEvent> handler) {
        this.onCardClicked = handler;
    }
}
