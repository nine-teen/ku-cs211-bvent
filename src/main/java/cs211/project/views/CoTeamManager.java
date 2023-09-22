package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXTextField;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class CoTeamManager extends FXView {
    @Override
    public void initialize() {
        VBox root = new VBox();
        root.setId("co-team-manager");

        setRoot(root);

        //box

        HBox editTeamBar = new HBox();
        editTeamBar.setId("edit-team-bar");
        editTeamBar.setSpacing(10);
        editTeamBar.setAlignment(Pos.BASELINE_RIGHT);
        HBox.setHgrow(editTeamBar,Priority.ALWAYS);

        VBox showTeamBox = new VBox();
        showTeamBox.setId("show-team-box");

        HBox showTeamHBox = new HBox();
        showTeamHBox.setId("show-team-hbox");
        showTeamHBox.setAlignment(Pos.CENTER);
        HBox.setHgrow(showTeamHBox,Priority.ALWAYS);

        VBox showTeam = new VBox();
        showTeam.setId("show-team");

        HBox editButtonBar = new HBox();
        editButtonBar.setAlignment(Pos.BASELINE_LEFT);
        editButtonBar.setId("edit-button-bar");
        HBox.setHgrow(editButtonBar,Priority.ALWAYS);
        editButtonBar.setSpacing(10);

        VBox backButtonBar = new VBox();
        backButtonBar.setId("back-button-bar");
        backButtonBar.setAlignment(Pos.BASELINE_LEFT);

        HBox editBar = new HBox();
        editBar.setId("edit-bar");


        //button

        FXButton backButton = new FXButton("Back to event manager");
        backButton.setId("back-to-event-manager");

        FXButton editButton = new FXButton("Edit");
        editButton.setId("edit-button");


        FXButton doneButton = new FXButton("Done");
        doneButton.setId("done-button");
        backButtonBar.getChildren().add(backButton);

        //textField

        FXTextField teamNameTextField = new FXTextField("Name");
        teamNameTextField.setId("team-name-text-field");
        FXTextField maxMemberTextField = new FXTextField("Max member");
        maxMemberTextField.setId("max-member-text-field");

        //scrollPane

        ScrollPane showTeamScrollPane = new ScrollPane();
        showTeamScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        showTeamScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        showTeamScrollPane.setFitToWidth(true);
        showTeamScrollPane.setFitToHeight(true);
        showTeamScrollPane.setId("show-team-scroll-pane");

        showTeamScrollPane.setContent(showTeam);

        //label

        Label headCoTeamManager = new Label("Co-team");
        headCoTeamManager.setId("co-team-label");

        //add


        showTeamBox.getChildren().add(showTeamScrollPane);

        editTeamBar.getChildren().add(teamNameTextField);
        editTeamBar.getChildren().add(maxMemberTextField);


        editButtonBar.getChildren().add(doneButton);
        editButtonBar.getChildren().add(editButton);

        editBar.getChildren().add(editTeamBar);
        editBar.getChildren().add(editButtonBar);

        showTeamHBox.getChildren().add(showTeamBox);



        root.getChildren().add(headCoTeamManager);
        root.getChildren().add(editBar);
        root.getChildren().add(showTeamHBox);
        root.getChildren().add(backButtonBar);


    }

}
