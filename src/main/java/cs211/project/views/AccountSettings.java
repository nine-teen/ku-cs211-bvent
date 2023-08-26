package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.views.control.FXButton;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import cs211.project.views.control.FXTextField;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.util.Duration;

import java.util.regex.Pattern;

public class AccountSettings extends FXView {
    private Label idLabel = new Label();
    @Override
    public void initialize() {
        root = new StackPane();
        root.setPrefSize(Region.USE_COMPUTED_SIZE, Region.USE_COMPUTED_SIZE);

        idLabel.setId("idLabel");
        idLabel.setText("Test");

        VBox main = createMainVBox();
        GridPane accountInfoGrid = createAccountInfoGrid();
        GridPane personalGrid = createPersonalGrid();
        HBox saveHbox = createSaveHBox();
        HBox accoutDeleteHbox = createAccountDeleteHBox();

        main.getChildren().addAll(
                createLabelsAndDescription(),
                accountInfoGrid,
                createPersonalDetailsLabel(),
                personalGrid,
                saveHbox,
                accoutDeleteHbox
        );

        root.getChildren().add(main);
    }

    private VBox createMainVBox() {
        VBox main = new VBox();
        main.setPadding(new Insets(30));
        main.setStyle("-fx-background-color: #393e46;");
        return main;
    }

    private HBox createSaveHBox() {
        HBox saveHbox = new HBox();
        FXButton saveButton = new FXButton("SAVE", FXButton.State.DEFAULT);
        saveHbox.getChildren().add(saveButton.getRoot());
        saveHbox.setPadding(new Insets(20, 0, 0, 0));
        return saveHbox;
    }

    private HBox createAccountDeleteHBox() {
        HBox accoutDeleteHbox = new HBox();
        FXButton accoutDeleteButton = new FXButton("ACCOUNT DELETE", FXButton.State.DANGER);
        accoutDeleteHbox.getChildren().add(accoutDeleteButton.getRoot());
        accoutDeleteHbox.setPadding(new Insets(10, 0, 0, 0));
        accoutDeleteHbox.setAlignment(Pos.TOP_RIGHT);
        return accoutDeleteHbox;
    }

    private GridPane createAccountInfoGrid() {
        Pattern pattern = Pattern.compile(".*");

        GridPane accountInfoGrid = new GridPane();
        accountInfoGrid.setGridLinesVisible(true);
        accountInfoGrid.setHgap(20);
        accountInfoGrid.setPrefHeight(110);
        accountInfoGrid.setPrefWidth(860);

        ColumnConstraints colAccountInfo1 = new ColumnConstraints();
        ColumnConstraints colAccountInfo2 = new ColumnConstraints();
        ColumnConstraints colAccountInfo3 = new ColumnConstraints();

        colAccountInfo1.setHgrow(javafx.scene.layout.Priority.SOMETIMES);
        colAccountInfo2.setHgrow(javafx.scene.layout.Priority.SOMETIMES);
        colAccountInfo3.setHgrow(javafx.scene.layout.Priority.SOMETIMES);

        colAccountInfo1.setMinWidth(50);
        colAccountInfo2.setMinWidth(50);
        colAccountInfo3.setMinWidth(50);

        colAccountInfo1.setPrefWidth(340);
        colAccountInfo2.setPrefWidth(100);
        colAccountInfo3.setPrefWidth(400);

        accountInfoGrid.getColumnConstraints().addAll(colAccountInfo1, colAccountInfo2, colAccountInfo3);


        FXTextField displayNameField = new FXTextField("Display Name");


        FXButton editButton = new FXButton("EDIT", FXButton.State.DEFAULT);
        Pane iconPane = new Pane();

        accountInfoGrid.add(displayNameField.getRoot(), 0, 0);
        accountInfoGrid.add(editButton.getRoot(), 1, 0);
        accountInfoGrid.add(iconPane, 2, 0);

        return accountInfoGrid;
    }

    private GridPane createPersonalGrid() {
        GridPane personalGrid = new GridPane();
        personalGrid.setGridLinesVisible(true);
        personalGrid.setHgap(20);
        personalGrid.setVgap(20);
        personalGrid.setPrefSize(860, 120);

        ColumnConstraints personalCol1 = new ColumnConstraints();
        ColumnConstraints personalCol2 = new ColumnConstraints();

        personalCol1.setHgrow(javafx.scene.layout.Priority.SOMETIMES);
        personalCol2.setHgrow(javafx.scene.layout.Priority.SOMETIMES);

        personalCol1.setMinWidth(50);
        personalCol2.setMinWidth(50);

        personalCol1.setPrefWidth(400);
        personalCol2.setPrefWidth(400);

        personalGrid.getColumnConstraints().addAll(personalCol1, personalCol2);

        FXTextField firstNameField = new FXTextField("First Name");
        FXTextField lastNameField = new FXTextField("Last Name");
        FXTextField ageField = new FXTextField("Age");
        FXTextField phoneNumberField = new FXTextField("Phone Number");

        personalGrid.add(firstNameField.getRoot(), 0, 0);
        personalGrid.add(lastNameField.getRoot(), 1, 0);
        personalGrid.add(ageField.getRoot(), 0, 1);
        personalGrid.add(phoneNumberField.getRoot(), 1, 1);

        return personalGrid;
    }

    private Label createPersonalDetailsLabel() {
        Label personalDetailsLabel = new Label("Personal Details");
        personalDetailsLabel.setTextFill(javafx.scene.paint.Color.WHITE);
        personalDetailsLabel.setPadding(new Insets(30, 0, 20, 0));
        return personalDetailsLabel;
    }
    private VBox createLabelsAndDescription() {
        VBox vboxLabelGroup = new VBox();
        vboxLabelGroup.setPadding(new Insets(0,0,30,0));
        vboxLabelGroup.setSpacing(30);

        HBox idHbox = new HBox();
        Label idShow = new Label("ID: ");
        idHbox.getChildren().addAll(idShow, idLabel);

        Label accountSettingsLabel = new Label("Account Settings");
        accountSettingsLabel.setTextFill(javafx.scene.paint.Color.WHITE);

        Label discriptionLabel = new Label("Manage your account’s details.");
        discriptionLabel.setTextFill(javafx.scene.paint.Color.WHITE);

        Label accountInformationLabel = new Label("Account Information");
        accountInformationLabel.setTextFill(javafx.scene.paint.Color.WHITE);

        vboxLabelGroup.getChildren().addAll(
                accountSettingsLabel,
                discriptionLabel,
                accountInformationLabel,
                idHbox
        );

        return vboxLabelGroup;
    }
}
