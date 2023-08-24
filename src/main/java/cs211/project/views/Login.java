package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.views.control.FXButton;
import cs211.project.views.control.FXPasswordField;
import cs211.project.views.control.FXTextField;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


public class Login extends FXView {

    @Override
    public void initialize() {
        root = new HBox();
        root.setId("login");

        //Box
        VBox leftBar = new VBox();
        leftBar.setId("leftBar");
        leftBar.setSpacing(20);

        VBox textFieldBar = new VBox();
        textFieldBar.setId("textFieldBar");
        textFieldBar.setSpacing(5);

        HBox checkBoxBar = new HBox();
        checkBoxBar.setId("checkBoxBar");

        HBox signUpBar = new HBox();
        signUpBar.setId("signUpBar");
        signUpBar.setSpacing(10);



        //Label
        Label welcomeText = new Label("Welcome");
        welcomeText.setId("welcomeText");

        Label announceText = new Label("Please enter your information.");
        announceText.setId("announceText");

        Label signUpText = new Label("Not a member?");
        signUpText.setId("signUpText");

        Label agreeText = new Label("I agree.");
        agreeText.setId("agreeText");

        Label webName = new Label("BVent");
        webName.setId("webName");


        //TextField
        FXTextField usernameTextField = new FXTextField("Username");
        usernameTextField.setInputPrompt("username");
        usernameTextField.getRoot().setId("usernameTextField");

        FXPasswordField passwordTextField = new FXPasswordField("password");
        passwordTextField.getRoot().setId("passwordTextField");

        //checkBox
        CheckBox checkBox = new CheckBox();



        //Button
        Button signInButton = new Button("Sign in");
        signInButton.setId("signInButton");

        Button signUpButton = new Button("Create an account.");
        signUpButton.setId("signUpButton");

        //add to textFieldBar
        textFieldBar.getChildren().add(usernameTextField.getRoot());
        textFieldBar.getChildren().add(passwordTextField.getRoot());

        //add to checkBoxBar
        checkBoxBar.getChildren().add(checkBox);
        checkBoxBar.getChildren().add(agreeText);


        //add to signUpBar
        signUpBar.getChildren().add(signUpText);
        signUpBar.getChildren().add(signUpButton);

        //add to leftBar
        leftBar.getChildren().add(webName);
        leftBar.getChildren().add(welcomeText);
        leftBar.getChildren().add(announceText);
        leftBar.getChildren().add(textFieldBar);
        leftBar.getChildren().add(checkBoxBar);
        leftBar.getChildren().add(signInButton);
        leftBar.getChildren().add(signUpBar);

        //add to root


        root.getChildren().add(leftBar);

    }
}
