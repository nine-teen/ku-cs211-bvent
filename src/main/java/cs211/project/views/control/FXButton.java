package cs211.project.views.control;

import cs211.project.component.FXView;
import javafx.animation.FadeTransition;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.util.Duration;

public class FXButton extends FXView {
    private final Button button = new Button();



    public FXButton(String name){

        root.getStyleClass().add("fx-button");

        final DropShadow shadow = new DropShadow();
        final FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.2));
        final FadeTransition fadeOut = new FadeTransition(Duration.seconds(0.2));


        button.setText(name);

        button.setOnMousePressed((MouseEvent evt)->{
            button.setEffect(shadow);
        });


        button.setOnMouseReleased((MouseEvent evt)->{
            button.setEffect(null);
        });

        button.setOpacity(1);


        fadeIn.setNode(button);
        fadeIn.setToValue(0.5);
        button.setOnMouseEntered(e -> fadeIn.playFromStart());


        fadeOut.setNode(button);
        fadeOut.setToValue(1);
        button.setOnMouseExited(e -> fadeOut.playFromStart());

        root.getChildren().add(button);

    }


}
