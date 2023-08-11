package cs211.project.views.control;

import cs211.project.component.FXView;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class FXPasswordField extends FXView {

    private final Label labelHide = new Label("Password");
    private final Label labelShow = new Label("Password");
    private final VBox passwordBar = new VBox();
    private final PasswordField passwordField = new PasswordField();
    private final TextField passwordFieldShow = new TextField();
    private final VBox passwordBarHide = new VBox();
    private final VBox passwordBarShow = new VBox();
    private final HBox inTextFieldBarHidePass = new HBox();
    private final HBox inTextFieldBarShowPass = new HBox();
    private final Button showPassButton = new Button("S");
    private final Button hidePassButton = new Button("H");

    public FXPasswordField(String inputPrompt){

        passwordFieldShow.setPromptText(inputPrompt);
        passwordField.setPromptText(inputPrompt);

        //passwordBarHide

        passwordBarHide.getChildren().add(labelHide);
        passwordBarHide.getChildren().add(inTextFieldBarHidePass);
        inTextFieldBarHidePass.getChildren().add(passwordField);
        inTextFieldBarHidePass.getChildren().add(showPassButton);

        //passwordBarShow
        passwordBarShow.getChildren().add(labelShow);
        passwordBarShow.getChildren().add(inTextFieldBarShowPass);
        inTextFieldBarShowPass.getChildren().add(passwordFieldShow);
        inTextFieldBarShowPass.getChildren().add(hidePassButton);

        //passwordBar
        passwordBar.getChildren().add(passwordBarHide);
        passwordBar.getStyleClass().add("password-bar");

        //root
        root.getChildren().add(passwordBar);
        root.getStyleClass().add("fx-password-field");

        //setShowPassHidePass
        showPassButton.setOnMousePressed((MouseEvent evt)->{
            String passTemp = passwordField.getText();
            passwordFieldShow.setText(passTemp);
            passwordBar.getChildren().remove(passwordBarHide);
            passwordBar.getChildren().add(passwordBarShow);
        });

        hidePassButton.setOnMousePressed((MouseEvent evt)->{
            String passTemp = passwordFieldShow.getText();
            passwordBar.getChildren().remove(passwordBarShow);
            passwordBar.getChildren().add(passwordBarHide);
            passwordFieldShow.setText(passTemp);

        });

    }

}
