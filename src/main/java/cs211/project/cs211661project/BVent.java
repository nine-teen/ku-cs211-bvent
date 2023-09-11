package cs211.project.cs211661project;

import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.application.Application;

import java.io.IOException;
import java.util.ArrayList;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

import cs211.project.services.FXComponentLoader;

public class BVent extends Application {
    private static final String NAME = "BVent";
    private static final Text ICON = GlyphsDude.createIcon(FontAwesomeIcon.BOOK);

    public static final VarConf app = new VarConf(NAME, ICON);

    @Override
    public void start(Stage stage) throws IOException {
        FXComponentLoader.bind(this, stage, "cs211.project", NAME);
        config();

        FXComponentLoader.StylesheetLoader.load("main");
        FXComponentLoader.StylesheetLoader.load("static-var");
//        FXComponentLoader.StylesheetLoader.load("dark-theme");
        FXComponentLoader.StylesheetLoader.load("light-theme");
        FXComponentLoader.StylesheetLoader.load("app-var-conf");
        FXComponentLoader.StylesheetLoader.load("fx-button");
        FXComponentLoader.StylesheetLoader.load("fx-text-field");
        FXComponentLoader.StylesheetLoader.load("fx-password-field");
        FXComponentLoader.StylesheetLoader.load("fx-titled-pane");
        FXComponentLoader.StylesheetLoader.load("fx-icon-titled-pane");
        FXComponentLoader.StylesheetLoader.load("fx-navigator");
        FXComponentLoader.StylesheetLoader.load("fx-icon-navigator");
        FXComponentLoader.StylesheetLoader.load("fx-dropdown-box");
        FXComponentLoader.StylesheetLoader.load("fx-card");
        FXComponentLoader.StylesheetLoader.load("fx-date-card");
        FXComponentLoader.StylesheetLoader.load("fx-history-card");

        FXComponentLoader.set("sideNavMenu", FXComponentLoader.RootLayout.LEFT);
//        FXComponentLoader.set("test", FXComponentLoader.RootLayout.CENTER);
        FXComponentLoader.set("event", FXComponentLoader.RootLayout.CENTER);
        FXComponentLoader.load();
    }

    private void config() {
        final String VIEW_PATH = "views.";
        final String CONTROLLER_PATH = "controllers.";
        final String STYLESHEET_PATH = "assets/stylesheets/";

        FXComponentLoader.StylesheetLoader.add("main", STYLESHEET_PATH+"main.css");
        FXComponentLoader.StylesheetLoader.add("static-var", STYLESHEET_PATH+"static-var.css");
//        FXComponentLoader.StylesheetLoader.add("dark-theme", STYLESHEET_PATH+"themes/dark-theme.css");
        FXComponentLoader.StylesheetLoader.add("light-theme", STYLESHEET_PATH+"themes/light-theme.css");
        FXComponentLoader.StylesheetLoader.add("app-var-conf", STYLESHEET_PATH+"app-var-conf.css");
        FXComponentLoader.StylesheetLoader.add("fx-button", STYLESHEET_PATH+"controls/fx-button.css");
        FXComponentLoader.StylesheetLoader.add("fx-text-field", STYLESHEET_PATH+"controls/fx-text-field.css");
        FXComponentLoader.StylesheetLoader.add("fx-password-field", STYLESHEET_PATH+"controls/fx-password-field.css");
        FXComponentLoader.StylesheetLoader.add("fx-titled-pane", STYLESHEET_PATH+"controls/fx-titled-pane.css");
        FXComponentLoader.StylesheetLoader.add("fx-icon-titled-pane", STYLESHEET_PATH+"controls/fx-icon-titled-pane.css");
        FXComponentLoader.StylesheetLoader.add("fx-navigator", STYLESHEET_PATH+"controls/fx-navigator.css");
        FXComponentLoader.StylesheetLoader.add("fx-icon-navigator", STYLESHEET_PATH+"controls/fx-icon-navigator.css");
        FXComponentLoader.StylesheetLoader.add("fx-dropdown-box", STYLESHEET_PATH+"controls/fx-dropdown-box.css");
        FXComponentLoader.StylesheetLoader.add("fx-card", STYLESHEET_PATH+"controls/fx-card.css");
        FXComponentLoader.StylesheetLoader.add("fx-date-card", STYLESHEET_PATH+"controls/fx-date-card.css");
        FXComponentLoader.StylesheetLoader.add("fx-history-card", STYLESHEET_PATH+"controls/fx-history-card.css");
        FXComponentLoader.StylesheetLoader.add("side-nav-menu", STYLESHEET_PATH+"views/side-nav-menu.css");
        FXComponentLoader.StylesheetLoader.add("login", STYLESHEET_PATH+"views/login.css");
        FXComponentLoader.StylesheetLoader.add("register", STYLESHEET_PATH+"views/register.css");
        FXComponentLoader.StylesheetLoader.add("account-setting", STYLESHEET_PATH+"views/account-setting.css");
        FXComponentLoader.StylesheetLoader.add("password-setting", STYLESHEET_PATH+"views/password-setting.css");
        FXComponentLoader.StylesheetLoader.add("event", STYLESHEET_PATH+"views/event.css");
        FXComponentLoader.StylesheetLoader.add("co-team-register-form-edit", STYLESHEET_PATH+"views/co-team-register-form-edit.css");
        FXComponentLoader.StylesheetLoader.add("history", STYLESHEET_PATH+"views/history.css");
        FXComponentLoader.StylesheetLoader.add("event-manager", STYLESHEET_PATH+"views/event-manager.css");

        FXComponentLoader.add("sideNavMenu", VIEW_PATH+"SideNavMenu", CONTROLLER_PATH+"SideNavMenuController", new ArrayList<>() {{ add("side-nav-menu"); }});
        FXComponentLoader.add("accountSetting", VIEW_PATH+"AccountSetting",new ArrayList<>() {{ add("account-setting");}});
        FXComponentLoader.add("login", VIEW_PATH+"Login", new ArrayList<>() {{ add("login"); }});
        FXComponentLoader.add("register", VIEW_PATH+"Register", new ArrayList<>() {{ add("register"); }});
        FXComponentLoader.add("passwordSetting", VIEW_PATH+"PasswordSetting", new ArrayList<>() {{ add("password-setting");}});
        FXComponentLoader.add("event", VIEW_PATH+"Event", CONTROLLER_PATH+"EventListController", new ArrayList<>() {{ add("event");}});
        FXComponentLoader.add("coTeamRegisterFormEdit", VIEW_PATH+"CoTeamRegisterFormEdit", CONTROLLER_PATH+"CoTeamRegisterFormEditController", new ArrayList<>() {{ add("co-team-register-form-edit"); }});
        FXComponentLoader.add("history", VIEW_PATH+"History", new ArrayList<>() {{ add("history");}});
        FXComponentLoader.add("eventManager", VIEW_PATH+"EventManager", CONTROLLER_PATH+"EventManagerController", new ArrayList<>() {{ add("event-manager"); }});
        FXComponentLoader.add("test", VIEW_PATH+"Test");
    }

    public static void main(String[] args) {
        launch();
    }
}
