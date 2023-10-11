package cs211.project.controls;

import cs211.project.models.Activity;
import cs211.project.models.collection.ActivityCollection;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import org.apache.commons.text.WordUtils;

import java.time.format.DateTimeFormatter;
import java.util.AbstractCollection;
import java.util.List;

public class FXAgendaPane extends ScrollPane {
    private Label lbMain;
    private VBox agendaBox;
    private FXCard dateSelected;
    private Separator sepSelected;
    private ActivityCollection activityCollection;
    
    public FXAgendaPane(ActivityCollection activityCollection) {
        this.activityCollection = activityCollection;
        agendaBox = new VBox(15);
        agendaBox.getStyleClass().add("agendaBox");
        
        List<List<Activity>> activitiesByStartDate;
        activitiesByStartDate = activityCollection.getActivitiesByStartDate();
        
        
        getStyleClass().add("sp");
        VBox menu = new VBox(30);
        menu.getStyleClass().add("menu");
        lbMain = new Label();
        
        
        setFitToWidth(true);
        
        VBox.setMargin(menu, new Insets(30));
        menu.setPadding(new Insets(20));
        setContent(menu);
        
        menu.getChildren().add(lbMain);
        
        ScrollPane sp = new ScrollPane();
        sp.setPadding(new Insets(10));
        sp.getStyleClass().add("sp");
        sp.setFitToHeight(true);
        VBox.setVgrow(sp, Priority.ALWAYS);
        menu.getChildren().add(sp);
        
        GridPane gp = new GridPane();
        gp.setPrefHeight(250);
        gp.setPadding(new Insets(10));
        gp.setHgap(20);
        sp.setContent(gp);
        
        
        int c = 0;
        for (List<Activity> activitiesOnStartDate : activitiesByStartDate) {
            Activity activityStart = activitiesOnStartDate.get(0);
            
            
            ColumnConstraints colMenu = new ColumnConstraints();
            colMenu.setFillWidth(true);
            colMenu.setHgrow(Priority.SOMETIMES);
            colMenu.setPrefWidth(140);
            
            VBox vb = new VBox(10);
            vb.setAlignment(Pos.CENTER);
            vb.setPadding(new Insets(20));
            VBox.setVgrow(vb, Priority.ALWAYS);
            
            Label day = new Label(WordUtils.capitalizeFully(String.valueOf(activityStart.getTime().getStart().getDayOfWeek())));
            Separator sep = new Separator();
            sep.getStyleClass().add("sepDate");
            Label month = new Label(WordUtils.capitalizeFully(String.valueOf(activityStart.getTime().getStart().getMonth())));
            Label dayOfMonth = new Label(WordUtils.capitalizeFully(String.valueOf(activityStart.getTime().getStart().getDayOfMonth())));
            dayOfMonth.getStyleClass().add("dayOfMonth");
            dayOfMonth.setAlignment(Pos.CENTER);
            dayOfMonth.setPrefSize(50, 50);
            
            Label time = new Label(activityStart.getTime().getStart().format(DateTimeFormatter.ofPattern("HH:mm")));
            vb.getChildren().addAll(day, sep, month, dayOfMonth, time);
            FXCard dayCard = new FXCard(vb, true);
            dayCard.getStyleClass().add("card");
            dayCard.setDropShadow();
            
            dayCard.setOnCardClicked(d -> selected(dayCard, sep, activitiesOnStartDate));
            
            gp.getColumnConstraints().add(colMenu);
            gp.add(dayCard, c++, 0);
            
            if(dateSelected == null){
                selected(dayCard, sep, activitiesOnStartDate);
            }
        }
        
        menu.getChildren().add(agendaBox);
    }
    
    public void selected(FXCard date, Separator sep, List<Activity> activities) {
        if (date == dateSelected) return;
        sep.getStyleClass().add("sepActivity");
        date.getStyleClass().add("cardSelected");
        if (dateSelected != null) {
            dateSelected.getStyleClass().remove("cardSelected");
            sepSelected.getStyleClass().remove("sepActivity");
        }
        dateSelected = date;
        sepSelected = sep;
        updateAgenda(activities);
    }
    
    public void updateAgenda(List<Activity> activities) {
        Activity activityStart = activities.get(0);
        String day = WordUtils.capitalizeFully(String.valueOf(activityStart.getTime().getStart().getDayOfWeek()));
        String month = WordUtils.capitalizeFully(String.valueOf(activityStart.getTime().getStart().getMonth()));
        String dayOfMonth = WordUtils.capitalizeFully(String.valueOf(activityStart.getTime().getStart().getDayOfMonth()));
        String timeDateStart = activityStart.getTime().getStart().format(DateTimeFormatter.ofPattern("HH:mm"));
        
        String timeDateEnd = activities.get(activities.size() - 1).getTime().getEnd().format(DateTimeFormatter.ofPattern("HH:mm"));
        lbMain.setText(day + " " + dayOfMonth + " " + month + " | " + timeDateStart + " - " + timeDateEnd);
        agendaBox.getChildren().clear();
        
        for (Activity activity : activities) {
            VBox activityBox = new VBox();
            FXCard card = new FXCard(activityBox, false);
            card.getStyleClass().add("box");
            activityBox.setPadding(new Insets(20));
            HBox hbox = new HBox(30);
            activityBox.getChildren().add(hbox);
            Separator sep = new Separator(Orientation.VERTICAL);
            sep.getStyleClass().add("sepActivity");
            hbox.getChildren().add(sep);
            
            
            VBox infoBox = new VBox();
            hbox.getChildren().add(infoBox);
            
            String timeStart = activity.getTime().getStart().format(DateTimeFormatter.ofPattern("HH:mm"));
            String timeEnd = activity.getTime().getEnd().format(DateTimeFormatter.ofPattern("HH:mm"));
            Label time = new Label(timeStart + " - " + timeEnd);
            Label name = new Label(activity.getName());
            Text description = new Text(activity.getDescription());
            TextFlow descriptionFlow = new TextFlow(description);
            
            infoBox.getChildren().addAll(time, name, descriptionFlow);
            
            agendaBox.getChildren().add(card);
        }
    }
}

