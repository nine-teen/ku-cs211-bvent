package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.views.control.FXButton;
import cs211.project.views.control.FXPasswordField;
import cs211.project.views.control.FXTextField;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;


public class Login extends FXView {

    @Override
    public void initialize() {
        root = new HBox();
        root.setId("login");

        //Box

        VBox leftBar = new VBox();
        leftBar.setId("leftBar");

        VBox logoBox = new VBox();
        logoBox.setId("logoBox");



        VBox textFieldBar = new VBox();
        textFieldBar.setId("textFieldBar");

        HBox checkBar = new HBox();
        checkBar.setId("checkBar");

        HBox signUpBar = new HBox();
        signUpBar.setId("signUpBar");

        //textField

        FXTextField usernameField = new FXTextField("Username");
        usernameField.getRoot().setId("usernameField");

        FXPasswordField passwordField = new FXPasswordField("Password");
        passwordField.getRoot().setId("passwordField");


        //label

        Label appName = new Label("BVent");
        appName.setId("appName");

        Label signInText = new Label("SIGN IN");
        signInText.setId("signInText");

        Label welcomeText = new Label("Welcome");
        welcomeText.setId("welcomeText");

        Label agreeText = new Label("I agree.");
        agreeText.setId("agreeText");

        Label signUpText = new Label("Don't have an account?");
        signUpText.setId("signUpText");

        Label logoText = new Label("BVent");
        logoText.setId("logoText");

        Text logo = GlyphsDude.createIcon(FontAwesomeIcon.BOOK,"10em");
        logo.setId("logoIcon");

        Label signUp = new Label("Sign up");
        signUp.setId("signUp");

        //Button
        FXButton signInButton = new FXButton("Sign in", FXButton.State.DEFAULT);
        signInButton.getRoot().setId("signInButton");

        FXButton signUpButton = new FXButton("Sign up", FXButton.State.DEFAULT);
        signUpButton.getRoot().setId("signUpButton");

        //checkBox

        CheckBox checkBox = new CheckBox();
        checkBox.setId("checkBox");


        textFieldBar.getChildren().add(usernameField.getRoot());
        textFieldBar.getChildren().add(passwordField.getRoot());

        checkBar.getChildren().add(checkBox);
        checkBar.getChildren().add(agreeText);

        signUpBar.getChildren().add(signUpText);
        signUpBar.getChildren().add(signUp);

        logoBox.getChildren().add(logo);
        logoBox.getChildren().add(logoText);


        leftBar.getChildren().add(appName);
        leftBar.getChildren().add(welcomeText);
        leftBar.getChildren().add(signInText);
        leftBar.getChildren().add(textFieldBar);
        leftBar.getChildren().add(checkBar);
        leftBar.getChildren().add(signInButton.getRoot());
        leftBar.getChildren().add(signUpBar);

        root.getChildren().add(leftBar);
        root.getChildren().add(logoBox);

    }
}
