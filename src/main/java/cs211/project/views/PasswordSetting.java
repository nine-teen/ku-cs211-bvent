package cs211.project.views;
import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXPasswordField;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class PasswordSetting extends FXView {

    @Override
    public void initialize() {
        super.initialize();
        setRoot(new StackPane());
        getRoot().setId("passwordSetting");
        getRoot().setPrefSize(Region.USE_COMPUTED_SIZE, Region.USE_COMPUTED_SIZE);

        VBox mainVBox = new VBox(30);
        mainVBox.setId("main");
        mainVBox.setPadding(new Insets(30));

        Label titleLabel = new Label("Change Your Password");
        titleLabel.setId("titleLabel");

        GridPane mainGrid = new GridPane();
        mainGrid.setVgap(20);
        
        ColumnConstraints col = new ColumnConstraints();
        col.setPrefWidth(400);
        col.setHalignment(HPos.CENTER);
        
        mainGrid.getColumnConstraints().add(col);
        FXPasswordField currentPassword = new FXPasswordField("Current Password");
        currentPassword.setErrorText("This password is invalid.");
        currentPassword.setId("currentPassword");
        FXPasswordField newPassword = new FXPasswordField("New Password");
        newPassword.setRegex("^(?=.*[0-9])(?=.*[a-zA-Z]).{7,}$","Password must have 7+ characters, at least 1 number, at least 1 letter, and no whitespace");
        newPassword.setId("newPassword");
        FXPasswordField retypePassword = new FXPasswordField("Retype Password");
        retypePassword.setErrorText("You must enter a matching password");
        retypePassword.setId("retypePassword");
        
        

        FXButton saveButton = new FXButton("SAVE CHANGES");
        saveButton.setId("saveButton");
        
        mainGrid.add(currentPassword,0,0);
        mainGrid.add(newPassword,0,1);
        mainGrid.add(retypePassword,0,2);
        mainGrid.add(saveButton,0,3);
        
        mainVBox.getChildren().addAll(
                titleLabel,
                mainGrid,
                saveButton
        );

        getRoot().getChildren().add(mainVBox);
    }

}
