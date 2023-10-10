package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXCard;
import javafx.animation.FillTransition;
import javafx.application.Platform;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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
        
        HBox title = new HBox();
        borderPane.setTop(title);
        title.setId("title");

        FXButton backButton = new FXButton("<");
        backButton.setId("backButton");

        title.setAlignment(Pos.CENTER_LEFT);
        title.setSpacing(15);
        
        Label lbltitle = new Label();
        lbltitle.setId("lbltitle");
        title.getChildren().add(backButton);
        title.getChildren().add(lbltitle);
        
        VBox main = new VBox();
        borderPane.setCenter(main);
        
        ScrollPane scrollPane = new ScrollPane();
        main.getChildren().add(scrollPane);
        scrollPane.setId("scrollPane");
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        scrollPane.setFitToWidth(true);
        
        
        StackPane stackPane = new StackPane();
        scrollPane.setContent(stackPane);
        stackPane.setId("stackPane");
        
        
        GridPane gridPane = new GridPane();
        
        
        gridPane.setId("gridPane");
        stackPane.getChildren().add(gridPane);
        
        ColumnConstraints col1 = createColumnConstraints(30, false, HPos.LEFT);
        ColumnConstraints col2 = createColumnConstraints(150, true, HPos.LEFT);
        ColumnConstraints col3 = createColumnConstraints(80, false, HPos.RIGHT);
        ColumnConstraints col4 = createColumnConstraints(150, true, HPos.RIGHT);
        ColumnConstraints col5 = createColumnConstraints(30, false, HPos.RIGHT);
        
        HBox messageBox = new HBox();
        messageBox.setId("messageBox");
        main.getChildren().add(messageBox);
        
        VBox.setMargin(messageBox, new Insets(10, 15, 10, 15));
        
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
                            change = Math.min(change, 150);
                            double newWriteBoxHeight = currentWriteBoxHeight + change;
                            writeBox.setPrefHeight(newWriteBoxHeight);
                        } else if (oldHeight > newHeight && newHeight <= 125) {
                            double newWriteBoxHeight = currentWriteBoxHeight + change;
                            writeBox.setPrefHeight(newWriteBoxHeight);
                            if (text.getText().isEmpty()) {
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
        
        
        FXCard sendBt = new FXCard(true);
        sendBt.setId("sentBt");
        HBox.setMargin(sendBt, new Insets(0, 0, 10, 0));
        messageBox.getChildren().add(sendBt);
        
        sendBt.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        SVGPath sendSVG = new SVGPath();
        StackPane.setMargin(sendBt, new Insets(15, 20, 20, 20));
        sendSVG.getStyleClass().add("send-svg");
        sendBt.setBody(sendSVG);
        sendSVG.setContent("M -4.668 5.1829 L 12.9224 13.0041 a 0.5672 0.5672 90 0 1 0.0486 1.0562 l -17.6346 7.9119 l 0 0 a 0.5672 0.5672 90 0 1 -0.7679 -0.706 L -3.3378 15.2547 L 6.1154 13.5776 L -3.3157 11.9004 L -5.4337 5.8889 a 0.5672 0.5672 90 0 1 0.7657 -0.706 Z");
        
        FillTransition fillTransition = new FillTransition(Duration.seconds(0.3), sendSVG);
        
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
        
        
        gridPane.getColumnConstraints().addAll(col1, col2, col3, col4, col5);
        
        HBox boxButton = new HBox();
        HBox.setHgrow(boxButton, Priority.ALWAYS);
        boxButton.setAlignment(Pos.TOP_RIGHT);
        
        
        Tooltip tooltip = new Tooltip("Hide Member List");
        tooltip.getStyleClass().add("tooltip");
        
        
        FXCard memberBt = new FXCard(true);
        Tooltip.install(memberBt, tooltip);
        
        boxButton.getChildren().add(memberBt);
        memberBt.setId("memberBt");
        
        memberBt.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        SVGPath memberSVG = new SVGPath();
        memberSVG.getStyleClass().add("member-svg");
        memberBt.setBody(memberSVG);
        memberSVG.setContent("M 10.6094 1.2078 c 1.1766 -1.9406 5.2141 -1.5422 5.2141 1.1953 v 0.8531 c 0 0.3828 -0.0141 0.3937 0.125 0.5938 c 0.1047 0.1531 0.1297 0.1703 0.1656 0.3578 c 0.0469 0.2438 0.05 0.4938 0.0531 0.75 c 0.0063 0.3984 -0.1453 0.5125 -0.3484 0.8359 l -0.8609 1.3734 c -0.2672 0.4281 -0.3094 0.6906 -0.2031 1.2312 c 0.2375 1.2047 3.4828 1.8828 4.4469 2.3109 v 2.2813 l -2.2719 0 v -0.7859 l -0.6266 -0.2781 c -0.2906 -0.1297 -0.6891 -0.2578 -1.1484 -0.4047 c -1.0875 -0.35 -2.6328 -0.8469 -2.6922 -1.1484 c -0.0297 -0.15 -0.0422 -0.2422 -0.0344 -0.2875 c 0.0047 -0.0297 0.0375" +
                " -0.0891 0.0969 -0.1859 l -0.0016 0 l 0.8578 -1.3687 l 0.0969 -0.1438 c 0.2516 -0.3672 0.4203 -0.6141 0.4125 -1.2641 c -0.0016 -0.1563 -0.0047 -0.3109 -0.0109 -0.4234 c -0.0094 -0.1672 -0.0266 -0.3359 -0.0594 -0.5063 V 6.1875 c -0.0688 -0.3578 -0.1172 -0.4453 -0.2734 -0.6688 l 0 -0.0844 h 0.0047 v -0.8531 c 0 -1.675 -1.0266 -2.7437 -2.3391 -3.2062 l 0 -0.0016 C 11.0156 1.3031 10.8141 1.2484 10.6094 1.2078 L 10.6094 1.2078 z M 0 16.8609 l 0 -2.0141 c 0.9641 -0.4281 4.5313 -1.375 4.7687 " +
                "-2.5797 c 0.1063 -0.5422 0.0641 -0.8031 -0.2031 -1.2312 l -0.8609 -1.3734 c -0.2016 -0.3219 -0.3531 -0.4375 -0.3484 -0.8359 c 0.0031 -0.2234 0.0063 -0.4453 0.0391 -0.6609 c 0.0406 -0.275 0.075 -0.2844 0.2188 -0.5047 c 0.0969 -0.1484 0.0859 -0.1938 0.0859 -0.5359 v -0.8531 c 0 -1.725 1.6031 -2.5219 3.0828 -2.3891 c 1.2703 0.1125 2.45 0.9094 2.45 2.3891 v 0.8531 c 0 0.3828 -0.0141 0.3937 0.125 0.5938 c 0.1047 0.1531 0.1297 0.1703 0.1656 0.3578 c 0.0469 0.2438 0.05 0.4938 0.0531 0.75 c 0.0063 0.3984 -0.1453 0.5125 -0.3484 0.8359 l -0.8609 1.3734 c -0.2672 0.4281 -0.3094 0.6906 " +
                "-0.2031 1.2312 c 0.2375 1.2047 3.4828 1.8828 4.4469 2.3109 v 2.2813 L 0 16.8609 L 0 16.8609 z M 7.6141 2.9656 c 1.4609 -1.4438 4.8828 -0.9063 4.8828 1.6141 v 0.8531 c 0 0.3844 -0.0141 0.3937 0.125 0.5938 c 0.1047 0.1531 0.1297 0.1703 0.1656 0.3578 c 0.0469 0.2438 0.05 0.4938 0.0531 0.75 c 0.0063 0.3984 -0.1453 0.5125 -0.3484 0.8359 l -0.8609 1.3734 c -0.2672 0.4281 -0.3094 0.6906 -0.2031 1.2312 c 0.2375 1.2047 3.4828 1.8828 4.4469 2.3109 v 2.2813 l -2.2109 0 v -1.2703 l -0.6266 -0.2781 c " +
                "-0.2906 -0.1297 -0.6891 -0.2578 -1.1484 -0.4047 c -1.0875 -0.35 -2.6328 -0.8469 -2.6922 -1.1484 c -0.0297 -0.1516 -0.0422 -0.2422 -0.0344 -0.2875 c 0.0047 -0.0297 0.0375 -0.0891 0.0969 -0.1859 l -0.0016 0 l 0.8578 -1.3687 l 0.0969 -0.1438 c 0.2516 -0.3672 0.4203 -0.6141 0.4125 -1.2641 c -0.0016 -0.1578 -0.0047 -0.3125 -0.0109 -0.4234 c -0.0094 -0.1672 -0.0266 -0.3359 -0.0594 -0.5063 v -0.0047 c -0.0688 -0.3578 -0.1172 -0.4453 -0.2734 -0.6688 l 0 -0.0844 h 0.0047 v -0.8531 c 0 -1 -0.3828 -1.7953 -0.9813 -2.3781 C 8.8422 3.4422 8.25 3.1328 7.6141 2.9656 L 7.6141 2.9656 z");
        
        FillTransition fillTransition2 = new FillTransition(Duration.seconds(0.3), memberSVG);
        
        fillTransition2.setFromValue(Color.rgb(0, 173, 181, 1));
        fillTransition2.setToValue(Color.rgb(0, 100, 100, 1));
        
        memberBt.setOnMouseEntered(e -> {
            fillTransition2.setRate(1.0);
            fillTransition2.play();
        });
        
        memberBt.setOnMouseExited(e -> {
            fillTransition2.setRate(-1.0);
            fillTransition2.play();
        });
        
        
        title.getChildren().add(boxButton);
        
        ScrollPane groupScroll = new ScrollPane();
        groupScroll.setId("groupScroll");
        
        VBox groupMembers = new VBox();
        groupScroll.setContent(groupMembers);
        groupMembers.setId("groupMembers");
        borderPane.setRight(groupScroll);
        
        memberBt.setOnMouseClicked(e -> {
            if (groupScroll.isVisible()) {
                tooltip.setText("Show member List");
                groupScroll.setVisible(false);
                groupScroll.setManaged(false);
            } else {
                tooltip.setText("Hide member List");
                groupScroll.setVisible(true);
                groupScroll.setManaged(true);
            }
        });
        
        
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
