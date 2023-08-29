package cs211.project.controllers;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

import cs211.project.component.FXController;
import cs211.project.views.control.FXIconNavigator;
import cs211.project.views.control.FXDropdownBox;

public class CoTeamRegisterFormEditController extends FXController {
    @Override
    public void initialize() {
        Platform.runLater(() -> {
            VBox menu = (VBox) root.lookup("#menu");
            VBox form = (VBox) root.lookup("#form");

            FXDropdownBox control = new FXDropdownBox(new FXIconNavigator(GlyphsDude.createIcon(FontAwesomeIcon.BARS, "20px"), "Control"), FXDropdownBox.State.OPEN);
            menu.getChildren().clear();
            menu.getChildren().add(control.getRoot());

            form.setOnDragOver(dragEvent -> {
                if (dragEvent.getDragboard().hasString()) {
                    dragEvent.acceptTransferModes(TransferMode.MOVE);
                }

                dragEvent.consume();
            });

            form.setOnDragDropped(dragEvent -> {
                Dragboard db = dragEvent.getDragboard();
                boolean success = false;

                if (db.hasString()) {
                    form.getChildren().add(new Label(db.getString()));
                    success = true;
                }

                dragEvent.setDropCompleted(success);
            });
        });
    }
}
