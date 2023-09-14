package cs211.project.views;


import cs211.project.controls.FXCardGridView;
import javafx.geometry.Insets;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class Event extends FXCardGridView {
        @Override
        public void initialize() {
            root.setId("EventView");
            main = createMainVBox();
            main.setId("MainView");
            textField.setId("TextFieldSearch");
            root.getChildren().add(main);
        }
        @Override
        protected GridPane createGridPane() {
            grid = new GridPane();
            grid.setId("GridCard");
            grid.setPadding(new Insets(0, 10, 0, 0));
            grid.getColumnConstraints().addAll(createColumnConstraints());
            grid.setHgap(30);
            grid.setVgap(30);

            VBox.setMargin(grid, new Insets(30, 0, 0, 0));
            return grid;
        }
}
