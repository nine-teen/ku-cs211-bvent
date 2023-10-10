package cs211.project.controllers;

import cs211.project.services.CSVReader;
import javafx.scene.layout.*;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

import cs211.project.models.User;
import cs211.project.models.collection.UserCollection;

import cs211.project.controls.FXCard;

import cs211.project.component.FXController;

import cs211.project.services.FXUtils;

import java.io.IOException;

public class AccountManagementController extends FXController {
    @Override
    public void initialize() {
        super.initialize();

        final VBox userCollectionBox = (VBox) getRoot().lookup("#userCollectionBox");

        CSVReader<User> userCSVReader = null;
        try {
            userCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUser());
            userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
            UserCollection userCollection = new UserCollection();
            userCSVReader.exportAll(User::new, userCollection);
            userCSVReader.close();
            for (User user : userCollection.getModelUnmodifiable().stream().sorted((o1, o2) -> o2.getLastLogon().compareTo(o1.getLastLogon())).toList()) {
                final GridPane card = new GridPane();
                card.getStyleClass().add("card");
                card.getColumnConstraints().add(new ColumnConstraints() {{ setPercentWidth(10); }});
                card.getColumnConstraints().add(new ColumnConstraints() {{ setPercentWidth(20); }});
                card.getColumnConstraints().add(new ColumnConstraints() {{ setPercentWidth(20); }});
                card.getColumnConstraints().add(new ColumnConstraints() {{ setPercentWidth(20); }});
                card.getColumnConstraints().add(new ColumnConstraints() {{ setPercentWidth(30); }});

                final ImageView imageView = new ImageView();
                final StackPane imageBox = new StackPane(imageView);

                final Label usernameLabel = new Label(user.getUsername());
                final Label firstNameLabel = new Label(user.getFirstName());
                final Label lastNameLabel = new Label(user.getLastName());

                final Label lastLogonLabel = new Label(user.getLastLogon().format(FXUtils.getDefaultDateTimeFormatter().getDateTimeFormatter()));

                card.add(imageBox, 0, 0);
                card.add(usernameLabel, 1, 0);
                card.add(firstNameLabel, 2, 0);
                card.add(lastNameLabel, 3, 0);
                card.add(lastLogonLabel, 4, 0);

                userCollectionBox.getChildren().add(new FXCard(card, true));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
