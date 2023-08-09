package cs211.project.views;

import cs211.project.component.FXView;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;


public class AccountSettings extends FXView {

    @Override
    public void initialize() {

        ScrollPane root2 = new ScrollPane();

        VBox mainPane = new VBox();
        mainPane.setId("mainPane");

        VBox subPane = new VBox(); // sub pane
        subPane.setId("subPane");

        root2.setContent(mainPane);

        Label accoutSettingsLabel = new Label("Accout Settings");
        accoutSettingsLabel.setId("accountSettingsText");      // SetId
        Label descriptionLabel = new Label("Manage your account’s details.");
        descriptionLabel.setId("descriptionText");      // SetId

        Label accountInformationLabel = new Label("Account Information");
        accountInformationLabel.setId("accountInformationText");      // SetId


        HBox boxPane1 = new HBox(); // Box1
        boxPane1.setId("boxPane");      // StyleClass

        VBox subBox1Pane1 = new VBox();
        subBox1Pane1.getStyleClass().add("subBoxPane1");      // StyleClass

        HBox textFieldPane1Button1 = crateTextFieldPane("User ID",true);
        textFieldPane1Button1.getStyleClass().add("textFieldPaneButton");      // StyleClass

        subBox1Pane1.getChildren().add(textFieldPane1Button1);

        VBox subBox1Pane2 = new VBox();
        subBox1Pane2.getStyleClass().add("subBoxPane1");      // StyleClass

        Pane iconProfile = new Pane();
        iconProfile.setId("iconPane");      // SetId

        subBox1Pane2.getChildren().add(iconProfile);

        boxPane1.getChildren().addAll(subBox1Pane1,subBox1Pane2);

        Label personalDetailsLabel = new Label("Personal Details");   // Personal Details
        personalDetailsLabel.setId("personalDetailsLabel");      // SetId


        HBox boxPane2 = new HBox(); // Box2
        boxPane2.setId("boxPane2"); // SetId

        VBox subBox2Pane1 = new VBox();
        subBox2Pane1.getStyleClass().add("subBoxPane2");      // StyleClass

        HBox textFieldPane2Button1 = crateTextFieldPane("First Name",false);
        textFieldPane2Button1.getStyleClass().add("textFieldPane");      // StyleClass
        HBox textFieldPane2Button2 = crateTextFieldPane("Age",false);
        textFieldPane2Button2.getStyleClass().add("textFieldPane");      // StyleClass

        subBox2Pane1.getChildren().addAll(textFieldPane2Button1,textFieldPane2Button2);

        VBox subBox2Pane2 = new VBox();
        subBox2Pane2.getStyleClass().add("subBoxPane2");      // StyleClass

        HBox textFieldPane2Button3 = crateTextFieldPane("Last Name",false);
        textFieldPane2Button3.getStyleClass().add("textFieldPane");      // StyleClass
        HBox textFieldPane2Button4 = crateTextFieldPane("Phone number",false);
        textFieldPane2Button4.getStyleClass().add("textFieldPane");      // StyleClass

        subBox2Pane2.getChildren().addAll(textFieldPane2Button3,textFieldPane2Button4);

        boxPane2.getChildren().addAll(subBox2Pane1,subBox2Pane2);

        VBox savePane = new VBox();
        savePane.setId("savePane");      // SetId
        Button saveButton = new Button("SAVE CHANGE");
        saveButton.setId("saveButton");
        savePane.getChildren().add(saveButton);

        Label accountDeleteLabel = new Label("Delete Account");     // Account Delete
        accountDeleteLabel.setId("accountDeleteLabel");      // SetId

        Button deleteButton = new Button("ACCOUNT DELETE");
        deleteButton.setId("deleteButton");      // SetId

        subPane.getChildren().addAll(
                accoutSettingsLabel,descriptionLabel,accountInformationLabel,
                boxPane1,personalDetailsLabel, boxPane2,savePane,accountDeleteLabel,
                deleteButton
        );

        mainPane.getChildren().add(subPane);

        root.getChildren().add(root2);
    }

    private  HBox crateTextFieldPane(String label, boolean setButton){
        HBox hPane = new HBox();
        Button button = null;

        if(setButton){
            button = new Button("EDIT");
            button.setId("button");
        }

        VBox vPane = new VBox();
        vPane.setId("vPane");
        Label headLabel = new Label(label);
        headLabel.setId("headLabel");
        TextField textField = new TextField();
        textField.setId("textField");

        vPane.getChildren().addAll(headLabel,textField);
        if(setButton){
            hPane.getChildren().addAll(vPane,button);
        }else{
            hPane.getChildren().add(vPane);
        }

        return  hPane;
    }
}
