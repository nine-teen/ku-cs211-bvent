package cs211.project.controllers;

import javafx.scene.layout.*;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

import cs211.project.models.User;
import cs211.project.models.collection.UserCollection;

import cs211.project.controls.FXCard;

import cs211.project.component.FXController;

import cs211.project.services.FXUtils;

public class AccountManagementController extends FXController {
    @Override
    public void initialize() {
        super.initialize();

        final VBox userCollectionBox = (VBox) getRoot().lookup("#userCollectionBox");

        UserCollection userCollection = hardCodeDataSource();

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
    }

    private UserCollection hardCodeDataSource() {
        UserCollection userCollection = new UserCollection();

        userCollection.add(new User("Supakrit", "Pamakama", "ZerTeen1", "ZerTeen1"));
        userCollection.add(new User("Watcharaporn", "Puvanasuksuntorn", "PinNarak", "Narakkkkkkkkkkk"));
        userCollection.add(new User("Supakrit", "Pamakama", "ZerTeen2", "ZerTeen2"));
        userCollection.add(new User("Watcharaporn", "Puvanasuksuntorn", "PinNarakMak", "Narakkkkkkkkkkk"));
        userCollection.add(new User("Supakrit", "Pamakama", "ZerTeen3", "ZerTeen3"));
        userCollection.add(new User("Watcharaporn", "Puvanasuksuntorn", "PinNarakMaak", "Narakkkkkkkkkkk"));
        userCollection.add(new User("Supakrit", "Pamakama", "ZerTeen4", "ZerTeen4"));
        userCollection.add(new User("Watcharaporn", "Puvanasuksuntorn", "PinNaarak", "Narakkkkkkkkkkk"));
        userCollection.add(new User("Supakrit", "Pamakama", "ZerTeen5", "ZerTeen5"));
        userCollection.add(new User("Watcharaporn", "Puvanasuksuntorn", "PinNaaarak", "Narakkkkkkkkkkk"));

        return userCollection;
    }
}
