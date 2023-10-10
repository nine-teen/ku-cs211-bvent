package cs211.project.views;


import cs211.project.component.FXView;
import cs211.project.controls.FXCard;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

import java.util.Arrays;
import java.util.List;

public class Event extends FXView {
    @Override
    public void initialize() {
        super.initialize();
        getRoot().setId("event");
        
        VBox main = new VBox();
        main.setId("main");

        HBox searchBarHBox = new HBox();
        searchBarHBox.setId("searchBarHBox");

        Text icon = GlyphsDude.createIcon(FontAwesomeIcon.SEARCH);

        HBox searchBarBox = new HBox();
        searchBarBox.setAlignment(Pos.BASELINE_LEFT);
        searchBarBox.setId("searchBarBox");
        TextField searchTextField = new TextField();
        searchTextField.setId("searchTextField");
        searchTextField.setPromptText("Search ...");

        searchBarBox.getChildren().add(icon);
        searchBarBox.getChildren().add(searchTextField);

        searchBarHBox.getChildren().add(searchBarBox);
        
        
        ScrollPane scrollPane = new ScrollPane();
        main.getChildren().add(searchBarHBox);
        main.getChildren().add(scrollPane);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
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

        col1.setPercentWidth(33);
        col2.setPercentWidth(33);
        col3.setPercentWidth(33);
        
        return Arrays.asList(col1, col2, col3);
    }
}