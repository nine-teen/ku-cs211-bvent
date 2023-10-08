package cs211.project.cs211661project;

import java.io.IOException;

import javafx.stage.Stage;
import javafx.application.Application;

import cs211.project.services.FXComponentRouter;

public class BVent extends Application {
    private static final ApplicationProperty property = new ApplicationProperty();

    @Override
    public void start(Stage stage) throws IOException {
        final String VIEW_PKG = "cs211.project.views";
        final String CONTROLLER_PKG = "cs211.project.controllers";
        final String CSS_PATH = "/cs211/project/assets/css/";

//        property.setUsername("gibb");
        FXComponentRouter.bind(this, stage);

        FXComponentRouter.CSSManager.add(CSS_PATH);
        FXComponentRouter.CSSManager.add(CSS_PATH+"themes/light-theme.css");
        FXComponentRouter.CSSManager.add(CSS_PATH+"controls/");

        FXComponentRouter.add(VIEW_PKG, CONTROLLER_PKG, CSS_PATH+"views/");

        FXComponentRouter.set("sideNavMenu", FXComponentRouter.Layout.LEFT);
//        FXComponentRouter.set("accountSetting", FXComponentRouter.Layout.CENTER);
//        FXComponentRouter.set("passwordSetting", FXComponentRouter.Layout.CENTER);
//        FXComponentRouter.set("event", FXComponentRouter.Layout.CENTER);
        FXComponentRouter.set("chat", FXComponentRouter.Layout.CENTER);

        FXComponentRouter.load();
    }

    public static void main(String[] args) {
        launch();
    }

    public static ApplicationProperty getProperty() {
        return property;
    }
}
