package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.*;
import cs211.project.cs211661project.BVent;
import cs211.project.cs211661project.Role;
import cs211.project.models.Event;
import cs211.project.models.User;
import cs211.project.models.collection.EventCollection;
import cs211.project.models.collection.UserCollection;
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

        FXTitledPane history = new FXTitledPane("History");
        VBox historyBox = new VBox();
        history.setContent(historyBox);

        FXNavigator eventHistory = new FXNavigator("Event");
        eventHistory.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("history", FXComponentRouter.Layout.CENTER));
        historyBox.getChildren().add(eventHistory.getRoot());

        FXNavigator coTeamHistory = new FXNavigator("CoTeam");
        coTeamHistory.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("coTeamHistory", FXComponentRouter.Layout.CENTER));
        historyBox.getChildren().add(coTeamHistory.getRoot());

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


        FXIconTitledPane contact = new FXIconTitledPane("Contact", GlyphsDude.createIcon(FontAwesomeIcon.TOGGLE_ON));
        VBox contactBox = new VBox();
        contact.setContent(contactBox);

        FXNavigator aboutUs = new FXNavigator("About Us");
        contactBox.getChildren().addAll(aboutUs.getRoot());
        aboutUs.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("about", FXComponentRouter.Layout.CENTER));

        FXNavigator tutorial = new FXNavigator("Tutorial");
        contactBox.getChildren().add(tutorial.getRoot());
        tutorial.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("tutorial", FXComponentRouter.Layout.CENTER));
        

        navBox.getChildren().clear();
        navBox.getChildren().addAll(event, profile);

        FXIconTitledPane admin = new FXIconTitledPane("Admin", GlyphsDude.createIcon(FontAwesomeIcon.DOWNLOAD));
        VBox adminBox = new VBox();
        admin.setContent(adminBox);

        FXNavigator accountManagement = new FXNavigator("Account Management");
        adminBox.getChildren().add(accountManagement.getRoot());
        accountManagement.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("accountManagement", FXComponentRouter.Layout.CENTER));

        if (BVent.getProperty().getUsername() != null) {
            try {
                CSVReader<User> userCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUser());
                userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());

                UserCollection userCollection = new UserCollection();
                userCSVReader.exportAll(User::new, userCollection);

                User user = userCollection.find(BVent.getProperty().getUsername());

                if (user.getRole() == Role.AUTHOR || user.getRole() == Role.ADMIN) {

                    profileBox.getChildren().clear();
                    profileBox.getChildren().addAll(
                            personalDetail.getRoot(),
                            password.getRoot(),
                            history,
                            logout.getRoot()
                    );

                    navBox.getChildren().add(myEvent);

                    CSVReader<Event> eventCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getEvent());
                    eventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());
                    EventCollection eventCollection = new EventCollection();
                    eventCSVReader.exportAll(Event::new, eventCollection);
                    eventCSVReader.close();

                    for (Event e : eventCollection.getModelUnmodifiable().stream().filter(ee -> ee.getUsername().equals(BVent.getProperty().getUsername())).toList()) {
                        FXNavigator navigator = new FXNavigator(e.getName());
                        myEventBox.getChildren().add(navigator.getRoot());
                        navigator.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("eventManager", FXComponentRouter.Layout.CENTER, e.getId()));
                    }
                }

                if (user.getRole() == Role.ADMIN) {
                    navBox.getChildren().add(admin);
                }

                navBox.getChildren().add(contact);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
