package cs211.project.cs211661project;

import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

import cs211.project.services.FXComponentLoader;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXComponentLoader.bind(this, stage, "cs211.project");
        config();
    }

    private void config() {
        final String VIEW_PATH = "views.";
        final String CONTROLLER_PATH = "controllers.";
        final String STYLESHEET_PATH = "assets/stylesheets/";
    }

    public static void main(String[] args) {
        launch();
    }
}
