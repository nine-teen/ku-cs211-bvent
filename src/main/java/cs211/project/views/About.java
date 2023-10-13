package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXCard;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class About extends FXView {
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
    }
}
