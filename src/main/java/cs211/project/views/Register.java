package cs211.project.views;

import cs211.project.component.FXView;
import cs211.project.controls.FXButton;
import cs211.project.controls.FXPasswordField;
import cs211.project.controls.FXTextField;
import cs211.project.controls.Status;
import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Text;

public class Register extends FXView {
    @Override
    public void initialize() {
        super.initialize();
        setRoot(new HBox());
        getRoot().setId("register");

        VBox leftBar = new VBox();
        leftBar.setId("leftBar");

        HBox nameBar = new HBox();
        nameBar.setId("nameBar");
        nameBar.setSpacing(10);

        VBox textFieldBar = new VBox();
        textFieldBar.setId("textFieldBar");
        textFieldBar.setSpacing(20);

        VBox logoBox = new VBox();
        logoBox.setId("logoBox");


        Label registerText = new Label("Register");
        registerText.setId("registerText");

        Label announceText = new Label("Please enter your information.");
        announceText.setId("announceText");

        Label logoText = new Label("BVent");
        logoText.setId("logoText");

        SVGPath logo = new SVGPath();
        logo.setContent("M 163.9933 11.475 c -0.6381 -1.0025 -1.6535 -1.709 -2.8189 -1.9596 L 116.948 0.0991 c -2.3699 -0.5078 -4.7065 0.9829 -5.2537 3.3459 l -2.3692 10.334 c -0.2671 1.1618 -0.0585 2.3762 0.5793 3.3816 c 0.6443 1.0025 1.6597 1.7057 2.8249 1.953 l 10.9886 2.3435 c -9.9207 34.1403 -59.2836 49.558 -105.802 44.4089 c -7.1216 -0.7875 -11.9194 3.2712 -13.0587 8.3912 c -2.0181 9.0549 7.4212 22.6634 29.1505 26.4553 c 9.1854 1.6015 28.0763 0.5403 38.3359 -3.779 c -10.7999 10.2593 -33.3885 19.8871 -42.0139 23.067 c -20.5903 7.5968 -16.5607 32.1936 19.607 31.2983 c 18.3117 -0.4556 41.2844 -9.5366 61.0609 -31.3634 c -2.4082 8.1598 -5.2857 16.8731 -8.6643 26.0192 c -6.8093 18.4356 5.989 34.4395 29.4693 13.228 c 21.3517 -19.2884 30.1659 -59.5508 18.8257 -96.8027 c -3.131 -10.2818 -7.4993 -23.5028 -5.7093 -36.4084 l 12.0301 2.5646 c 2.3699 0.5045 4.713 -0.9829 5.2537 -3.3493 l 2.3759 -10.3344 C 164.8397 13.6948 164.6314 12.4775 163.9933 11.475 z");
        logo.setId("logoIcon");

        Label backToLogin = new Label("< Back to login.");
        backToLogin.setId("backToLogin");


        FXTextField firstNameTextField = new FXTextField("First name");
        firstNameTextField.setId("firstNameTextField");


        FXTextField lastNameTextField = new FXTextField("Last name");
        lastNameTextField.setId("lastNameTextField");

        FXTextField usernameTextField = new FXTextField("Username");
        usernameTextField.setId("usernameTextField");

        FXPasswordField passwordField = new FXPasswordField("Password");
        passwordField.setId("passwordField");

        FXPasswordField passwordConfirmField = new FXPasswordField("Confirm Password");
        passwordConfirmField.setId("passwordConfirmField");



        FXButton registerButton = new FXButton("Register", Status.DEFAULT);
        registerButton.setId("registerButton");


        nameBar.getChildren().add(firstNameTextField);
        nameBar.getChildren().add(lastNameTextField);


        textFieldBar.getChildren().add(registerText);
        textFieldBar.getChildren().add(announceText);
        textFieldBar.getChildren().add(nameBar);
        textFieldBar.getChildren().add(usernameTextField);
        textFieldBar.getChildren().add(passwordField);
        textFieldBar.getChildren().add(passwordConfirmField);
        textFieldBar.getChildren().add(registerButton);

        leftBar.getChildren().add(textFieldBar);

        logoBox.getChildren().add(logo);
        logoBox.getChildren().add(logoText);

        leftBar.getChildren().add(backToLogin);



        getRoot().getChildren().add(leftBar);
        getRoot().getChildren().add(logoBox);
    }
}
