package cs211.project.views;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import cs211.project.component.FXView;
import cs211.project.views.control.FXCard;
import cs211.project.views.control.FXCard.OnClick;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.application.Platform;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class Event extends FXView {

    @Override
    public void initialize() {
        VBox main = createMainVBox();
        root.getChildren().add(main);
    }

    private VBox createMainVBox() {
        VBox main = new VBox(30);
        main.setPadding(new Insets(30));

        HBox hbox = createSearchHBox();

        ScrollPane scrollPane = createScrollPane();

        main.getChildren().addAll(hbox, scrollPane);
        return main;
    }

    private HBox createSearchHBox() {
        HBox hbox = new HBox();
        hbox.setAlignment(Pos.CENTER_RIGHT);

        HBox searchHBox = new HBox();
        searchHBox.setStyle("-fx-background-color: #D9D9D9");
        searchHBox.setAlignment(Pos.CENTER);
        searchHBox.setPrefSize(200, 30);
        searchHBox.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        TextField textField = createSearchTextField();
        searchHBox.getChildren().addAll(GlyphsDude.createIcon(FontAwesomeIcon.EYE), textField);
        hbox.getChildren().add(searchHBox);

        return hbox;
    }
    // test

    private TextField createSearchTextField() {
        TextField textField = new TextField();
        textField.setPromptText("Search");
        textField.setStyle("-fx-background-color: transparent;" +
                "-fx-font-size: .8em");

        return textField;
    }

    private ScrollPane createScrollPane() {
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setPadding(new Insets(10));
        scrollPane.setFitToWidth(true);
        GridPane grid = createGridPane();
        Platform.runLater(() -> {
            double currentHeight = grid.getHeight();
            double newHeight = currentHeight + 10;
            grid.setPrefHeight(newHeight);
        });
        scrollPane.setContent(grid);
        return scrollPane;
    }

    private GridPane createGridPane() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(0, 10, 0, 0));
        grid.getColumnConstraints().addAll(createColumnConstraints());
        grid.setHgap(10);
        grid.setVgap(20);

        List<FXCard> cards = createFXCards();
        int col = 0;
        int row = 0;

        for (FXCard card : cards) {
            if (col == 3) {
                col = 0;
                row++;
            }
            grid.add(card.getRoot(), col++, row);
        }

        VBox.setMargin(grid, new Insets(30, 0, 0, 0));
        return grid;
    }

    private List<FXCard> createFXCards() {
        List<FXCard> cards = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            VBox vbox = new VBox();
            Label label = new Label("Hello " + (i + 1));
            vbox.setPrefSize(100, 100);
            vbox.getChildren().add(label);
            FXCard card = new FXCard(vbox, OnClick.TRUE);
            cards.add(card);
        }
        return cards;
    }

    private List<ColumnConstraints> createColumnConstraints() {
        ColumnConstraints colAccountInfo1 = new ColumnConstraints();
        ColumnConstraints colAccountInfo2 = new ColumnConstraints();
        ColumnConstraints colAccountInfo3 = new ColumnConstraints();

        colAccountInfo1.setHgrow(Priority.SOMETIMES);
        colAccountInfo2.setHgrow(Priority.SOMETIMES);
        colAccountInfo3.setHgrow(Priority.SOMETIMES);

        colAccountInfo1.setHalignment(HPos.CENTER);
        colAccountInfo2.setHalignment(HPos.CENTER);
        colAccountInfo3.setHalignment(HPos.CENTER);

        return Arrays.asList(colAccountInfo1, colAccountInfo2, colAccountInfo3);
    }
}
