package cs211.project.cs211661project;

import javafx.application.Application;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.io.IOException;

import cs211.project.services.FXComponentLoader;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXComponentLoader.bind(this, stage, "cs211.project");
        config();

        FXComponentLoader.StylesheetLoader.load("main");
        FXComponentLoader.StylesheetLoader.load("dark-theme");
        FXComponentLoader.StylesheetLoader.load("app-var-conf");
        FXComponentLoader.StylesheetLoader.load("fx-dropdown-box");
        FXComponentLoader.set("sideNavMenu", FXComponentLoader.RootLayout.LEFT);
        FXComponentLoader.load();
    }

    private void config() {
        final String VIEW_PATH = "views.";
        final String CONTROLLER_PATH = "controllers.";
        final String STYLESHEET_PATH = "assets/stylesheets/";

        FXComponentLoader.StylesheetLoader.add("main", STYLESHEET_PATH+"main.css");
        FXComponentLoader.StylesheetLoader.add("dark-theme", STYLESHEET_PATH+"themes/dark-theme.css");
        FXComponentLoader.StylesheetLoader.add("app-var-conf", STYLESHEET_PATH+"app-var-conf.css");
        FXComponentLoader.StylesheetLoader.add("fx-dropdown-box", STYLESHEET_PATH+"control/fx-dropdown-box.css");
        FXComponentLoader.StylesheetLoader.add("side-nav-menu", STYLESHEET_PATH+"side-nav-menu.css");
        FXComponentLoader.add("sideNavMenu", VIEW_PATH+"SideNavMenu", new ArrayList<>() {{ add("side-nav-menu"); }});
    }

    public static void main(String[] args) {
        launch();
    }
}
