package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.views.control.FXPasswordField;
import cs211.project.views.control.FXTextField;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Register extends FXView {
    @Override
    public void initialize() {
        root = new HBox();

        //Box
        VBox leftBar = new VBox();
        leftBar.setId("leftBar");

        HBox nameBar = new HBox();
        nameBar.setId("nameBar");
        nameBar.setSpacing(10);

        VBox textFieldBar = new VBox();
        textFieldBar.setId("textFieldBar");
        textFieldBar.setSpacing(20);


        //Label

        Label registerText = new Label("Register");
        registerText.setId("registerText");

        Label announceText = new Label("Please enter your information.");
        announceText.setId("announceText");

        //textField

        FXTextField firstNameTextField = new FXTextField("First name");
        firstNameTextField.setInputPrompt("First name");
        firstNameTextField.getRoot().setId("firstNameTextField");


        FXTextField lastNameTextField = new FXTextField("Last name");
        lastNameTextField.setInputPrompt("Last name");
        lastNameTextField.getRoot().setId("lastNameTextField");

        FXTextField usernameTextField = new FXTextField("Username");
        usernameTextField.setInputPrompt("Username");
        usernameTextField.getRoot().setId("usernameTextField");

        FXPasswordField passwordField = new FXPasswordField("password");
        passwordField.getRoot().setId("passwordField");

        FXPasswordField passwordConfirmField = new FXPasswordField("Confirm password");
        passwordConfirmField.getRoot().setId("passwordConfirmField");


        //Button

        Button registerButton = new Button("Register");
        registerButton.setId("registerButton");

        //add to nameBar

        nameBar.getChildren().add(firstNameTextField.getRoot());
        nameBar.getChildren().add(lastNameTextField.getRoot());

        //add to textFieldBar

        textFieldBar.getChildren().add(registerText);
        textFieldBar.getChildren().add(announceText);
        textFieldBar.getChildren().add(nameBar);
        textFieldBar.getChildren().add(usernameTextField.getRoot());
        textFieldBar.getChildren().add(passwordField.getRoot());
        textFieldBar.getChildren().add(passwordConfirmField.getRoot());
        textFieldBar.getChildren().add(registerButton);

        //add to leftBar
        leftBar.getChildren().add(textFieldBar);


        root.getChildren().add(leftBar);


    }


}
