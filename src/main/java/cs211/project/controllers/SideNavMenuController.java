package cs211.project.controllers;

import cs211.project.cs211661project.BVent;
import javafx.scene.layout.VBox;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

import cs211.project.services.FXComponentLoader;
import cs211.project.component.FXController;
import cs211.project.controls.FXNavigator;
import cs211.project.controls.FXIconNavigator;
import cs211.project.controls.FXDropdownBox;

public class SideNavMenuController extends FXController {
    @Override
    public void initialize() {
        VBox body = (VBox) root.lookup("#sideNavMenu-body");
        body.getChildren().clear();

        switch (BVent.app.role) {
            case GUEST -> {
                FXDropdownBox test = new FXDropdownBox(new FXIconNavigator(GlyphsDude.createIcon(FontAwesomeIcon.BOOKMARK), "Test"));

                FXNavigator login = new FXNavigator("Login");
                login.getRoot().setOnMouseClicked(mouseEvent -> FXComponentLoader.set("login", FXComponentLoader.RootLayout.CENTER));
                test.add(login.getRoot());

                FXNavigator register = new FXNavigator("Register");
                register.getRoot().setOnMouseClicked(mouseEvent -> FXComponentLoader.set("register", FXComponentLoader.RootLayout.CENTER));
                test.add(register.getRoot());

                FXNavigator event = new FXNavigator("Event");
                event.getRoot().setOnMouseClicked(mouseEvent -> FXComponentLoader.set("event", FXComponentLoader.RootLayout.CENTER));
                test.add(event.getRoot());

                FXNavigator history = new FXNavigator("History");
                history.getRoot().setOnMouseClicked(mouseEvent -> FXComponentLoader.set("history", FXComponentLoader.RootLayout.CENTER));
                test.add(history.getRoot());

                FXNavigator accountSetting = new FXNavigator("AccountSetting");
                accountSetting.getRoot().setOnMouseClicked(mouseEvent -> FXComponentLoader.set("accountSetting", FXComponentLoader.RootLayout.CENTER));
                test.add(accountSetting.getRoot());

                FXNavigator sideNavMenu = new FXNavigator("SideNavMenu");
                sideNavMenu.getRoot().setOnMouseClicked(mouseEvent -> FXComponentLoader.set("sideNavMenu", FXComponentLoader.RootLayout.LEFT));
                test.add(sideNavMenu.getRoot());

                FXNavigator passwordSetting = new FXNavigator("PasswordSetting");
                passwordSetting.getRoot().setOnMouseClicked(mouseEvent -> FXComponentLoader.set("passwordSetting", FXComponentLoader.RootLayout.CENTER));
                test.add(passwordSetting.getRoot());

                FXNavigator coTeamRegisterFormEdit = new FXNavigator("CoTeamRegisterFormEdit");
                coTeamRegisterFormEdit.getRoot().setOnMouseClicked(mouseEvent -> FXComponentLoader.set("coTeamRegisterFormEdit", FXComponentLoader.RootLayout.CENTER));
                test.add(coTeamRegisterFormEdit.getRoot());

                FXNavigator testView = new FXNavigator("Test");
                testView.getRoot().setOnMouseClicked(mouseEvent -> FXComponentLoader.set("test", FXComponentLoader.RootLayout.CENTER));
                test.add(testView.getRoot());

                body.getChildren().add(test.getRoot());
            }
        }
    }
}
