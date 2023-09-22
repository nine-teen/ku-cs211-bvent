package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXPasswordField;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class Register extends FXView {
    @Override
    public void initialize() {
        super.initialize();
        setRoot(new HBox());
        getRoot().setId("register");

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
        firstNameTextField.setId("firstNameTextField");


        FXTextField lastNameTextField = new FXTextField("Last name");
        lastNameTextField.setId("lastNameTextField");

        FXTextField usernameTextField = new FXTextField("Username");
        usernameTextField.setId("usernameTextField");

        FXPasswordField passwordField = new FXPasswordField("password");
        passwordField.setId("passwordField");

        FXPasswordField passwordConfirmField = new FXPasswordField("Confirm password");
        passwordConfirmField.setId("passwordConfirmField");


        //Button

        FXButton registerButton = new FXButton("Register", Status.DEFAULT);
        registerButton.setId("registerButton");

        //add to nameBar

        nameBar.getChildren().add(firstNameTextField);
        nameBar.getChildren().add(lastNameTextField);

        //add to textFieldBar

        textFieldBar.getChildren().add(registerText);
        textFieldBar.getChildren().add(announceText);
        textFieldBar.getChildren().add(nameBar);
        textFieldBar.getChildren().add(usernameTextField);
        textFieldBar.getChildren().add(passwordField);
        textFieldBar.getChildren().add(passwordConfirmField);
        textFieldBar.getChildren().add(registerButton);

        //add to leftBar
        leftBar.getChildren().add(textFieldBar);

        //add to logoBox
        logoBox.getChildren().add(logo);
        logoBox.getChildren().add(logoText);



        getRoot().getChildren().add(leftBar);
        getRoot().getChildren().add(logoBox);



    }


}
