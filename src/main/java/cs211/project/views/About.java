package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXCard;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class About extends FXView {

    public FXCard creatMemberCard(String name,String nickName,String id, String photoPath){
        HBox base = new HBox();
        base.getStyleClass().add("base-card");

        base.setSpacing(30);

        VBox photoVBox = new VBox();
        photoVBox.getStyleClass().add("photo-vbox");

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
        setRoot(new VBox());
        getRoot().setId("about");

        HBox memberHeadLabelBox = new HBox();
        memberHeadLabelBox.setAlignment(Pos.CENTER);
        memberHeadLabelBox.setId("member-head-label-box");
        Label headLabel = new Label("Member");
        headLabel.setId("head-label");

        memberHeadLabelBox.getChildren().add(headLabel);

        getRoot().getChildren().add(memberHeadLabelBox);
        getRoot().getChildren().add(creatMemberCard("Thanachote Ngamkana","Gift","6510450411","photo.jpg"));
        getRoot().getChildren().add(creatMemberCard("Watcharaporn Puvanasuksuntorn","Pin","6510450933","photo.jpg"));
        getRoot().getChildren().add(creatMemberCard("Supakrit Pamakama","Teen","6510450968","photo.jpg"));

    }




}
