package cs211.project.views.control;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.text.Text;

public final class FXPasswordField extends FXTextField {
    public enum State { SHOW, HIDE }

    private final Text eye = GlyphsDude.createIcon(FontAwesomeIcon.EYE);
    private final Text eyeSlash = GlyphsDude.createIcon(FontAwesomeIcon.EYE_SLASH);

    private final HBox icon = new HBox();
    private final PasswordField passwordField = new PasswordField();

    private State state = State.SHOW;

    public FXPasswordField() {
        this("");
    }

    public FXPasswordField(String text) {
        this(text, FXPasswordField.State.HIDE);
    }

    public FXPasswordField(String text, State state) {
        super(text);
        FXTextField.sync(textField, passwordField);

        root.getStyleClass().add("fx-password-field");

        passwordField.focusedProperty().addListener(((observableValue, aBoolean, t1) -> {
            if (t1) setState(FXTextField.State.FOCUSED);
            else setState(FXTextField.State.UNFOCUSED);
        }));

        body.getChildren().add(icon);
        HBox.setHgrow(passwordField, Priority.SOMETIMES);
        icon.getStyleClass().add("icon");
        icon.getChildren().add(eye);

        eye.setOnMouseClicked(mouseEvent -> setState(State.HIDE));
        eyeSlash.setOnMouseClicked(mouseEvent -> setState(State.SHOW));

        setState(state);
    }

    public void setState(State state) {
        if (this.state != state) {
            this.state = state;

            icon.getChildren().clear();
            switch (state) {
                case SHOW -> {
                    body.getChildren().remove(passwordField);
                    body.getChildren().add(0, textField);
                    icon.getChildren().add(eye);

                    textField.requestFocus();
                    label.setOnMouseClicked(mouseEvent -> textField.requestFocus());
                }
                case HIDE -> {
                    body.getChildren().remove(textField);
                    body.getChildren().add(0, passwordField);
                    icon.getChildren().add(eyeSlash);

                    passwordField.requestFocus();
                    label.setOnMouseClicked(mouseEvent -> passwordField.requestFocus());
                }
            }
        }
    }
}
