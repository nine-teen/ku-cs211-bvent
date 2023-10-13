package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXCard;
import cs211.project.services.FXUtils;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

import java.awt.*;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class AboutController extends FXController {
    private FXCard creatMemberCard(String name, String nickName, String id){
        HBox base = new HBox();
        base.getStyleClass().add("base-card");

        base.setSpacing(30);

        javafx.scene.shape.Rectangle photoVBox = new Rectangle();
        photoVBox.setWidth(160);
        photoVBox.setHeight(150);
        photoVBox.setArcWidth(10);
        photoVBox.setArcHeight(10);

        Image image = new Image((new Object() {}).getClass().getResource("/cs211/project/assets/img/"+id+".jpg").toExternalForm());
        photoVBox.setFill(new ImagePattern(image));
        VBox informationBox = new VBox();
        informationBox.getStyleClass().add("information-box");
        informationBox.setAlignment(Pos.CENTER_LEFT);

        informationBox.setSpacing(15);

        Label nameLabel = new Label("Name : "+name);
        nameLabel.getStyleClass().add("name-label");

        Label nickNameLabel = new Label("Nickname : "+nickName);
        nickNameLabel.getStyleClass().add("nick-name-label");

        Label idLabel = new Label("Student id : "+id);
        idLabel.getStyleClass().add("id-label");

        informationBox.getChildren().add(nameLabel);
        informationBox.getChildren().add(nickNameLabel);
        informationBox.getChildren().add(idLabel);

        base.getChildren().add(photoVBox);
        base.getChildren().add(informationBox);

        FXCard card = new FXCard(base,true);

        return card;
    }

    @Override
    public void initialize() {
        super.initialize();
        getRoot().getChildren().add(creatMemberCard("Thanachote Ngamkana","Gift","6510450411"));
        getRoot().getChildren().add(creatMemberCard("Watcharaporn Puvanasuksuntorn","Pin","6510450933"));
        getRoot().getChildren().add(creatMemberCard("Supakrit Pamakama","Teen","6510450968"));
    }
}
