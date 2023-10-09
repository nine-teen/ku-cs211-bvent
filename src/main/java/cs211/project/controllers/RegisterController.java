package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXPasswordField;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.models.User;
import cs211.project.models.collection.UserCollection;
import cs211.project.services.CSVReader;
import cs211.project.services.CSVWriter;
import cs211.project.services.FXComponentRouter;
import cs211.project.services.FXUtils;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class RegisterController extends FXController {

    @Override
    public void initialize() {
        super.initialize();

        try {
            CSVReader<User> userCSVReader = new CSVReader<>(new FileReader(FXUtils.getDefaultDataSourcePath().getUser()));
            userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());

            UserCollection userCollection = new UserCollection();
            userCSVReader.exportAll(User::new, userCollection);

            userCSVReader.close();

            FXTextField firstNameTextField = (FXTextField) getRoot().lookup("#firstNameTextField");
            firstNameTextField.setRegex("[a-zA-Z]+","Please fill only characters.");
            FXTextField lastNameTextField = (FXTextField) getRoot().lookup("#lastNameTextField");
            lastNameTextField.setRegex("[a-zA-Z]+","Please fill only characters.");
            FXTextField usernameTextField = (FXTextField) getRoot().lookup("#usernameTextField");
            usernameTextField.setRegex("[a-zA-Z0-9]+","Not allow special characters.");
            FXTextField passwordField = (FXPasswordField) getRoot().lookup("#passwordField");
            passwordField.setRegex("^(?=.*[0-9])(?=.*[a-zA-Z]).{7,}$","Password must have 7+ characters, at least 1 number, at least 1 letter, and no whitespace");
            FXTextField passwordConfirmField = (FXPasswordField) getRoot().lookup("#passwordConfirmField");

            firstNameTextField.reset();
            lastNameTextField.reset();
            usernameTextField.reset();
            passwordField.reset();
            passwordConfirmField.reset();

            Label backToLogin = (Label) getRoot().lookup("#backToLogin");
            passwordField.getTextField().textProperty().addListener(new ChangeListener<String>() {
                @Override
                public void changed(ObservableValue<? extends String> observableValue, String string, String t1) {
                    passwordConfirmField.setRegex(passwordField.getTextField().getText(),"Confirm Password Not Match.");
                }
            });
            FXButton registerButton = (FXButton)getRoot().lookup("#registerButton");
            registerButton.setStatus(Status.DEFAULT);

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
                            try {
                                CSVWriter<User> userCSVWriter = new CSVWriter<>(new FileWriter(FXUtils.getDefaultDataSourcePath().getUser()));
                                userCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());

                                userCollection.add(new User(firstNameTextField.getTextField().getText(),lastNameTextField.getTextField().getText(),usernameTextField.getTextField().getText(),passwordField.getTextField().getText()));
                                userCSVWriter.writeAll(userCollection);
                                userCSVWriter.close();
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }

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

            backToLogin.setOnMouseClicked(mouseEvent1 -> {
                FXComponentRouter.set("login", FXComponentRouter.Layout.CENTER);
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }


}
