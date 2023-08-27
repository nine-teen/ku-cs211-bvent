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
        FXComponentLoader.StylesheetLoader.load("fx-icon-navigator");
        FXComponentLoader.StylesheetLoader.load("fx-dropdown-box");
        FXComponentLoader.StylesheetLoader.load("account-settings");
        FXComponentLoader.StylesheetLoader.load("password-setting");

        // FXComponentLoader.set("accountSetting",FXComponentLoader.RootLayout.CENTER);
//        FXComponentLoader.set("passwordSetting",FXComponentLoader.RootLayout.CENTER);
//         FXComponentLoader.set("login", FXComponentLoader.RootLayout.CENTER);
//        FXComponentLoader.set("test", FXComponentLoader.RootLayout.CENTER);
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
        FXComponentLoader.StylesheetLoader.add("fx-icon-navigator", STYLESHEET_PATH+"control/fx-icon-navigator.css");
        FXComponentLoader.StylesheetLoader.add("fx-dropdown-box", STYLESHEET_PATH+"control/fx-dropdown-box.css");
        FXComponentLoader.StylesheetLoader.add("login", STYLESHEET_PATH+"login.css");
        FXComponentLoader.StylesheetLoader.add("account-settings", STYLESHEET_PATH+"account-settings.css");
        FXComponentLoader.StylesheetLoader.add("password-setting", STYLESHEET_PATH+"password-setting.css");

        FXComponentLoader.add("accountSetting", VIEW_PATH+"AccountSetting",new ArrayList<>() {{ add("account-settings");}});
        FXComponentLoader.add("login", VIEW_PATH+"Login", new ArrayList<>() {{ add("login"); }});
        FXComponentLoader.add("passwordSetting", VIEW_PATH+"PasswordSetting", new ArrayList<>() {{ add("password-setting");}});
//        FXComponentLoader.add("test", VIEW_PATH+"Test", CONTROLLER_PATH+"TestController");
    }

    public static void main(String[] args) {
        launch();
    }
}
