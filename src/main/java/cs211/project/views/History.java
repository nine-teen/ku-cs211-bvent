package cs211.project.views;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import cs211.project.component.FXView;
import cs211.project.controls.FXCardGridView;
import cs211.project.controls.FXHistoryCard;
import cs211.project.models.collection.EventCollection;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.text.Text;

public class History extends FXView {
    private EventCollection modelCollection;
    private GridPane grid;

    @Override
    public void initialize() {
        super.initialize();
        getRoot().setId("event-history");

        VBox main = new VBox();
        main.setId("main");

        HBox statusBox = new HBox();
        statusBox.setId("statusBox");
        HBox.setHgrow(statusBox, Priority.ALWAYS);

        HBox upComingHbox = new HBox();
        upComingHbox.setId("upComingVBox");


        HBox onGoinHBox = new HBox();
        onGoinHBox.setId("onGoingHBox");

        HBox completedHBox = new HBox();
        completedHBox.setId("completedVBox");

        HBox cancelledHBox = new HBox();
        cancelledHBox.setId("cancelledHBox");

        VBox upComing = new VBox();
        upComing.setId("upComing");
        CheckBox upComingCheck = new CheckBox();
        upComingCheck.setId("upComingCheck");
        upComing.getChildren().add(upComingCheck);

        VBox onGoing = new VBox();
        onGoing.setId("onGoing");
        CheckBox onGoingCheck = new CheckBox();
        onGoingCheck.setId("onGoingCheck");
        onGoing.getChildren().add(onGoingCheck);

        VBox completed = new VBox();
        completed.setId("completed");
        CheckBox completedCheck = new CheckBox();
        completedCheck.setId("completedCheck");
        completed.getChildren().add(completedCheck);

        VBox cancelled = new VBox();
        cancelled.setId("cancelled");
        CheckBox cancelledCheck = new CheckBox();
        cancelledCheck.setId("cancelledCheck");
        cancelled.getChildren().add(cancelledCheck);

        Label upComingLabel = new Label("Up-coming");
        upComingLabel.setId("upComingLabel");

        Label onGoingLabel = new Label("On-Going");
        onGoingLabel.setId("onGoingLabel");

        Label completedLabel = new Label("Completed");
        completedLabel.setId("completedLabel");

        Label cancelledLabel = new Label("Cancelled");
        cancelledLabel.setId("cancelledLabel");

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


        upComingHbox.getChildren().add(upComing);
        upComingHbox.getChildren().add(upComingLabel);
        upComingHbox.setSpacing(5);

        onGoinHBox.getChildren().add(onGoing);
        onGoinHBox.getChildren().add(onGoingLabel);
        onGoinHBox.setSpacing(5);

        completedHBox.getChildren().add(completed);
        completedHBox.getChildren().add(completedLabel);
        completedHBox.setSpacing(5);

        cancelledHBox.getChildren().add(cancelled);
        cancelledHBox.getChildren().add(cancelledLabel);
        cancelledHBox.setSpacing(5);

        statusBox.getChildren().add(upComingHbox);
        statusBox.getChildren().add(onGoinHBox);
        statusBox.getChildren().add(completedHBox);
        statusBox.getChildren().add(cancelledHBox);

        statusBox.setSpacing(10);


        ScrollPane scrollPane = new ScrollPane();
        main.getChildren().add(searchBarHBox);
        main.getChildren().add(statusBox);
        main.getChildren().add(scrollPane);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        scrollPane.setId("scrollPane");
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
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
