package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import cs211.project.controls.Status;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import cs211.project.controls.FXTextField;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.layout.Priority;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

public class AccountSetting extends FXView {
    private Label idLabel = new Label();
    @Override
    public void initialize() {
        super.initialize();
        setRoot(new StackPane());
        getRoot().setId("accountSettings");
        getRoot().setPrefSize(Region.USE_COMPUTED_SIZE, Region.USE_COMPUTED_SIZE);
        getRoot().setPadding(new Insets(30,60,30,60));

        idLabel.setId("idLabel");

        VBox main = createMainVBox();
        GridPane accountInfoGrid = createAccountInfoGrid();
        GridPane personalGrid = createPersonalGrid();
        HBox saveHbox = createSaveHBox();
        VBox.setMargin(saveHbox,new Insets(10,0,0,0));
        HBox accoutDeleteHbox = createAccountDeleteHBox();

        main.getChildren().addAll(
                createLabelsAndDescription(),
                accountInfoGrid,
                createPersonalDetailsLabel(),
                personalGrid,
                saveHbox,
                accoutDeleteHbox
        );

        getRoot().getChildren().add(main);
    }

    private VBox createMainVBox() {
        VBox main = new VBox();
        main.setId("main");
        main.setPadding(new Insets(20,40,20,40));
        return main;
    }

    private HBox createSaveHBox() {
        HBox saveHbox = new HBox();
        FXButton saveButton = new FXButton("SAVE");
        saveButton.setId("saveButton");
        saveHbox.getChildren().add(saveButton);
        return saveHbox;
    }

    private HBox createAccountDeleteHBox() {
        HBox accoutDeleteHbox = new HBox();
        FXButton accoutDeleteButton = new FXButton("ACCOUNT DELETE", Status.DANGER);
        accoutDeleteButton.setId("deleteButton");
        accoutDeleteHbox.getChildren().add(accoutDeleteButton);
        accoutDeleteHbox.setPadding(new Insets(10, 0, 0, 0));
        accoutDeleteHbox.setAlignment(Pos.TOP_RIGHT);
        return accoutDeleteHbox;
    }

    private GridPane createAccountInfoGrid() {
        GridPane accountInfoGrid = new GridPane();
        accountInfoGrid.setHgap(20);
        accountInfoGrid.setPrefHeight(110);
        accountInfoGrid.setPrefWidth(860);

        ColumnConstraints colAccountInfo1 = new ColumnConstraints();
        ColumnConstraints colAccountInfo2 = new ColumnConstraints();

        colAccountInfo1.setHgrow(Priority.SOMETIMES);
        colAccountInfo2.setHgrow(Priority.SOMETIMES);

        colAccountInfo1.setMinWidth(100);

        colAccountInfo1.setPrefWidth(400);
        colAccountInfo2.setPrefWidth(400);


        colAccountInfo1.setHalignment(HPos.CENTER);
        colAccountInfo2.setHalignment(HPos.CENTER);

        accountInfoGrid.getColumnConstraints().addAll(colAccountInfo1,  colAccountInfo2);

        FXTextField displayNameField = new FXTextField("Display Name");
        displayNameField.setId("displayNameField");

        VBox editPhoto = new VBox();

        FXButton editPhotoButton = new FXButton("edit photo");
        editPhotoButton.setId("editPhotoButton");

        VBox editButtonBar = new VBox();
        VBox.setVgrow(editButtonBar,Priority.ALWAYS);
        editButtonBar.setAlignment(Pos.BASELINE_RIGHT);

        editButtonBar.getChildren().add(editPhotoButton);


        Rectangle iconVBox = new Rectangle();
        iconVBox.setWidth(220);
        iconVBox.setHeight(180);
        iconVBox.setArcHeight(10);
        iconVBox.setArcWidth(10);
//        iconVBox.setPrefSize(220,180);
//        iconVBox.setMinSize(Region.USE_PREF_SIZE,Region.USE_PREF_SIZE);
//        iconVBox.setMaxSize(Region.USE_PREF_SIZE,Region.USE_PREF_SIZE);
        iconVBox.setId("icon");

        editPhoto.getChildren().add(iconVBox);
        editPhoto.getChildren().add(editButtonBar);
        editPhoto.setAlignment(Pos.CENTER);

        accountInfoGrid.add(displayNameField, 0, 0);
        GridPane.setValignment(displayNameField, VPos.CENTER);
        accountInfoGrid.add(editPhoto, 1, 0);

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

        FXTextField firstNameField = new FXTextField("First Name");
        firstNameField.setId("firstNameField");
        firstNameField.setRegex("\\w+","Alphabet Only");
        firstNameField.getStyleClass().add("textFieldPane");
        FXTextField lastNameField = new FXTextField("Last Name");
        lastNameField.setId("lastNameField");
        lastNameField.setRegex("\\w+","Alphabet Only");
        lastNameField.getStyleClass().add("textFieldPane");

        personalGrid.add(firstNameField, 0, 0);
        personalGrid.add(lastNameField, 1, 0);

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
