package cs211.project.views.control;

import java.util.regex.Pattern;

import javafx.animation.KeyValue;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Priority;

import javafx.util.Duration;

import cs211.project.component.FXView;

public class FXTextField extends FXView {
    public enum State { FOCUSED, UNFOCUSED }
    public enum Status {
        NONE(""),
        SUCCESS("success"),
        DANGER("danger");

        private final String styleClass;

        Status(String styleClass) {
            this.styleClass = styleClass;
        }
    }

    protected final Timeline timeline = new Timeline();

    protected final Pattern pattern;
    protected final Label label = new Label();
    protected final Label error = new Label();
    protected final HBox body = new HBox();
    protected final TextField textField = new TextField();
    protected final StackPane stackPane = new StackPane();

    protected State state;
    protected Status status = Status.NONE;

    protected String errorMessage;

    public FXTextField() {
        this("");
    }

    public FXTextField(String text) {
        this(text, ".*", "");
    }

    public FXTextField(String text, String regex, String errorMessage) {
        this.errorMessage = errorMessage;

        pattern = Pattern.compile(regex);

        root.getStyleClass().add("fx-text-field");

        root.getChildren().add(stackPane);
        stackPane.getStyleClass().add("stack-pane");

        final KeyFrame start = new KeyFrame(
                Duration.ZERO,
                new KeyValue(label.styleProperty(), "-fx-font-size: 1em;"),
                new KeyValue(label.translateYProperty(), 0)
        );
        final KeyFrame end = new KeyFrame(
                Duration.millis(50),
                new KeyValue(label.styleProperty(), "-fx-font-size: .8em;"),
                new KeyValue(label.translateYProperty(), -25.5)
        );
        timeline.getKeyFrames().addAll(start, end);

        stackPane.getChildren().add(body);
        body.getStyleClass().add("body");

        body.getChildren().add(textField);
        HBox.setHgrow(textField, Priority.SOMETIMES);

        textField.focusedProperty().addListener(((observableValue, aBoolean, t1) -> {
            if (t1) setState(State.FOCUSED);
            else setState(State.UNFOCUSED);
        }));
        textField.textProperty().addListener(((observableValue, s, t1) -> {
            if (t1.isEmpty()) setStatus(Status.NONE);
            else if (pattern.matcher(t1).matches()) setStatus(Status.SUCCESS);
            else setStatus(Status.DANGER);
        }));

        stackPane.getChildren().add(label);
        label.setOnMouseClicked((mouseEvent -> textField.requestFocus()));

        root.getChildren().add(error);
        error.getStyleClass().add("error");

        setLabel(text);
    }

    public static void sync(TextField l, TextField r) {
        l.textProperty().addListener(((observableValue, s, t1) -> {
            r.setText(l.getText());
        }));
        r.textProperty().addListener(((observableValue, s, t1) -> {
            l.setText(r.getText());
        }));
    }

    public void setLabel(String text) {
        label.setText(text);
    }

    public void setState(State state) {
        if (this.state != state) {
            this.state = state;

            switch (state) {
                case FOCUSED -> {
                    root.getStyleClass().add("focus");
                    if (textField.getText().isEmpty()) {
                        timeline.setRate(1);
                        timeline.play();
                    }
                }
                case UNFOCUSED -> {
                    root.getStyleClass().remove("focus");
                    if (textField.getText().isEmpty()) {
                        timeline.setRate(-1);
                        timeline.play();
                    }
                }
            }
        }
    }

    public void setStatus(Status status) {
        root.getStyleClass().remove(this.status.styleClass);

        this.status = status;
        root.getStyleClass().add(status.styleClass);

        if (status == Status.DANGER) error.setText(errorMessage);
        else error.setText("");
    }

    public State getState() {
        return state;
    }

    public Status getStatus() {
        return status;
    }
}
