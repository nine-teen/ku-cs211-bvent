package cs211.project.views;

import cs211.project.component.FXView;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CoTeamInformation extends FXView {
    public void initialize() {
        super.initialize();
        setRoot(new HBox());
        getRoot().setId("co-team-information");

        VBox headMemberBox = new VBox();
        headMemberBox.setAlignment(Pos.CENTER);

        VBox joinOrChatBox = new VBox();
        joinOrChatBox.setAlignment(Pos.CENTER);
        joinOrChatBox.setId("join-or-chat-vbox");

        VBox scheduleManage = new VBox();
        VBox memberManage = new VBox();


        Label memberHeadLabel = new Label("Member");
        memberHeadLabel.setId("member-head-label");

        Label joinLabel = new Label("Join");
        joinLabel.setId("join-label");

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
        memberManage.getChildren().add(joinOrChatBox);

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
