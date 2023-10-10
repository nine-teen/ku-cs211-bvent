package cs211.project.views;

import cs211.project.component.FXView;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class EventScheduleManager extends FXView {

    @Override
    public void initialize() {
        setRoot(new HBox());
        getRoot().setId("event-schedule-manager");

        VBox headMemberBox = new VBox();
        headMemberBox.setAlignment(Pos.CENTER);

        VBox scheduleManage = new VBox();
        scheduleManage.setAlignment(Pos.TOP_CENTER);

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
