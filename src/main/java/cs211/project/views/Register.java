package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.views.control.FXButton;
import cs211.project.views.control.FXPasswordField;
import cs211.project.views.control.FXTextField;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class Register extends FXView {
    @Override
    public void initialize() {
        root = new HBox();
        root.setId("register");

        //Box
        VBox leftBar = new VBox();
        leftBar.setId("leftBar");

        HBox nameBar = new HBox();
        nameBar.setId("nameBar");
        nameBar.setSpacing(10);

        VBox textFieldBar = new VBox();
        textFieldBar.setId("textFieldBar");
        textFieldBar.setSpacing(20);

        VBox logoBox = new VBox();
        logoBox.setId("logoBox");

        //Label

        Label registerText = new Label("Register");
        registerText.setId("registerText");

        Label announceText = new Label("Please enter your information.");
        announceText.setId("announceText");

        Label logoText = new Label("BVent");
        logoText.setId("logoText");

        Text logo = GlyphsDude.createIcon(FontAwesomeIcon.BOOK,"10em");
        logo.setId("logoIcon");

        //textField

        FXTextField firstNameTextField = new FXTextField("First name");
        firstNameTextField.getRoot().setId("firstNameTextField");


        FXTextField lastNameTextField = new FXTextField("Last name");
        lastNameTextField.getRoot().setId("lastNameTextField");

        FXTextField usernameTextField = new FXTextField("Username");
        usernameTextField.getRoot().setId("usernameTextField");

        FXPasswordField passwordField = new FXPasswordField("password");
        passwordField.getRoot().setId("passwordField");

        FXPasswordField passwordConfirmField = new FXPasswordField("Confirm password");
        passwordConfirmField.getRoot().setId("passwordConfirmField");


        //Button

        FXButton registerButton = new FXButton("Register", FXButton.State.DEFAULT);
        registerButton.getRoot().setId("registerButton");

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
        textFieldBar.getChildren().add(registerButton.getRoot());

        //add to leftBar
        leftBar.getChildren().add(textFieldBar);

        //add to logoBox
        logoBox.getChildren().add(logo);
        logoBox.getChildren().add(logoText);



        root.getChildren().add(leftBar);
        root.getChildren().add(logoBox);



    }


}
