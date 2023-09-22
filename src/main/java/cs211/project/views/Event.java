package cs211.project.views;


import cs211.project.component.FXView;
import cs211.project.controls.FXCard;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.Arrays;
import java.util.List;

public class Event extends FXView {
    @Override
    public void initialize() {
        super.initialize();
        getRoot().setId("event");
        
        VBox main = new VBox();
        main.setId("main");
        
        
        ScrollPane scrollPane = new ScrollPane();
        main.getChildren().add(scrollPane);
        scrollPane.setId("scrollPane");
        scrollPane.setFitToWidth(true);
        scrollPane.setPadding(new Insets(20));

        GridPane gp = new GridPane();
        scrollPane.setContent(gp);
        gp.setId("gridCard");
        gp.setPadding(new Insets(20));
        gp.setVgap(30);
        gp.setHgap(30);
        gp.getColumnConstraints().addAll(createColumnConstraints());
        
        
        getRoot().getChildren().add(main);
    }
    protected List<ColumnConstraints> createColumnConstraints() {
        ColumnConstraints col1 = new ColumnConstraints();
        ColumnConstraints col2 = new ColumnConstraints();
        ColumnConstraints col3 = new ColumnConstraints();
        
        col1.setHgrow(Priority.SOMETIMES);
        col2.setHgrow(Priority.SOMETIMES);
        col3.setHgrow(Priority.SOMETIMES);
        
        col1.setHalignment(HPos.CENTER);
        col2.setHalignment(HPos.CENTER);
        col3.setHalignment(HPos.CENTER);
        
        return Arrays.asList(col1, col2, col3);
    }
}