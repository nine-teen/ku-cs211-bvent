package cs211.project.controls;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

import javafx.geometry.HPos;

import javafx.scene.text.Text;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.GridPane;

public final class FXPasswordField extends FXTextField {
    private final Text EYE = GlyphsDude.createIcon(FontAwesomeIcon.EYE);
    private final Text EYE_SLASH = GlyphsDude.createIcon(FontAwesomeIcon.EYE_SLASH);

    private boolean showed = false;
    private final PasswordField passwordField = new PasswordField();

    {
        getStyleClass().add("fx-password-field");

        GridPane.setHalignment(EYE, HPos.CENTER);
        GridPane.setHalignment(EYE_SLASH, HPos.CENTER);

        FXTextField.sync(textField, passwordField);

        passwordField.focusedProperty().addListener(textFieldFocusPropListener);
        passwordField.textProperty().addListener(textFieldTextPropListener);

        EYE.setOnMouseClicked(mouseEvent -> hide());
        EYE_SLASH.setOnMouseClicked(mouseEvent -> show());
    }

    public FXPasswordField() {
        this("");
    }

    public FXPasswordField(String label) {
        this(label, false);
    }

    public FXPasswordField(String label, boolean showed) {
        super(label);
        setShowed(showed);
    }

    public void show() {
        setShowed(true);
    }

    public void hide() {
        setShowed(false);
    }

    @Override
    public void requestFocus() {
        if (showed) textField.requestFocus();
        else passwordField.requestFocus();
    }

    private void setShowed(boolean showed) {
        this.showed = showed;

        textFieldGrid.getChildren().clear();
        if (showed) {
            textFieldGrid.add(textField, 0, 0);
            textFieldGrid.add(EYE, 1, 0);
        } else {
            textFieldGrid.add(passwordField, 0, 0);
            textFieldGrid.add(EYE_SLASH, 1, 0);
        }
    }

    public boolean isShowed() {
        return showed;
    }

    public PasswordField getPasswordField() {
        return passwordField;
    }
}
