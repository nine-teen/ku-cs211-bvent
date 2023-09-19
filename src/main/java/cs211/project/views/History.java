package cs211.project.views;

import java.util.ArrayList;
import java.util.List;

import cs211.project.component.FXView;
import cs211.project.controls.FXCardGridView;
import cs211.project.controls.FXHistoryCard;
import cs211.project.controls.FXHistoryCard.State;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class History extends FXView {
//
//    @Override
//    public void initialize() {
//        super.initialize();
//        getRoot().setId("HistoryView");
//        main = createMainVBox();
//        main.setId("MainView");
//        textField.setId("TextFieldSearch");
//        getRoot().getChildren().add(main);
//    }
//
//    @Override
//    protected GridPane createGridPane() {
//        grid = new GridPane();
//        grid.setId("GridCard");
//        grid.setPadding(new Insets(0, 10, 0, 0));
//        grid.getColumnConstraints().addAll(createColumnConstraints());
//        grid.setHgap(30);
//        grid.setVgap(30);
//
//        List<FXHistoryCard> cards = createFXCards();
//        int col = 0;
//        int row = 0;
//
//        for (FXHistoryCard card : cards) {
//            if (col == 3) {
//                col = 0;
//                row++;
//            }
//            grid.add(card.getRoot(), col++, row);
//        }
//
//        VBox.setMargin(grid, new Insets(30, 0, 0, 0));
//        return grid;
//    }
//
//    private List<FXHistoryCard> createFXCards() {
//        List<FXHistoryCard> cards = new ArrayList<>();
//        for (int i = 0; i < 100; i++) {
//            VBox vbox = new VBox();
//            Label label = new Label("History " + (i + 1));
//            vbox.setPrefSize(100, 100);
//            vbox.getChildren().add(label);
//            FXHistoryCard card = new FXHistoryCard(vbox, true, State.DONE);
//            cards.add(card);
//        }
//        return cards;
//    }
}
