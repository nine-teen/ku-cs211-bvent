package cs211.project.controllers;

import com.opencsv.bean.HeaderColumnNameMappingStrategy;
import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.services.FXComponentRouter;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class AccountSettingController extends FXController {
    private Label idLabel;
    private FXButton saveButton;
    private FXButton deleteButton;
    private FXTextField displayNameField;
    private FXTextField firstNameField;
    private FXTextField lastNameField;
    private FXTextField ageField;
    private FXTextField phoneNumberField;
    @Override
    public void initialize() {
        super.initialize();
        idLabel = (Label) getRoot().lookup("#idLabel");
        idLabel.setText("Test");
        displayNameField = (FXTextField) getRoot().lookup("#displayNameField");
        firstNameField = (FXTextField) getRoot().lookup("#firstNameField");
        lastNameField = (FXTextField) getRoot().lookup("#lastNameField");
        ageField = (FXTextField) getRoot().lookup("#ageField");
        phoneNumberField = (FXTextField) getRoot().lookup("#phoneNumberField");
        saveButton = (FXButton) getRoot().lookup("#saveButton");
        deleteButton = (FXButton) getRoot().lookup("#deleteButton");
        setPrompt();
        
        saveButton.setOnAction(e ->{
        
        
        
        });
        
        deleteButton.setOnAction(e ->{
            VBox waringPane = new VBox(20);
            waringPane.setId("warningPane");
            waringPane.getProperties().put("completed", true);
            Label label = new Label("Are you sure you want to delete your account?");
            waringPane.getChildren().add(label);
            
            HBox hBox = new HBox(20);
            hBox.setId("barButton");
            waringPane.getChildren().add(hBox);
            FXButton yesButton = new FXButton("Yes");
            hBox.getChildren().add(yesButton);
            FXButton noButton = new FXButton("No", Status.DANGER);
            hBox.getChildren().add(noButton);
            
            
            yesButton.setOnAction(event -> {
            
            });
            
            
            noButton.setOnAction(event -> {
            
            
            });
            
            
            
            
            
            
            
            
            FXComponentRouter.push(waringPane);
            
        });
        
    }
    
    private void setPrompt(){
        displayNameField.setText("gbb19f");
        firstNameField.setText("Thanachote");
        lastNameField.setText("Ngamkana");
        ageField.setText("21");
        phoneNumberField.setText("0824215356");
    }
}
