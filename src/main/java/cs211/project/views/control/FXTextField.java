package cs211.project.views.control;

import cs211.project.component.FXView;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class FXTextField extends FXView {

    private final Label label = new Label();
    private final TextField textField = new TextField();
    private final VBox textFieldBar = new VBox();

    public FXTextField(String text){
        label.setText(text);
        textFieldBar.getChildren().add(label);
        textFieldBar.getChildren().add(textField);
        textField.getStyleClass().add("text-field");
        textFieldBar.getStyleClass().add("text-field-bar");
        root.getChildren().add(textFieldBar);
        root.getStyleClass().add("fx-text-field");

        textFieldBar.setSpacing(10);

    }

    public void setInputPrompt(String text){
        textField.setPromptText(text);
    }


}
