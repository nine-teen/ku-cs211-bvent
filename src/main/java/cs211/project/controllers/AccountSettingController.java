package cs211.project.controllers;

import cs211.project.component.FXController;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import cs211.project.cs211661project.BVent;
import cs211.project.models.*;
import cs211.project.models.collection.*;
import cs211.project.services.CSVReader;
import cs211.project.services.CSVWriter;
import cs211.project.services.FXComponentRouter;
import cs211.project.services.FXUtils;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;
import org.glavo.png.javafx.PNGJavaFXUtils;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class AccountSettingController extends FXController {
    private Label idLabel;
    private FXButton saveButton;
    private FXButton deleteButton;
    private FXTextField displayNameField;
    private FXTextField firstNameField;
    private FXTextField lastNameField;
    private  FXButton editPhoto;
    private Rectangle icon;

    @Override
    public void initialize() {
        super.initialize();
        idLabel = (Label) getRoot().lookup("#idLabel");
        idLabel.setText("Test");
        displayNameField = (FXTextField) getRoot().lookup("#displayNameField");
        firstNameField = (FXTextField) getRoot().lookup("#firstNameField");
        lastNameField = (FXTextField) getRoot().lookup("#lastNameField");
        saveButton = (FXButton) getRoot().lookup("#saveButton");
        deleteButton = (FXButton) getRoot().lookup("#deleteButton");
        editPhoto = (FXButton) getRoot().lookup("#editPhotoButton");
        icon = (Rectangle) getRoot().lookup("#icon");

        displayNameField.reset();
        firstNameField.reset();
        lastNameField.reset();

        UserCollection userCollection = new UserCollection();
        CSVReader<User> userCSVReader;
        try {

            userCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUser());
            userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
            userCSVReader.exportAll(User::new, userCollection);
            if (BVent.getProperty().getUsername() != null) {
                boolean check = true;
                User user = userCollection.find(BVent.getProperty().getUsername());
                if (user != null) {
                    DirectoryStream<Path> initial = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getUser()));
                    for(Path path:initial){
                        if (path.getFileName().toString().split("\\.")[0].equals(user.getId())){
                            Image image = new Image(path.toUri().toString());
                            icon.setFill(new ImagePattern(image));
                            check = false;
                        }
                    }
                    if(check){
                        Image image = new Image(FXUtils.getDefaultImagePath().getDefaultUser());
                        icon.setFill(new ImagePattern(image));
                    }

                    editPhoto.setOnMouseClicked(mouseEvent -> {
                        FileChooser fileChooser = new FileChooser();
                        fileChooser.setTitle("Photo");
                        fileChooser.setInitialDirectory(new File("C:\\"));
                        fileChooser.getExtensionFilters().addAll((new FileChooser.ExtensionFilter("GIF image","*.gif")),(new FileChooser.ExtensionFilter("JPG image","*.jpg")),(new FileChooser.ExtensionFilter("PNG image","*.png")));
                        File file = fileChooser.showOpenDialog(FXComponentRouter.getStage());
                        if(file != null){
                            Image image = new Image(file.getPath());
                            icon.setFill(new ImagePattern(image));
                            String[] path = file.getPath().split("\\.");

                            File output = new File(FXUtils.getDefaultImagePath().getUser()+user.getId()+"."+path[1]);
                            output.getParentFile().mkdirs();
                            try {
                                DirectoryStream<Path> stream = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getUser()));
                                for (Path entry : stream) {
                                    if (entry.getFileName().toString().split("\\.")[0].equals(user.getId()))
                                        Files.delete(entry);
                                }
                                Files.copy(file.toPath(),output.toPath(), StandardCopyOption.REPLACE_EXISTING);
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }

                        }

                    });

                    setPrompt(user);
                    saveButton.setOnAction(e ->{
                        user.setFirstName(firstNameField.getTextField().getText());
                        user.setLastName(lastNameField.getTextField().getText());
                        try {
                            CSVWriter<User> userCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUser());
                            userCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
                            userCSVWriter.writeAll(userCollection);
                            userCSVWriter.close();

                            FXComponentRouter.set("event", FXComponentRouter.Layout.CENTER);
                        } catch (IOException ex) {
                            throw new RuntimeException(ex);
                        }

                    });


                    deleteButton.setOnAction(e ->{
                        VBox waringPane = new VBox(20);
                        waringPane.setId("warningPane");
                        waringPane.getProperties().put("completed", true);
                        Label label = new Label("Are you sure you want to delete your account?");
                        waringPane.getChildren().add(label);

                        HBox hBox = new HBox(20);
                        hBox.setId("barButton");
                        waringPane.getChildren().add(hBox);
                        FXButton yesButton = new FXButton("Yes");
                        hBox.getChildren().add(yesButton);
                        FXButton noButton = new FXButton("No", Status.DANGER);
                        hBox.getChildren().add(noButton);


                        yesButton.setOnAction(event -> {
                            CSVWriter<User> userCSVWriter;
                            try {
                                userCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUser());
                                userCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());
                                userCollection.remove(user);
                                userCSVWriter.writeAll(userCollection);
                                userCSVWriter.close();

                                CSVReader<UserEvent> userEventCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserEvent());
                                userEventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserEventCSVFields());
                                UserEventCollection userEventCollection = new UserEventCollection();
                                userEventCSVReader.exportAll(UserEvent::new, userEventCollection);
                                userEventCSVReader.close();

                                CSVWriter<UserEvent> userEventCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUserEvent());
                                userEventCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserEventCSVFields());
                                UserEventCollection forWrite = new UserEventCollection();
                                forWrite.addAll(userEventCollection.getModelUnmodifiable().stream().filter(userEvent -> !userEvent.getId().getUsername().equals(user.getUsername())).toList());
                                userEventCSVWriter.writeAll(forWrite);
                                userEventCSVWriter.close();

                                CSVReader<UserCoTeam> userCoTeamCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
                                userCoTeamCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
                                UserCoTeamCollection userCoTeamCollection = new UserCoTeamCollection();
                                userCoTeamCSVReader.exportAll(UserCoTeam::new, userCoTeamCollection);
                                userCoTeamCSVReader.close();

                                CSVWriter<UserCoTeam> userCoTeamCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUserCoTeam());
                                userCoTeamCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCoTeamCSVFields());
                                UserCoTeamCollection forWrite2 = new UserCoTeamCollection();
                                forWrite2.addAll(userCoTeamCollection.getModelUnmodifiable().stream().filter(userCoTeam -> !userCoTeam.getId().getUsername().equals(user.getUsername())).toList());
                                userCoTeamCSVWriter.writeAll(forWrite2);
                                userCoTeamCSVWriter.close();


                                UserBlackListCollection userBlackListCollection = new UserBlackListCollection();
                                CSVReader<UserBlackList> userBlackListCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getUserBlackList());
                                userBlackListCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserBlackListCSVFields());
                                userBlackListCSVReader.exportAll(UserBlackList::new, userBlackListCollection);
                                userBlackListCSVReader.close();

                                UserBlackListCollection forWrite19 = new UserBlackListCollection();
                                forWrite19.addAll(userBlackListCollection.getModelUnmodifiable().stream().filter(userBlackList -> !userBlackList.getId().getUsername().equals(user.getUsername())).toList());


                                CSVWriter<UserBlackList> userBlackListCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getUserBlackList());
                                userBlackListCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserBlackListCSVFields());
                                userBlackListCSVWriter.writeAll(forWrite19);
                                userBlackListCSVWriter.close();


                                CSVReader<Event> eventCSVReader = new CSVReader<>(FXUtils.getDefaultDataSourcePath().getEvent());
                                eventCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());
                                EventCollection eventCollection = new EventCollection();
                                eventCSVReader.exportAll(Event::new, eventCollection);
                                eventCSVReader.close();

                                eventCollection.getModelUnmodifiable().stream().filter(event1 -> event1.getUsername().equals(user.getUsername())).forEach(event1 -> {
                                    event1.setUsername("");
                                    event1.setCancelled(true);
                                });
                                CSVWriter<Event> eventCSVWriter = new CSVWriter<>(FXUtils.getDefaultDataSourcePath().getEvent());
                                eventCSVWriter.getFields().addAll(FXUtils.getDefaultModelCsvField().getEventCSVFields());
                                eventCSVWriter.writeAll(eventCollection);
                                eventCSVWriter.close();


                                try {
                                    DirectoryStream<Path> stream = Files.newDirectoryStream(Path.of(FXUtils.getDefaultImagePath().getUser()));
                                    for (Path entry : stream) {
                                        if (entry.getFileName().toString().split("\\.")[0].equals(user.getId()))
                                            Files.delete(entry);
                                    }
                                } catch (IOException ee) {
                                    throw new RuntimeException(ee);
                                }

                                BVent.getProperty().setUsername(null);
                                FXComponentRouter.pop();
                                FXComponentRouter.set("sideNavMenu", FXComponentRouter.Layout.LEFT);
                                FXComponentRouter.set("event", FXComponentRouter.Layout.CENTER);
                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            }
                        });


                        noButton.setOnAction(event -> {
                            FXComponentRouter.pop();
                        });








                        FXComponentRouter.push(waringPane);

                    });
                }
            }

            userCSVReader.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        userCSVReader.getFields().addAll(FXUtils.getDefaultModelCsvField().getUserCSVFields());




    }
    
    private void setPrompt(User user){
        displayNameField.setText(user.getUsername());
        firstNameField.setText(user.getFirstName());
        lastNameField.setText(user.getLastName());
    }
}
