package cs211.project.views;
import cs211.project.component.FXView;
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

        Label currentPasswordLabel = new Label("Current Password");
        currentPasswordLabel.getStyleClass().add("passwordLabel");
        currentPasswordLabel.setPadding(new Insets(30, 0, 0, 0));

        GridPane currentPasswordGrid = createPasswordGrid("Current Password");

        Label newPasswordLabel = new Label("New Password");
        newPasswordLabel.getStyleClass().add("passwordLabel");

        GridPane newPasswordGrid = createPasswordGrid("New Password");

        VBox passwordRulesVBox = createPasswordRulesVBox();

        GridPane retypePasswordGrid = createPasswordGrid("Retype Password");

        mainVBox.getChildren().addAll(
                titleLabel,
                currentPasswordLabel,
                currentPasswordGrid,
                newPasswordLabel,
                newPasswordGrid,
                passwordRulesVBox,
                retypePasswordGrid
        );

        getRoot().getChildren().add(mainVBox);
    }

    private GridPane createPasswordGrid(String labelText) {
        GridPane passwordGrid = new GridPane();
        passwordGrid.setHgap(20);
        passwordGrid.setVgap(20);

        ColumnConstraints password1ColConstraints = new ColumnConstraints(); 
        ColumnConstraints password2ColConstraints = new ColumnConstraints(); 

        password1ColConstraints.setHgrow(Priority.SOMETIMES);
        password2ColConstraints.setHgrow(Priority.SOMETIMES);

        password1ColConstraints.setMinWidth(100);
        password2ColConstraints.setMinWidth(100);

        password1ColConstraints.setPrefWidth(420);
        password2ColConstraints.setPrefWidth(420);

        password1ColConstraints.setHalignment(HPos.CENTER);
        password1ColConstraints.setHalignment(HPos.CENTER);

        passwordGrid.getColumnConstraints().addAll(
                password1ColConstraints,
                password2ColConstraints
        );

        FXPasswordField passwordField = new FXPasswordField(labelText);
        passwordField.getStyleClass().add("textFieldPane");
        passwordGrid.add(passwordField, 0, 0);

        return passwordGrid;
    }

    private VBox createPasswordRulesVBox() {
        VBox passwordRulesVBox = new VBox();
        passwordRulesVBox.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        passwordRulesVBox.setId("passwordRulesVBox");
        passwordRulesVBox.setPadding(new Insets(10));
        passwordRulesVBox.setSpacing(10);

        Label[] rulesLabels = new Label[] {
            new Label("- Avoid using any of your last 5 passwords"),
            new Label("- Use 7+ characters"),
            new Label("- Use at least 1 letter"),
            new Label("- Use at least 1 number"),
            new Label("- No spaces")
        };

        for (Label label : rulesLabels) {
            label.getStyleClass().add("passwordRulesLabel");
            passwordRulesVBox.getChildren().add(label);
        }

        return passwordRulesVBox;
    }
}
