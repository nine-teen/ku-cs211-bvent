package cs211.project.controllers;

import javafx.scene.layout.VBox;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

import cs211.project.component.FXController;
import cs211.project.views.control.FXNavigator;
import cs211.project.views.control.FXIconNavigator;
import cs211.project.views.control.FXDropdownBox;

public class SideNavMenuController extends FXController {
    @Override
    public void initialize() {
        VBox body = (VBox) root.lookup("#sideNavMenu-body");

        switch (role) {
            case GUEST -> {
                FXDropdownBox event = new FXDropdownBox(new FXIconNavigator(GlyphsDude.createIcon(FontAwesomeIcon.BOOKMARK), "Event"));
                event.add((new FXNavigator("Go to moon")).getRoot());
                event.add((new FXNavigator("Go to sun")).getRoot());

                FXDropdownBox event2 = new FXDropdownBox(new FXIconNavigator(GlyphsDude.createIcon(FontAwesomeIcon.BOOKMARK), "Event"));
                event2.add((new FXNavigator("Go to moon")).getRoot());
                event2.add((new FXNavigator("Go to sun")).getRoot());
                event.add(event2.getRoot());

                FXDropdownBox event3 = new FXDropdownBox(new FXIconNavigator(GlyphsDude.createIcon(FontAwesomeIcon.BOOKMARK), "Event"));
                event3.add((new FXNavigator("Go to moon")).getRoot());
                event3.add((new FXNavigator("Go to sun")).getRoot());

                body.getChildren().addAll(event.getRoot(), event3.getRoot());
            }

            case USER -> {
                FXDropdownBox event = new FXDropdownBox(new FXIconNavigator(GlyphsDude.createIcon(FontAwesomeIcon.BOOKMARK), "User"));
                event.add((new FXNavigator("Go to moon")).getRoot());
                event.add((new FXNavigator("Go to sun")).getRoot());
                body.getChildren().add(event.getRoot());
            }
        }
    }
}
