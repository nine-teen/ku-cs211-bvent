package cs211.project.views;

import java.util.ArrayList;
import java.util.List;

import cs211.project.views.control.FXCard;
import cs211.project.views.control.FXCardGridView;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class Event extends FXCardGridView {

        @Override
        public void initialize() {
            VBox main = createMainVBox();
            root.getChildren().add(main);
        }

        @Override
        protected GridPane createGridPane() {
            GridPane grid = new GridPane();
            grid.setPadding(new Insets(0, 10, 0, 0));
            grid.getColumnConstraints().addAll(createColumnConstraints());
            grid.setHgap(30);
            grid.setVgap(30);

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
                Label label = new Label("Event " + (i + 1));
                vbox.setPrefSize(100, 100);
                vbox.getChildren().add(label);
                FXCard card = new FXCard(vbox, true);
                cards.add(card);
            }
            return cards;
        }
    
}
