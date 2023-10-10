package cs211.project.cs211661project;

import java.io.IOException;
import java.time.LocalDateTime;

import cs211.project.models.Activity;
import cs211.project.models.Interval;
import cs211.project.services.CSVWriter;
import cs211.project.services.FXUtils;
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

        FXComponentRouter.bind(this, stage);

        FXComponentRouter.CSSManager.add(CSS_PATH);
        FXComponentRouter.CSSManager.add(CSS_PATH+"themes/light-theme.css");
        FXComponentRouter.CSSManager.add(CSS_PATH+"controls/");

        FXComponentRouter.add(VIEW_PKG, CONTROLLER_PKG, CSS_PATH+"views/");

        FXComponentRouter.set("sideNavMenu", FXComponentRouter.Layout.LEFT);
//        FXComponentRouter.set("event", FXComponentRouter.Layout.CENTER);
        FXComponentRouter.set("chat", FXComponentRouter.Layout.CENTER, "d3b95bc0-b665-40d4-a290-f7c867b40a07");

        FXComponentRouter.load();

        getProperty().setUsername("ZerTeen");
    }

    public static void main(String[] args) {
        launch();
    }

    public static ApplicationProperty getProperty() {
        return property;
    }
}
