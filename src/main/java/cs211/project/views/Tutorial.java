package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class Tutorial extends FXView {
    @Override
    public void initialize() {
        super.initialize();
        
        
        BorderPane main = new BorderPane();
        
        ScrollPane scrollPane = new ScrollPane();
        main.setCenter(scrollPane);
        scrollPane.setFitToWidth(true);
        scrollPane.setId("scrollPane");
        
        VBox titleBox = new VBox();
        titleBox.setPadding(new Insets(5,0,5,10));
        titleBox.setId("titleBox");
        main.setTop(titleBox);
        
        Label lbltitle = new Label("Tutorial");
        lbltitle.setId("lbltitle");
        titleBox.getChildren().add(lbltitle);
        
        VBox vBox = new VBox(40);
        vBox.setAlignment(Pos.CENTER);
        vBox.setId("vBox");
        scrollPane.setContent(vBox);
        
        VBox pageControl = new VBox(10);
        BorderPane.setMargin(pageControl,new Insets(0,20,0,0));
        pageControl.setAlignment(Pos.CENTER);
        main.setRight(pageControl);
        
        HBox barbutton = new HBox(15);
        pageControl.getChildren().add(barbutton);
        barbutton.setAlignment(Pos.CENTER_RIGHT);
        
        Label numPage = new Label();
        numPage.setAlignment(Pos.CENTER);
        numPage.setId("numPage");
        pageControl.getChildren().add(numPage);
        
        FXButton next = new FXButton(">");
        next.setId("next");
        
        FXButton prev = new FXButton("<");
        prev.setId("prev");
        
        barbutton.getChildren().addAll(prev, next);
        
        getRoot().getChildren().add(main);
    }
}
