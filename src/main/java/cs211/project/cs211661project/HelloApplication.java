package cs211.project.cs211661project;

import javafx.stage.Stage;
import javafx.application.Application;

import java.io.IOException;
import java.util.ArrayList;

import cs211.project.services.FXComponentLoader;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXComponentLoader.bind(this, stage, "cs211.project");
        config();

        FXComponentLoader.StylesheetLoader.load("main");
        FXComponentLoader.StylesheetLoader.load("static-var");
        FXComponentLoader.StylesheetLoader.load("dark-theme");
        FXComponentLoader.StylesheetLoader.load("app-var-conf");
        FXComponentLoader.StylesheetLoader.load("fx-button");
        FXComponentLoader.StylesheetLoader.load("fx-text-field");
        FXComponentLoader.StylesheetLoader.load("fx-password-field");
        FXComponentLoader.StylesheetLoader.load("fx-navigator");
        FXComponentLoader.StylesheetLoader.load("fx-dropdown-box");

        FXComponentLoader.set("login", FXComponentLoader.RootLayout.CENTER);
        FXComponentLoader.load();
    }

    private void config() {
        final String VIEW_PATH = "views.";
        final String CONTROLLER_PATH = "controllers.";
        final String STYLESHEET_PATH = "assets/stylesheets/";

        FXComponentLoader.StylesheetLoader.add("main", STYLESHEET_PATH+"main.css");
        FXComponentLoader.StylesheetLoader.add("static-var", STYLESHEET_PATH+"static-var.css");
        FXComponentLoader.StylesheetLoader.add("dark-theme", STYLESHEET_PATH+"themes/dark-theme.css");
        FXComponentLoader.StylesheetLoader.add("app-var-conf", STYLESHEET_PATH+"app-var-conf.css");
        FXComponentLoader.StylesheetLoader.add("fx-button", STYLESHEET_PATH+"control/fx-button.css");
        FXComponentLoader.StylesheetLoader.add("fx-text-field", STYLESHEET_PATH+"control/fx-text-field.css");
        FXComponentLoader.StylesheetLoader.add("fx-password-field", STYLESHEET_PATH+"control/fx-password-field.css");
        FXComponentLoader.StylesheetLoader.add("fx-navigator", STYLESHEET_PATH+"control/fx-navigator.css");
        FXComponentLoader.StylesheetLoader.add("fx-dropdown-box", STYLESHEET_PATH+"control/fx-dropdown-box.css");
        FXComponentLoader.StylesheetLoader.add("login", STYLESHEET_PATH+"login.css");

        FXComponentLoader.add("login", VIEW_PATH+"Login", new ArrayList<>() {{ add("login"); }});
    }

    public static void main(String[] args) {
        launch();
    }
}
