package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXIconTitledPane;
import cs211.project.controls.FXNavigator;
import cs211.project.controls.Status;
import cs211.project.cs211661project.BVent;
import cs211.project.models.Event;
import cs211.project.models.User;
import cs211.project.models.UserEvent;
import cs211.project.models.collection.EventCollection;
import cs211.project.models.collection.UserCollection;
import cs211.project.models.collection.UserEventCollection;
import cs211.project.services.CSVReader;
import cs211.project.services.FXComponentRouter;
import cs211.project.services.FXUtils;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class SideNavMenuController extends FXController {
    @Override
    public void initialize() {
        super.initialize();

        final VBox navBox = (VBox) getRoot().lookup("#navBox");
        navBox.getChildren().clear();

        FXIconTitledPane event = new FXIconTitledPane("Event", GlyphsDude.createIcon(FontAwesomeIcon.BOOK));
        event.setCollapsible(false);
        event.setOnMouseClicked(mouseEvent -> FXComponentRouter.set("event", FXComponentRouter.Layout.CENTER));

        FXIconTitledPane profile = new FXIconTitledPane("Profile", GlyphsDude.createIcon(FontAwesomeIcon.ADJUST));

        FXNavigator login = new FXNavigator("Login");
        login.getRoot().setOnMouseClicked(mouseEvent -> {
            FXComponentRouter.set("", FXComponentRouter.Layout.LEFT);
            FXComponentRouter.set("login", FXComponentRouter.Layout.CENTER);
        });

        FXNavigator personalDetail = new FXNavigator("Personal Detail");
        personalDetail.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("accountSetting", FXComponentRouter.Layout.CENTER));

        FXNavigator password = new FXNavigator("Password");
        password.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("passwordSetting", FXComponentRouter.Layout.CENTER));

        FXNavigator history = new FXNavigator("History");
        history.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("history", FXComponentRouter.Layout.CENTER));

        FXNavigator logout = new FXNavigator("Logout");
        logout.getRoot().setOnMouseClicked(mouseEvent -> {
            VBox logoutBody = new VBox();
            logoutBody.setId("logoutBody");
            logoutBody.setSpacing(30);

            logoutBody.getChildren().add(new Label("Log out of your account?"));

            FXButton logoutButton = new FXButton("Logout", Status.DANGER);
            FXButton cancelButton = new FXButton("Cancel");
            HBox button = new HBox(cancelButton, logoutButton);
            button.setSpacing(30);

            logoutButton.setOnMouseClicked(mouseEvent1 -> {
                BVent.getProperty().setUsername(null);
                FXComponentRouter.set("sideNavMenu", FXComponentRouter.Layout.LEFT);
                FXComponentRouter.set("event", FXComponentRouter.Layout.CENTER);
                FXComponentRouter.pop();
            });
            cancelButton.setOnMouseClicked(mouseEvent1 -> FXComponentRouter.pop());

            logoutBody.getChildren().add(button);
            logoutBody.getProperties().put("completed", true);

            FXComponentRouter.push(logoutBody);
        });

        VBox profileBox = new VBox();
        profile.setContent(profileBox);

        profileBox.getChildren().add(login.getRoot());

        FXIconTitledPane myEvent = new FXIconTitledPane("My Event", GlyphsDude.createIcon(FontAwesomeIcon.NAVICON));
        VBox myEventBox = new VBox();
        myEvent.setContent(myEventBox);

        FXNavigator newEvent = new FXNavigator("New Event");
        myEventBox.getChildren().add(newEvent.getRoot());
        newEvent.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("eventManager", FXComponentRouter.Layout.CENTER));

        navBox.getChildren().clear();
        navBox.getChildren().addAll(event, profile);
        if (BVent.getProperty().getUsername() != null) {
            try {
                CSVReader<User> userCSVReader = new CSVReader<>(new FileReader(FXUtils.getDefaultDataSourcePath().getUser()));
                userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());

                UserCollection userCollection = new UserCollection();
                userCSVReader.exportAll(User::new, userCollection);

                User user = userCollection.find(BVent.getProperty().getUsername());

                switch (user.getRole()) {
                    case AUTHOR, ADMIN -> {
                        profileBox.getChildren().clear();
                        profileBox.getChildren().addAll(
                                personalDetail.getRoot(),
                                password.getRoot(),
                                history.getRoot(),
                                logout.getRoot()
                        );

                        navBox.getChildren().add(myEvent);

                        CSVReader<UserEvent> userEventCSVReader = new CSVReader<>(new FileReader(FXUtils.getDefaultDataSourcePath().getUserEvent()));
                        userEventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserEventCSVFields());
                        UserEventCollection userEventCollection = new UserEventCollection();
                        userEventCSVReader.exportAll(UserEvent::new, userEventCollection);
                        userEventCSVReader.close();

                        CSVReader<Event> eventCSVReader = new CSVReader<>(new FileReader(FXUtils.getDefaultDataSourcePath().getEvent()));
                        eventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());
                        EventCollection eventCollection = new EventCollection();
                        eventCSVReader.exportAll(Event::new, eventCollection);
                        eventCSVReader.close();

                        for (UserEvent userEvent : userEventCollection.getModelUnmodifiable().stream().filter(userEvent -> userEvent.getId().getUsername().equals(BVent.getProperty().getUsername())).toList()) {
                            Event e = eventCollection.find(userEvent.getId().getEventId());
                            FXNavigator navigator = new FXNavigator(e.getName());
                            myEventBox.getChildren().add(navigator.getRoot());
                            navigator.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("eventManager", FXComponentRouter.Layout.CENTER, e.getId()));
                        }
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
