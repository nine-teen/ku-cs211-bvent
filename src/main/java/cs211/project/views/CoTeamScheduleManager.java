package cs211.project.views;

import cs211.project.component.FXController;
import cs211.project.component.FXView;
import cs211.project.controls.*;
import cs211.project.models.Activity;
import cs211.project.models.Event;
import cs211.project.models.Interval;
import cs211.project.models.User;
import cs211.project.services.FXComponentRouter;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class CoTeamScheduleManager extends FXView {
    @Override
    public void initialize() {
        super.initialize();
        setRoot(new HBox());
        getRoot().setId("co-team-schedule-manager");

        VBox headMemberBox = new VBox();
        headMemberBox.setAlignment(Pos.CENTER);

        VBox scheduleManage = new VBox();
        VBox memberManage = new VBox();


        Label memberHeadLabel = new Label("Member");
        memberHeadLabel.setId("member-head-label");

        headMemberBox.getChildren().add(memberHeadLabel);

        memberManage.getChildren().add(headMemberBox);

        memberManage.setId("member-manage");



        ScrollPane scheduleManageScrollPane = new ScrollPane();
        scheduleManage.getChildren().add(scheduleManageScrollPane);
        scheduleManageScrollPane.setFitToWidth(true);
        scheduleManageScrollPane.setFitToHeight(true);
        scheduleManageScrollPane.setId("schedule-manage-scroll-pane");

        ScrollPane memberManageScrollPane = new ScrollPane();
        memberManage.getChildren().add(memberManageScrollPane);
        memberManageScrollPane.setFitToWidth(true);
        memberManageScrollPane.setFitToHeight(true);
        memberManageScrollPane.setId("member-manage-scroll-pane");

        VBox showMember = new VBox();

        showMember.setId("show-member");
        showMember.setAlignment(Pos.TOP_CENTER);

        VBox showSchedule = new VBox();
        showSchedule.setAlignment(Pos.TOP_CENTER);
        showSchedule.setId("show-schedule");

        scheduleManageScrollPane.setContent(showSchedule);
        memberManageScrollPane.setContent(showMember);


        getRoot().getChildren().add(scheduleManage);
        getRoot().getChildren().add(memberManage);

    }


}
