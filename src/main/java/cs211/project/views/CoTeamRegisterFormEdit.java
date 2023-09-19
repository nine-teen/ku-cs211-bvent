package cs211.project.views;

import javafx.scene.layout.*;
import javafx.scene.control.ScrollPane;

import cs211.project.component.FXView;

public class CoTeamRegisterFormEdit extends FXView {
    private final VBox menu = new VBox();
    private final VBox form = new VBox();
    private final ScrollPane menuScrollPane = new ScrollPane();
    private final ScrollPane formScrollPane = new ScrollPane();
    private final GridPane gridPane = new GridPane();

    @Override
    public void initialize() {
        super.initialize();
        setRoot(new StackPane());
        getRoot().setId("coTeamRegisterFormEdit");
        getRoot().setPrefSize(Region.USE_COMPUTED_SIZE, Region.USE_COMPUTED_SIZE);

        getRoot().getChildren().add(gridPane);
        gridPane.getStyleClass().add("grid-pane");

        RowConstraints rowConstraints = new RowConstraints();
        rowConstraints.setVgrow(Priority.SOMETIMES);

        ColumnConstraints menuColCons = new ColumnConstraints();

        ColumnConstraints formColCons = new ColumnConstraints();
        formColCons.setHgrow(Priority.SOMETIMES);

        gridPane.getRowConstraints().add(rowConstraints);
        gridPane.getColumnConstraints().addAll(menuColCons, formColCons);

        gridPane.add(menuScrollPane, 0, 0);

        menuScrollPane.setContent(menu);
        menu.setId("menu");

        gridPane.add(formScrollPane, 1, 0);

        formScrollPane.setContent(form);
        form.setId("form");
    }
}
