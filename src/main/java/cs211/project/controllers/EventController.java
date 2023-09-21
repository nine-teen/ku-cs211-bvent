package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXCard;
import cs211.project.models.Event;
import cs211.project.models.EventList;
import cs211.project.services.Datasource;
import cs211.project.services.EventListFileDatasource;
import cs211.project.services.FXComponentRouter;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

public class EventController extends FXController  {
    private EventList modelList;
    private GridPane grid;
    private Datasource<EventList> datasource;
    @Override
    public void initialize(){
        super.initialize();
        datasource =  new EventListFileDatasource("data","EventList.csv");
        modelList = datasource.readData();


            grid = (GridPane) getRoot().lookup("#gridCard");

            int col = 0;
            int row = 0;
            for(Event model : modelList.getEvents()){
                Pane icon = new Pane();
                icon.setPrefHeight(150);
                icon.setStyle("-fx-background-color: #555453;" +
                        "-fx-background-radius: 8 8 0 0");

                VBox vbox = new VBox(5);
                VBox vbox2 = new VBox(5);
                vbox2.setPadding(new Insets(15));
                Text text1 = new Text(model.getName());
                Text text2 = new Text(model.getOrganizerName());
                TextFlow textFlow = new TextFlow(text1);
                TextFlow textFlow2 = new TextFlow(text2);

                Label startDate = new Label(model.getStart().format(Event.formatter));
                Label location = new Label(model.getLocation());

                VBox vbox3 = new VBox();
                vbox3.setAlignment(Pos.CENTER_RIGHT);
                Label memberCurr = new Label(model.getMembers().getSize() + " / " + model.getMaxMember());
                vbox3.getChildren().add(memberCurr);

                vbox2.getChildren().addAll(textFlow,startDate,location,textFlow2,vbox3);
                vbox.getChildren().addAll(icon,vbox2);

                FXCard card = new FXCard(vbox,true);
                card.setDropShadow();
                card.setPrefHeight(380);
                card.setFxCardId(model.getId());

                card.setOnCardClicked(event -> {
                    ScrollPane scrollPane = new ScrollPane();
                    scrollPane.setFitToWidth(true);
                    scrollPane.setFitToHeight(true);
                    scrollPane.getProperties().put("completed", true);
                    scrollPane.setId("detailScrollpane");
                    StackPane.setMargin(scrollPane, new Insets(50, 180, 50, 180));
                    
                    VBox details = new VBox();
                    details.setId("details");
                    scrollPane.setContent(details);

                    Pane iconDatail = new Pane();
                    details.getChildren().add(iconDatail);
                    iconDatail.setPrefHeight(230);
                    iconDatail.setStyle("-fx-background-color: #555453;" +
                            "-fx-background-radius: 8 8 0 0");
                    
                    FXComponentRouter.push(scrollPane);
                });

                if (col == 3) {
                    col = 0;
                    row++;
                }

                grid.add(card, col++, row);
            }

        datasource.writeData(modelList);
    }
    
}
