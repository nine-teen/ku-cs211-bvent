package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXPasswordField;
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

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class PasswordSettingController extends FXController {
    private FXPasswordField currentPassword;
    private FXPasswordField newPassword;
    private FXPasswordField retypePassword;

    @Override
    public void initialize() {
        super.initialize();
        
        currentPassword = (FXPasswordField) getRoot().lookup("#currentPassword");
        newPassword = (FXPasswordField) getRoot().lookup("#newPassword");
        retypePassword = (FXPasswordField) getRoot().lookup("#retypePassword");
        FXButton saveButton = (FXButton) getRoot().lookup("#saveButton");

        newPassword.getTextField().textProperty().addListener(((observableValue, s, t1) -> retypePassword.setRegex(t1, "Confirm Password Not Match.")));
        
        saveButton.setOnAction(e ->{
            CSVReader<User> userCSVReader;
            try {
                userCSVReader = new CSVReader<>(new FileReader(FXUtils.getDefaultDataSourcePath().getUser()));
                userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
                UserCollection userCollection = new UserCollection();
                userCSVReader.exportAll(User::new, userCollection);
                userCSVReader.close();

                User user = userCollection.find(BVent.getProperty().getUsername());

                if (user != null && user.verify(currentPassword.getTextField().getText())) {
                    if (currentPassword.getStatus() == Status.SUCCESS && newPassword.getStatus() == Status.SUCCESS && retypePassword.getStatus() == Status.SUCCESS) {
                        user.setPassword(newPassword.getTextField().getText());
                        CSVWriter<User> userCSVWriter = new CSVWriter<>(new FileWriter(FXUtils.getDefaultDataSourcePath().getUser()));
                        userCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
                        userCSVWriter.writeAll(userCollection);
                        userCSVWriter.close();

                        FXComponentRouter.set("event", FXComponentRouter.Layout.CENTER);
                    }
                } else {
                    currentPassword.setStatus(Status.DANGER);
                }
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        
        
    }
}

