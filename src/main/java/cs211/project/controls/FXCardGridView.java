package cs211.project.controls;

import java.util.Arrays;
import java.util.List;

import cs211.project.component.FXView;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public abstract class FXCardGridView extends FXView{
    protected VBox main;
    protected GridPane grid;
    protected ScrollPane scrollPane;
    protected TextField textField;
    protected HBox hbox;
    protected VBox createMainVBox() {
        main = new VBox(30);
        main.setPadding(new Insets(30));

        hbox = createSearchHBox();

        scrollPane = createScrollPane();

        main.getChildren().addAll(hbox, scrollPane);
        return main;
    }
    protected HBox createSearchHBox() {
        HBox hbox = new HBox();
        hbox.setAlignment(Pos.CENTER_RIGHT);

        HBox searchHBox = new HBox();
        searchHBox.setStyle("-fx-background-color: #D9D9D9");
        searchHBox.setAlignment(Pos.CENTER);
        searchHBox.setPrefSize(200, 30);
        searchHBox.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        textField = createSearchTextField();
        searchHBox.getChildren().addAll(GlyphsDude.createIcon(FontAwesomeIcon.EYE), textField);
        hbox.getChildren().add(searchHBox);

        return hbox;
    }

    protected TextField createSearchTextField() {
        TextField textField = new TextField();
        textField.setPromptText("Search");
        textField.setStyle("-fx-background-color: transparent;" +
                "-fx-font-size: .8em");
        return textField;
    }

    protected ScrollPane createScrollPane() {
        scrollPane = new ScrollPane();
        scrollPane.setPadding(new Insets(10));
        scrollPane.setFitToWidth(true);
        grid = createGridPane();
        scrollPane.setContent(grid);
        return scrollPane;
    }
    protected abstract GridPane createGridPane();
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
