package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXCard;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.models.CoTeam;
import cs211.project.models.Event;
import cs211.project.services.FXComponentRouter;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.util.UUID;

public class CoTeamManagerController extends FXController {
    private boolean state = true;
    public FXCard createFXCard(CoTeam coTeam, Event event){
        FXCard card = new FXCard();
        HBox baseCard = new HBox();
        HBox nameCoTeamBox = new HBox();
        HBox maxNumAndEditBox = new HBox();
        maxNumAndEditBox.setAlignment(Pos.BASELINE_RIGHT);
        HBox.setHgrow(maxNumAndEditBox,Priority.ALWAYS);
        Label nameCoTeam = new Label(coTeam.getName());
        Integer maxNum = coTeam.getMaxMember();
        Integer currentMember = coTeam.getCoTeamUser().getSize();
        String maxNumString = maxNum.toString();
        String currentMemberString = currentMember.toString();
        Label maxNumAndEdit = new Label(currentMemberString + "/" + maxNumString);

        nameCoTeamBox.getChildren().add(nameCoTeam);
        maxNumAndEditBox.getChildren().add(maxNumAndEdit);
        baseCard.getChildren().add(nameCoTeamBox);
        baseCard.getChildren().add(maxNumAndEditBox);

        card.getChildren().add(baseCard);
        card.getStyleClass().add("team-card");

        return  card;

    }


    public FXCard createFXCardEditVer(CoTeam coTeam, Event event, VBox showTeam){
        FXCard card = new FXCard();
        HBox baseCard = new HBox();
        HBox nameCoTeamBox = new HBox();
        HBox maxNumAndEditBox = new HBox();
        Text iconDeleted = GlyphsDude.createIcon(FontAwesomeIcon.TRASH, "1em");

        FXButton saveButton = new FXButton("Save");
        FXButton deleted = new FXButton("",iconDeleted,Status.DANGER);
        deleted.setId("deleted-button");
        maxNumAndEditBox.setAlignment(Pos.BASELINE_RIGHT);
        HBox.setHgrow(maxNumAndEditBox,Priority.ALWAYS);
        TextField textFieldName = new TextField();
        textFieldName.setText(coTeam.getName());
        Integer maxNum = coTeam.getMaxMember();
        Integer currentMember = coTeam.getCoTeamUser().getSize();
        String maxNumString = maxNum.toString();
        String currentMemberString = currentMember.toString();
        Label maxNumAndEdit = new Label(currentMemberString + "/" + maxNumString);


        nameCoTeamBox.getChildren().add(textFieldName);
        nameCoTeamBox.getChildren().add(saveButton);
        maxNumAndEditBox.getChildren().add(maxNumAndEdit);
        baseCard.getChildren().add(nameCoTeamBox);
        baseCard.getChildren().add(maxNumAndEditBox);
        baseCard.getChildren().add(deleted);

        card.getChildren().add(baseCard);
        card.getStyleClass().add("team-card");



        saveButton.setOnMouseClicked(mouseEvent -> {
            coTeam.setName(textFieldName.getText());
            saveButton.setStatus(Status.SUCCESS);
        });

        deleted.setOnMouseClicked(mouseEvent -> {
            VBox warning = new VBox();
            warning.setId("warningPop");
            HBox exitBar = new HBox();
            exitBar.setId("exit-bar");
            VBox warningBox = new VBox();
            VBox.setVgrow(warningBox,Priority.ALWAYS);
            warningBox.setSpacing(30);
            warning.getProperties().put("completed", true);

            warningBox.setAlignment(Pos.CENTER);
            HBox.setHgrow(exitBar,Priority.ALWAYS);
            exitBar.setAlignment(Pos.BASELINE_RIGHT);

            HBox confirmButtonBox = new HBox();
            confirmButtonBox.setSpacing(60);

            confirmButtonBox.setAlignment(Pos.CENTER);

            String nameCoTeam = coTeam.getName();

            Label warningLabel = new Label("Do you want to deleted " + nameCoTeam +" team?");

            FXButton exitButton = new FXButton("x");
            exitButton.setId("exit-button");

            FXButton yesButton = new FXButton("Yes",Status.DEFAULT);
            yesButton.setId("yes-button");

            FXButton noButton = new FXButton("No",Status.DANGER);
            noButton.setId("no-button");

            confirmButtonBox.getChildren().add(yesButton);
            confirmButtonBox.getChildren().add(noButton);

            warningBox.getChildren().add(warningLabel);

            warningBox.getChildren().add(confirmButtonBox);

            exitBar.getChildren().add(exitButton);
            warning.getChildren().add(exitBar);
            warning.getChildren().add(warningBox);

            exitButton.setOnMouseClicked(mouseEvent1 -> {
                FXComponentRouter.pop();
            });

            yesButton.setOnMouseClicked(mouseEvent1 -> {
                showTeam.getChildren().remove(card);
                event.getCoTeams().removeCoTeam(coTeam);
                FXComponentRouter.pop();

            });

            noButton.setOnMouseClicked(mouseEvent1 -> {
                FXComponentRouter.pop();
            });

            FXComponentRouter.push(warning);


        });



        return  card;

    }


    @Override
    public void initialize() {
        Platform.runLater(() -> {
            VBox showTeam = (VBox) getRoot().lookup("#show-team");
            showTeam.getChildren().clear();

            FXTextField nameTextField = (FXTextField) getRoot().lookup("#team-name-text-field");
            FXTextField maxMemberTextField = (FXTextField) getRoot().lookup("#max-member-text-field");

            FXButton done = (FXButton) getRoot().lookup("#done-button");
            FXButton editButton = (FXButton) getRoot().lookup("#edit-button");

            FXButton backToEventManager = (FXButton) getRoot().lookup("#back-to-event-manager");

            Event event = new Event("101","Somchai","Event","Swimmng","Pool",5);
            event.addCoTeam(new CoTeam("popo","010",event.getId(),5));
            event.addCoTeam(new CoTeam("pope","011",event.getId(),5));
            event.addCoTeam(new CoTeam("popu","111",event.getId(),10));

            for(CoTeam coTeam:event.getCoTeams().getCoTeams()){
                FXCard tempCard = createFXCard(coTeam,event);
                showTeam.getChildren().add(tempCard);
            }




            done.setOnMouseClicked(mouseEvent -> {
                if (state) {
                    Integer maxMem = Integer.parseInt(maxMemberTextField.getTextField().getText());
                    UUID id = UUID.randomUUID();

                    CoTeam coTeam = new CoTeam(nameTextField.getTextField().getText(),id.toString(), event.getId(), maxMem);
                    FXCard card = createFXCard(coTeam,event);
                    int tempNum = event.getCoTeams().getSize();
                    event.addCoTeam(coTeam);
                    if(tempNum != event.getCoTeams().getSize()){
                        showTeam.getChildren().add(card);
                    }

                }

            });

            editButton.setOnMouseClicked(mouseEvent -> {
                showTeam.getChildren().clear();

                if(state){
                    for(CoTeam coTeam:event.getCoTeams().getCoTeams()){
                        FXCard card = createFXCardEditVer(coTeam,event,showTeam);
                        showTeam.getChildren().add(card);
                        editButton.setStatus(Status.DANGER);
                    }

                    state = false;
                }else{
                    for(CoTeam coTeam:event.getCoTeams().getCoTeams()){
                        FXCard tempCard = createFXCard(coTeam,event);
                        showTeam.getChildren().add(tempCard);
                        editButton.setStatus(Status.DEFAULT);
                    }

                    state = true;

                }

            });

            backToEventManager.setOnMouseClicked(mouseEvent -> {
                FXComponentRouter.set("eventManager", FXComponentRouter.Layout.CENTER);
            });







            
        });
    }


}
