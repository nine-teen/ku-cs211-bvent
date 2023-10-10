package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.services.FXComponentRouter;
import javafx.animation.FillTransition;
import javafx.application.Platform;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Text;
import javafx.util.Duration;


public class Chat extends FXView {
    @Override
    public void initialize() {
        super.initialize();
        getRoot().setId("mainChat");
        BorderPane borderPane = new BorderPane();
        
        VBox title = new VBox();
        borderPane.setTop(title);
        title.setId("title");
        
        Label lbltitle = new Label();
        lbltitle.setId("lbltitle");
        title.getChildren().add(lbltitle);
        
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setId("scrollPane");
        borderPane.setCenter(scrollPane);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        scrollPane.setFitToWidth(true);
        
        StackPane stackPane = new StackPane();
        stackPane.setId("stackPane");
        scrollPane.setContent(stackPane);
        
        
        
        GridPane gridPane = new GridPane();
        
        
        scrollPane.vvalueProperty().bind(gridPane.heightProperty());
        gridPane.setId("gridPane");
        stackPane.getChildren().add(gridPane);
        
        ColumnConstraints col1 = createColumnConstraints(30, false, HPos.LEFT);
        ColumnConstraints col2 = createColumnConstraints(150, true, HPos.LEFT);
        ColumnConstraints col3 = createColumnConstraints(80, false, HPos.RIGHT);
        ColumnConstraints col4 = createColumnConstraints(150, true, HPos.RIGHT);
        ColumnConstraints col5 = createColumnConstraints(30, false, HPos.RIGHT);
        
        HBox messageBox = new HBox();
        messageBox.setId("messageBox");
        borderPane.setBottom(messageBox);
        
        BorderPane.setMargin(messageBox, new Insets(10,15,10,15));
        
        HBox writeBox = new HBox();
        HBox.setHgrow(writeBox, Priority.ALWAYS);
        messageBox.getChildren().add(writeBox);
        writeBox.setId("writeBox");
        
        
        TextArea textArea = new TextArea();
        textArea.setId("textArea");
        
       Thread thread = new Thread(() -> {
           try {
               Thread.sleep(100);
               Platform.runLater(() -> {
                   Text text = (Text) textArea.lookup(".text");
                   text.layoutBoundsProperty().addListener((observable, oldValue, newValue) -> {
                       double oldHeight = oldValue.getHeight();
                       double newHeight = newValue.getHeight();
                       double currentWriteBoxHeight = writeBox.getPrefHeight();
                       double change = (newHeight - oldHeight);
                       if (oldHeight < newHeight && currentWriteBoxHeight <= 150) {
                           change = Math.min(change,150);
                           double newWriteBoxHeight = currentWriteBoxHeight + change;
                           writeBox.setPrefHeight(newWriteBoxHeight);
                       } else if (oldHeight > newHeight && newHeight <= 125) {
                           double newWriteBoxHeight = currentWriteBoxHeight + change;
                           writeBox.setPrefHeight(newWriteBoxHeight);
                           if(text.getText().isEmpty()){
                               writeBox.setPrefHeight(45);
                           }
                       }
                   });
               });
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }

       });

        HBox.setHgrow(textArea, Priority.ALWAYS);
        writeBox.getChildren().add(textArea);
        textArea.setWrapText(true);
        textArea.setId("textArea");
        
        
        
        Pane sendBt = new Pane();
        sendBt.setId("sentBt");
        HBox.setMargin(sendBt, new Insets(0,0,10,0));
        messageBox.getChildren().add(sendBt);
        
        sendBt.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        SVGPath sentSVG = new SVGPath();
        StackPane.setMargin(sendBt, new Insets(15, 20, 20, 20));
        sentSVG.getStyleClass().add("sent-svg");
        sendBt.getChildren().add(sentSVG);
        sentSVG.setContent("M -4.668 5.1829 L 12.9224 13.0041 a 0.5672 0.5672 90 0 1 0.0486 1.0562 l -17.6346 7.9119 l 0 0 a 0.5672 0.5672 90 0 1 -0.7679 -0.706 L -3.3378 15.2547 L 6.1154 13.5776 L -3.3157 11.9004 L -5.4337 5.8889 a 0.5672 0.5672 90 0 1 0.7657 -0.706 Z");
        
        FillTransition fillTransition = new FillTransition(Duration.seconds(0.3), sentSVG);
        
        fillTransition.setFromValue(Color.rgb(0, 173, 181, 1));
        fillTransition.setToValue(Color.rgb(0, 100, 100, 1));
        
        sendBt.setOnMouseEntered(e -> {
            fillTransition.setRate(1.0);
            fillTransition.play();
        });
        
        sendBt.setOnMouseExited(e -> {
            fillTransition.setRate(-1.0);
            fillTransition.play();
        });
        
        sendBt.setOnMouseClicked(e -> {
            FXComponentRouter.pop();
            scrollPane.getProperties().put("completed", false);
        });
        
        gridPane.getColumnConstraints().addAll(col1, col2, col3, col4, col5);
        getRoot().getChildren().add(borderPane);
    }
    
    public ColumnConstraints createColumnConstraints(double min, boolean maxWidth, HPos pos) {
        ColumnConstraints col = new ColumnConstraints();
        col.setFillWidth(false);
        col.setHgrow(Priority.SOMETIMES);
        col.setMinWidth(min);
        col.setPrefWidth(min);
        col.setHalignment(pos);
        
        if (!maxWidth) {
            col.setMaxWidth(min);
        }
        
        return col;
    }
    
}
