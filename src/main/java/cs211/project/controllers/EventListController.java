package cs211.project.controllers;

import java.util.UUID;
import cs211.project.component.FXController;
import cs211.project.controls.FXCard;
import cs211.project.models.Event;
import cs211.project.models.EventList;
import cs211.project.services.Datasource;
import cs211.project.services.EventListFileDatasource;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

public class EventListController extends FXController  {
    private EventList modelList;
    private GridPane grid;
    private Datasource<EventList> datasource;

    @Override
    public void initialize(){
        datasource =  new EventListFileDatasource("data","EventLIst.csv");
        modelList = datasource.readData();
        Event ev1 = new Event(UUID.randomUUID().toString(),"Organizer Name01","Event Name01","Event Description01","location","2023-11-15 10:00","2023-11-20 15:00",100);
        modelList.addEvent(ev1);

        Platform.runLater(() -> {

            grid = (GridPane) root.lookup("#GridCard");

            int col = 0;
            int row = 0;
            for(Event model : modelList.getEvents()){
                HBox hbox = new HBox();
                Pane icon = new Pane();
                icon.setPrefSize(30,30);
                icon.setMaxSize(Region.USE_PREF_SIZE,Region.USE_COMPUTED_SIZE);
                icon.setStyle("-fx-background-color: #555453");

                VBox vbox = new VBox(5);
                VBox vbox2 = new VBox();
                Text text = new Text(model.getName());
                TextFlow textFlow = new TextFlow(text);
                textFlow.setPadding(new Insets(0,0,0,10));

                Label startDate = new Label(model.getStart().format(Event.formatter));
                Label location = new Label(model.getLocation());
                hbox.getChildren().addAll(icon,textFlow);
                vbox2.getChildren().addAll(startDate,location);
                vbox2.setPadding(new Insets(0,0,0,20));

                VBox vbox3 = new VBox();
                vbox3.setAlignment(Pos.CENTER_RIGHT);
                Label memberCurr = new Label(model.getMembers().getSize() + " / " + model.getMaxMember());
                vbox3.getChildren().add(memberCurr);
                vbox.getChildren().addAll(hbox,vbox2,vbox3);

                FXCard card = new FXCard(vbox,true);
                card.setFxCardId(model.getId());

                card.setOnCardClicked(event -> {
                    System.out.println("Event ID: " + card.getFxCardId());
                });

                if (col == 3) {
                    col = 0;
                    row++;
                }

                grid.add(card.getRoot(), col++, row);
            }
        });

        datasource.writeData(modelList);
    }
}
