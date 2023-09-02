package cs211.project.controls;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javafx.animation.KeyValue;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

import javafx.geometry.Pos;
import javafx.geometry.HPos;
import javafx.beans.value.ChangeListener;

import javafx.scene.text.Text;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;

import cs211.project.services.FXUtil;
import cs211.project.services.FXAnimation;

public class FXTextField extends StackPane implements StateTransformable {
    protected static final double HEIGHT = 55;
    protected static final double MIN_HEIGHT = 50;
    protected static final String REG_EX = ".*";

    protected final Text EXCLAMATION = GlyphsDude.createIcon(FontAwesomeIcon.EXCLAMATION, "13");

    protected boolean opened = false;
    protected Pattern pattern = Pattern.compile(REG_EX);
    protected State state = State.DEFAULT;

    protected final Label label = new Label();
    protected final Label errorLabel = new Label();
    protected final TextField textField = new TextField();
    protected final GridPane textFieldGrid = new GridPane();
    protected final GridPane rootGrid = new GridPane();
    protected final GridPane errorGrid = new GridPane();
    protected final StackPane textFieldStack = new StackPane();
    protected final FXAnimation anim = new FXAnimation();

    protected final ChangeListener<Boolean> textFieldFocusPropListener;
    protected final ChangeListener<String> textFieldTextPropListener;

    {
        getStyleClass().add("fx-text-field");
        getChildren().addAll(rootGrid);

        rootGrid.getStyleClass().add("root-grid");
        rootGrid.getColumnConstraints().add(FXUtil.filledColumnConstraints);

        rootGrid.add(textFieldStack, 0, 0);
        textFieldStack.getStyleClass().add("text-field-stack");
        textFieldStack.setAlignment(Pos.CENTER_LEFT);

        textFieldStack.getChildren().addAll(textFieldGrid, label);

        textFieldGrid.add(textField, 0, 0);
        textFieldGrid.getColumnConstraints().add(FXUtil.filledColumnConstraints);
        textFieldGrid.setAlignment(Pos.CENTER);

        errorGrid.getStyleClass().add("error-grid");
        errorGrid.setMaxSize(USE_PREF_SIZE, USE_PREF_SIZE);
        GridPane.setHalignment(errorGrid, HPos.RIGHT);

        errorGrid.add(EXCLAMATION, 0, 0);
        EXCLAMATION.getStyleClass().add("exclamation");

        errorGrid.add(errorLabel, 1, 0);
        errorLabel.getStyleClass().add("error-label");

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

            if (matcher.matches()) setState(State.SUCCESS);
            else setState(State.DANGER);
        };

        anim.addKeyFrame(new KeyFrame(
                Duration.ZERO,
                new KeyValue(label.translateYProperty(), 0),
                new KeyValue(label.styleProperty(), "-fx-font-size: 1em;")
        ));

        textField.focusedProperty().addListener(textFieldFocusPropListener);
        textField.textProperty().addListener(textFieldTextPropListener);
    }

    public FXTextField() {
        this(State.DEFAULT);
    }

    public FXTextField(String label) {
        this(label, State.DEFAULT);
    }

    public FXTextField(State state) {
        this("", state);
    }

    public FXTextField(String label, State state) {
        setLabel(label);
        setState(state);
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

    public void setLabel(String label) {
        this.label.setText(label);
    }

    public void setText(String text) {
        textField.setText(text);
        open();
    }

    public void setRegex(String regex, String errorMessage) {
        pattern = Pattern.compile(regex);
        errorLabel.setText(errorMessage);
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

        anim.addKeyFrame(new KeyFrame(
                Duration.millis(50),
                new KeyValue(label.translateYProperty(), -textFieldStack.getPrefHeight() / 2 - 1.5),
                new KeyValue(label.styleProperty(), "-fx-font-size: .8em;")
        ));
    }

    @Override
    public void setState(State state) {
        if (this.state != state) {
            getStyleClass().remove(this.state.getStyleClass());
            getStyleClass().add(state.getStyleClass());

            this.state = state;

            if (state == State.DANGER) rootGrid.add(errorGrid, 0, 1);
            else rootGrid.getChildren().remove(errorGrid);
        }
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

    @Override
    public State getState() {
        return state;
    }
}
