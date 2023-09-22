package cs211.project.controllers;

import cs211.project.cs211661project.BVent;
import javafx.scene.layout.VBox;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

import cs211.project.services.FXComponentRouter;
import cs211.project.component.FXController;
import cs211.project.controls.FXNavigator;
import cs211.project.controls.FXIconNavigator;
import cs211.project.controls.FXDropdownBox;

public class SideNavMenuController extends FXController {
    @Override
    public void initialize() {
//        super.initialize();
//        VBox body = (VBox) getRoot().lookup("#sideNavMenu-body");
//        body.getChildren().clear();
//
//        switch (BVent.app.role) {
//            case GUEST -> {
//                FXDropdownBox test = new FXDropdownBox(new FXIconNavigator(GlyphsDude.createIcon(FontAwesomeIcon.BOOKMARK), "Test"));
//
//                FXNavigator login = new FXNavigator("Login");
//                login.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("login", FXComponentRouter.Layout.CENTER));
//                test.add(login.getRoot());
//
//                FXNavigator register = new FXNavigator("Register");
//                register.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("register", FXComponentRouter.Layout.CENTER));
//                test.add(register.getRoot());
//
//                FXNavigator event = new FXNavigator("Event");
//                event.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("event", FXComponentRouter.Layout.CENTER));
//                test.add(event.getRoot());
//
//                FXNavigator history = new FXNavigator("History");
//                history.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("history", FXComponentRouter.Layout.CENTER));
//                test.add(history.getRoot());
//
//                FXNavigator accountSetting = new FXNavigator("AccountSetting");
//                accountSetting.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("accountSetting", FXComponentRouter.Layout.CENTER));
//                test.add(accountSetting.getRoot());
//
//                FXNavigator sideNavMenu = new FXNavigator("SideNavMenu");
//                sideNavMenu.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("sideNavMenu", FXComponentRouter.Layout.LEFT));
//                test.add(sideNavMenu.getRoot());
//
//                FXNavigator passwordSetting = new FXNavigator("PasswordSetting");
//                passwordSetting.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("passwordSetting", FXComponentRouter.Layout.CENTER));
//                test.add(passwordSetting.getRoot());
//
//                FXNavigator coTeamRegisterFormEdit = new FXNavigator("CoTeamRegisterFormEdit");
//                coTeamRegisterFormEdit.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("coTeamRegisterFormEdit", FXComponentRouter.Layout.CENTER));
//                test.add(coTeamRegisterFormEdit.getRoot());
//
//                FXNavigator testView = new FXNavigator("Test");
//                testView.getRoot().setOnMouseClicked(mouseEvent -> FXComponentRouter.set("test", FXComponentRouter.Layout.CENTER));
//                test.add(testView.getRoot());
//
//                body.getChildren().add(test.getRoot());
//            }
//        }
    }
}
