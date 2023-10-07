package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXPasswordField;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.models.User;
import cs211.project.models.collection.UserCollection;
import cs211.project.services.FXComponentRouter;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class RegisterController extends FXController {

    @Override
    public void initialize() {
        super.initialize();
        FXTextField firstNameTextField = (FXTextField) getRoot().lookup("#firstNameTextField");
        firstNameTextField.setRegex("[a-zA-Z]+","Please fill only characters.");
        FXTextField lastNameTextField = (FXTextField) getRoot().lookup("#lastNameTextField");
        lastNameTextField.setRegex("[a-zA-Z]+","Please fill only characters.");
        FXTextField usernameTextField = (FXTextField) getRoot().lookup("#usernameTextField");
        usernameTextField.setRegex("[a-zA-Z0-9]+","Not allow special characters.");
        FXTextField passwordField = (FXPasswordField) getRoot().lookup("#passwordField");
        FXTextField passwordConfirmField = (FXPasswordField) getRoot().lookup("#passwordConfirmField");
        passwordField.getTextField().textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observableValue, String string, String t1) {
                passwordConfirmField.setRegex(passwordField.getTextField().getText(),"Confirm Password Not Match.");
            }
        });
        FXButton registerButton = (FXButton)getRoot().lookup("#registerButton");

        UserCollection userCollection = new UserCollection();
        userCollection.add(new User("somchai","chaichan","somchai123","1234"));
        userCollection.add(new User("somsri","smornsri","somsri123","1234"));

        registerButton.setOnMouseClicked(mouseEvent -> {
            if(firstNameTextField.getTextField().getText().isEmpty() || lastNameTextField.getTextField().getText().isEmpty() || usernameTextField.getTextField().getText().isEmpty() || passwordField.getTextField().getText().isEmpty() || passwordField.getTextField().getText().isEmpty()){
                VBox warningRegis = new VBox();
                warningRegis.setId("warningRegis");
                warningRegis.getProperties().put("completed", true);
                Label warningLabel = new Label("Please fill out the information completely.");
                warningRegis.getChildren().add(warningLabel);

                FXComponentRouter.push(warningRegis);
            }else{
                if(firstNameTextField.getStatus() == Status.DANGER || lastNameTextField.getStatus() == Status.DANGER || usernameTextField.getStatus() == Status.DANGER || passwordField.getStatus() == Status.DANGER || passwordConfirmField.getStatus() == Status.DANGER){
                    registerButton.setStatus(Status.DANGER);

                }else{
                    if(userCollection.find(usernameTextField.getTextField().getText()) == null){
                        userCollection.add(new User(firstNameTextField.getTextField().getText(),lastNameTextField.getTextField().getText(),usernameTextField.getTextField().getText(),passwordField.getTextField().getText()));
                        FXComponentRouter.set("login", FXComponentRouter.Layout.CENTER);
                    }else{
                        VBox warningRegis2 = new VBox();
                        warningRegis2.setId("warningRegis2");
                        warningRegis2.getProperties().put("completed", true);
                        Label warningLabel2 = new Label("This username is already used.");
                        warningRegis2.getChildren().add(warningLabel2);

                        FXComponentRouter.push(warningRegis2);
                    }

                }


            }

        });


    }


}
