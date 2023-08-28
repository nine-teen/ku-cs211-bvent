package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.views.control.FXButton;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import cs211.project.views.control.FXTextField;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.layout.Priority;

public class AccountSetting extends FXView {
    private Label idLabel = new Label();
    @Override
    public void initialize() {
        root = new StackPane();
        root.setId("accountSettings");
        root.setPrefSize(Region.USE_COMPUTED_SIZE, Region.USE_COMPUTED_SIZE);
        root.setPadding(new Insets(30,60,30,60));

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
        main.setId("main");
        main.setPadding(new Insets(20,40,20,40));
        return main;
    }

    private HBox createSaveHBox() {
        HBox saveHbox = new HBox();
        FXButton saveButton = new FXButton("SAVE", FXButton.State.DEFAULT);
        saveHbox.getChildren().add(saveButton.getRoot());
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
        GridPane accountInfoGrid = new GridPane();
        accountInfoGrid.setPrefHeight(110);
        accountInfoGrid.setPrefWidth(860);

        ColumnConstraints colAccountInfo1 = new ColumnConstraints();
        ColumnConstraints colAccountInfo2 = new ColumnConstraints();
        ColumnConstraints colAccountInfo3 = new ColumnConstraints();

        colAccountInfo1.setHgrow(Priority.SOMETIMES);
        colAccountInfo2.setHgrow(Priority.SOMETIMES);
        colAccountInfo3.setHgrow(Priority.SOMETIMES);

        colAccountInfo1.setMinWidth(100);
        colAccountInfo2.setMinWidth(110);
        colAccountInfo3.setMinWidth(110);

        colAccountInfo1.setPrefWidth(340);
        colAccountInfo2.setPrefWidth(110);
        colAccountInfo3.setPrefWidth(400);

        colAccountInfo2.setMaxWidth(110);

        colAccountInfo1.setHalignment(HPos.CENTER);
        colAccountInfo2.setHalignment(HPos.CENTER);
        colAccountInfo3.setHalignment(HPos.CENTER);

        accountInfoGrid.getColumnConstraints().addAll(colAccountInfo1, colAccountInfo2, colAccountInfo3);

        FXTextField displayNameField = new FXTextField("Display Name");
        displayNameField.getRoot().setId("displayNameTextField");

        FXButton editButton = new FXButton("EDIT", FXButton.State.DEFAULT);
        editButton.getRoot().setId("editButton");

        Pane iconPane = new Pane();
        iconPane.setPrefSize(110,110);
        iconPane.setMinSize(Region.USE_PREF_SIZE,Region.USE_PREF_SIZE);
        iconPane.setMaxSize(Region.USE_PREF_SIZE,Region.USE_PREF_SIZE);
        iconPane.setId("icon");

        accountInfoGrid.add(displayNameField.getRoot(), 0, 0);
        GridPane.setValignment(displayNameField.getRoot(), VPos.CENTER);
        accountInfoGrid.add(editButton.getRoot(), 1, 0);
        accountInfoGrid.add(iconPane, 2, 0);

        return accountInfoGrid;
    }

    private GridPane createPersonalGrid() {
        GridPane personalGrid = new GridPane();
        personalGrid.setHgap(20);

        ColumnConstraints personalCol1 = new ColumnConstraints();
        ColumnConstraints personalCol2 = new ColumnConstraints();

        personalCol1.setHgrow(Priority.SOMETIMES);
        personalCol2.setHgrow(Priority.SOMETIMES);

        personalCol1.setMinWidth(100);
        personalCol2.setMinWidth(100);

        personalCol1.setPrefWidth(400);
        personalCol2.setPrefWidth(400);

        personalGrid.getColumnConstraints().addAll(personalCol1, personalCol2);

        FXTextField firstNameField = new FXTextField("First Name","\\w+","Alphabet Only");
        firstNameField.getRoot().getStyleClass().add("textFieldPane");
        FXTextField lastNameField = new FXTextField("Last Name","\\w+","Alphabet Only");
        lastNameField.getRoot().getStyleClass().add("textFieldPane");
        FXTextField ageField = new FXTextField("Age","0\\d{2}","Number Only");
        ageField.getRoot().getStyleClass().add("textFieldPane");
        FXTextField phoneNumberField = new FXTextField("Phone Number","0\\d{9}","Number Only");
        phoneNumberField.getRoot().getStyleClass().add("textFieldPane");

        personalGrid.add(firstNameField.getRoot(), 0, 0);
        personalGrid.add(lastNameField.getRoot(), 1, 0);
        personalGrid.add(ageField.getRoot(), 0, 1);
        personalGrid.add(phoneNumberField.getRoot(), 1, 1);

        return personalGrid;
    }

    private Label createPersonalDetailsLabel() {
        Label personalDetailsLabel = new Label("Personal Details");
        personalDetailsLabel.setId("personalDetailsLabel");
        personalDetailsLabel.setPadding(new Insets(30, 0, 20, 0));
        return personalDetailsLabel;
    }
    private VBox createLabelsAndDescription() {
        VBox vboxLabelGroup = new VBox();
        vboxLabelGroup.setPadding(new Insets(0,0,20,0));
        vboxLabelGroup.setSpacing(20);

        HBox idHbox = new HBox();
        Label idShow = new Label("ID: ");
        idShow.getStyleClass().add("idLabel");
        idLabel.getStyleClass().add("idLabel");
        idHbox.getChildren().addAll(idShow, idLabel);

        Label accountSettingsLabel = new Label("Account Settings");
        accountSettingsLabel.setId("accountSettingsLabel");

        Label discriptionLabel = new Label("Manage your account’s details.");
        discriptionLabel.setId("descriptionLabel");

        Label accountInformationLabel = new Label("Account Information");
        accountInformationLabel.setId("accountInformationLabel");

        vboxLabelGroup.getChildren().addAll(
                accountSettingsLabel,
                discriptionLabel,
                accountInformationLabel,
                idHbox
        );

        return vboxLabelGroup;
    }
}
