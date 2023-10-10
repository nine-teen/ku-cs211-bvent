package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXPasswordField;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.cs211661project.BVent;
import cs211.project.models.User;
import cs211.project.models.collection.UserCollection;
import cs211.project.services.CSVReader;
import cs211.project.services.CSVWriter;
import cs211.project.services.FXComponentRouter;
import cs211.project.services.FXUtils;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoginController extends FXController {
    @Override
    public void initialize() {
        super.initialize();

        try {
            CSVReader<User> userCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUser());
            userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());

            FXTextField usernameField = (FXTextField) getRoot().lookup("#usernameField");
            FXPasswordField passwordField = (FXPasswordField) getRoot().lookup("#passwordField");
            usernameField.reset();
            passwordField.reset();

            FXButton signInButton = (FXButton) getRoot().lookup("#signInButton");
            signInButton.setStatus(Status.DEFAULT);
            Label signUpButton = (Label) getRoot().lookup("#signUp");

            UserCollection users = new UserCollection();
            userCSVReader.exportAll(User::new, users);

            signInButton.setOnMouseClicked(mouseEvent -> {
                User user = users.login(usernameField.getTextField().getText(),passwordField.getTextField().getText());
                if(user == null){
                    VBox warningLogin = new VBox();
                    warningLogin.setId("warningLogin");
                    warningLogin.getProperties().put("completed", true);
                    Label warningLabel = new Label("Invalid username or password.");
                    warningLogin.getChildren().add(warningLabel);

                    FXComponentRouter.push(warningLogin);
                } else {
                    BVent.getProperty().setUsername(user.getUsername());
                    user.setLastLogon(LocalDateTime.now());
                    try {
                        CSVWriter<User> userCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUser());
                        userCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
                        userCSVWriter.writeAll(users);
                        userCSVWriter.close();
                        FXComponentRouter.set("sideNavMenu", FXComponentRouter.Layout.LEFT);
                        FXComponentRouter.set("event", FXComponentRouter.Layout.CENTER);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            });

            signUpButton.setOnMouseClicked(mouseEvent -> {
                FXComponentRouter.set("register", FXComponentRouter.Layout.CENTER);
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
