package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXPasswordField;
import cs211.project.controls.FXTextField;
import cs211.project.models.User;
import cs211.project.models.collection.UserCollection;
import cs211.project.services.FXComponentRouter;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class LoginController extends FXController {
    @Override
    public void initialize() {
        super.initialize();

        FXTextField usernameField = (FXTextField) getRoot().lookup("#usernameField");
        FXPasswordField passwordField = (FXPasswordField) getRoot().lookup("#passwordField");

        FXButton signInButton = (FXButton) getRoot().lookup("#signInButton");
        Label signUpButton = (Label) getRoot().lookup("#signUp");

        UserCollection users = new UserCollection();

        users.add(new User("somchai","chaichan","somchai123","1234"));
        users.add(new User("somsri","smornsri","somsri123","1234"));

        signInButton.setOnMouseClicked(mouseEvent -> {
            if(users.login(usernameField.getTextField().getText(),passwordField.getTextField().getText()) == null){
                VBox warningLogin = new VBox();
                warningLogin.setId("warningLogin");
                warningLogin.getProperties().put("completed", true);
                Label warningLabel = new Label("Invalid username or password.");
                warningLogin.getChildren().add(warningLabel);

                FXComponentRouter.push(warningLogin);
            }
        });

        signUpButton.setOnMouseClicked(mouseEvent -> {
            FXComponentRouter.set("register", FXComponentRouter.Layout.CENTER);
        });



    }
}
