package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXPasswordField;
import cs211.project.controls.Status;

public class PasswordSettingController extends FXController {
    private FXPasswordField currentPassword;
    private FXPasswordField newPassword;
    private FXPasswordField retypePassword;
    
    private FXButton saveButton;
    @Override
    public void initialize() {
        super.initialize();
        
        currentPassword = (FXPasswordField) getRoot().lookup("#currentPassword");
        newPassword = (FXPasswordField) getRoot().lookup("#newPassword");
        retypePassword = (FXPasswordField) getRoot().lookup("#retypePassword");
        saveButton = (FXButton) getRoot().lookup("#saveButton");
        
        saveButton.setOnAction(e ->{
            if(!newPassword.getPasswordField().getText().equals(retypePassword.getPasswordField().getText()))   {
                retypePassword.setStatus(Status.DANGER);
            }else if(!currentPassword.getPasswordField().getText().equals("123asd123") ) {
                currentPassword.setStatus(Status.DANGER);
            }else if(newPassword.getStatus() == Status.SUCCESS){
                currentPassword.setStatus(Status.SUCCESS);
                retypePassword.setStatus(Status.SUCCESS);
            }
        });
        
        
    }
}

