package cs211.project.controls;

import cs211.project.models.User;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Circle;

public class FXCardUser extends FXCard{
    private User user;

    public FXCardUser(User user){

        getStyleClass().add("fx-card-user");

        HBox base = new HBox();
        base.setSpacing(10);
        Circle photo = new Circle(15);
        photo.getStyleClass().add("user-photo");
        Label username = new Label(user.getUsername());
        username.getStyleClass().add("username-label");


        base.getChildren().add(photo);
        base.getChildren().add(username);
        setBody(base);

    }

}
