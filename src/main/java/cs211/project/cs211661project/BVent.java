package cs211.project.cs211661project;

import javafx.stage.Stage;

import javafx.scene.text.Text;

import javafx.application.Application;

import java.io.IOException;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

import cs211.project.services.FXComponentRouter;

public class BVent extends Application {
    private static final String NAME = "BVent";
    private static final Text ICON = GlyphsDude.createIcon(FontAwesomeIcon.BOOK);

    public static final VarConf app = new VarConf(NAME, ICON);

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

//        FXComponentRouter.set("sideNavMenu", FXComponentRouter.Layout.LEFT);
        FXComponentRouter.set("eventManager", FXComponentRouter.Layout.CENTER);
//        FXComponentRouter.set("event", FXComponentRouter.Layout.CENTER);

        FXComponentRouter.load();
    }

    public static void main(String[] args) {
        launch();
    }
}
