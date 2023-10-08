package cs211.project.controls;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javafx.animation.KeyValue;
import javafx.animation.KeyFrame;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.Priority;
import javafx.scene.text.TextFlow;
import javafx.util.Duration;

import javafx.geometry.Pos;
import javafx.geometry.HPos;
import javafx.beans.value.ChangeListener;

import javafx.scene.text.Text;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

import cs211.project.services.FXAnimation;

public class FXTextField extends StackPane {
    protected static final double HEIGHT = 55;
    protected static final double MIN_HEIGHT = 50;
    protected static final String REG_EX = ".*";

    protected final Text EXCLAMATION = GlyphsDude.createIcon(FontAwesomeIcon.EXCLAMATION, "13");

    protected boolean opened = false;
    protected Pattern pattern = Pattern.compile(REG_EX);
    protected Status status = Status.DEFAULT;

    protected final Label label = new Label();
    protected final Text errorText = new Text();
    protected final TextFlow errorFlow = new TextFlow(errorText);
    protected final TextField textField = new TextField();
    protected final GridPane textFieldGrid = new GridPane();
    protected final GridPane rootGrid = new GridPane();
    protected final GridPane errorGrid = new GridPane();
    protected final StackPane textFieldStack = new StackPane();
    protected final FXAnimation anim = new FXAnimation();

    protected final ChangeListener<Boolean> textFieldFocusPropListener;
    protected final ChangeListener<String> textFieldTextPropListener;

    {
        ColumnConstraints filledColumnConstraints = new ColumnConstraints();
        filledColumnConstraints.setHgrow(Priority.ALWAYS);

        getStyleClass().add("fx-text-field");
        getChildren().addAll(rootGrid);

        rootGrid.getStyleClass().add("root-grid");
        rootGrid.getColumnConstraints().add(filledColumnConstraints);

        rootGrid.add(textFieldStack, 0, 0);
        textFieldStack.getStyleClass().add("text-field-stack");
        textFieldStack.setAlignment(Pos.CENTER_LEFT);

        textFieldStack.getChildren().addAll(textFieldGrid, label);

        textFieldGrid.add(textField, 0, 0);
        textFieldGrid.getColumnConstraints().add(filledColumnConstraints);
        textFieldGrid.setAlignment(Pos.CENTER);

        errorGrid.getStyleClass().add("error-grid");
        errorGrid.setMaxSize(USE_PREF_SIZE, USE_PREF_SIZE);
        GridPane.setHalignment(errorGrid, HPos.RIGHT);

        errorText.getStyleClass().add("error-text");

        errorGrid.add(EXCLAMATION, 0, 0);
        EXCLAMATION.getStyleClass().add("exclamation");

        errorGrid.add(errorFlow, 1, 0);
        errorFlow.getStyleClass().add("error-label");

        setBoxHeight(HEIGHT);

        setOnMouseClicked(mouseEvent -> requestFocus());

        textFieldFocusPropListener = (observableValue, aBoolean, t1) -> {
            if (t1) {
                getStyleClass().add("focused");
                setOpened(true);
            } else {
                getStyleClass().remove("focused");
                close();
            }
        };
        textFieldTextPropListener = (observableValue, s, t1) -> {
            Matcher matcher = pattern.matcher(t1);

            if (matcher.matches()) setStatus(Status.SUCCESS);
            else setStatus(Status.DANGER);
        };

        anim.add(new KeyFrame(
                Duration.ZERO,
                new KeyValue(label.translateYProperty(), 0),
                new KeyValue(label.styleProperty(), "-fx-font-size: 1em;")
        ));

        textField.focusedProperty().addListener(textFieldFocusPropListener);
        textField.textProperty().addListener(textFieldTextPropListener);
    }

    public FXTextField() {
        this(Status.DEFAULT);
    }

    public FXTextField(String label) {
        this(label, Status.DEFAULT);
    }

    public FXTextField(Status status) {
        this("", status);
    }

    public FXTextField(String label, Status status) {
        setLabel(label);
        setStatus(status);
    }

    public void open() {
        if (!textField.getText().isEmpty())
            setOpened(true);
    }

    public void close() {
        if (textField.getText().isEmpty())
            setOpened(false);
    }

    @Override
    public void requestFocus() {
        textField.requestFocus();
    }

    public static void sync(TextField l, TextField r) {
        l.textProperty().addListener(((observableValue, s, t1) -> r.setText(t1)));
        r.textProperty().addListener(((observableValue, s, t1) -> l.setText(t1)));
    }

    public void reset() {
        setText("");
        setStatus(Status.DEFAULT);
        close();
    }

    public void setLabel(String label) {
        this.label.setText(label);
    }

    public void setText(String text) {
        textField.setText(text);
        open();
    }

    public void setRegex(String regex, String errorMessage) {
        pattern = Pattern.compile(regex);
        errorText.setText(errorMessage);
    }

    protected void setOpened(boolean opened) {
        if (this.opened != opened) {
            this.opened = opened;

            if (opened) anim.start();
            else anim.start(-1);
        }
    }

    public void setBoxSize(double width, double height) {
        setBoxWidth(width);
        setBoxHeight(height);
    }

    public void setBoxWidth(double width) {
        setMaxWidth(USE_PREF_SIZE);
        setPrefWidth(width);
    }

    public void setBoxHeight(double height) {
        height = Math.max(height, MIN_HEIGHT);
        textFieldStack.setPrefHeight(height);
        textFieldStack.setMaxHeight(USE_PREF_SIZE);

        anim.add(new KeyFrame(
                Duration.millis(50),
                new KeyValue(label.translateYProperty(), -textFieldStack.getPrefHeight() / 2 - 1.5),
                new KeyValue(label.styleProperty(), "-fx-font-size: .8em;")
        ));
    }

    public void setStatus(Status status) {
        if (this.status != status) {
            getStyleClass().remove(this.status.getStyleClass());
            getStyleClass().add(status.getStyleClass());

            this.status = status;

            if (status == Status.DANGER) rootGrid.add(errorGrid, 0, 1);
            else rootGrid.getChildren().remove(errorGrid);
        }
    }
    public void setErrorText(String text) {
        errorText.setText(text);
    }
    public boolean isOpened() {
        return opened;
    }

    public Label getLabel() {
        return label;
    }

    public TextField getTextField() {
        return textField;
    }

    public Status getStatus() {
        return status;
    }
}
