package ru.ibragimov.marathonskills.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import ru.ibragimov.marathonskills.util.Manager;

public class Controller4 {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField repeatPasswordField;

    @FXML
    private Button regBtn;

    @FXML
    private Button canBtn;

    @FXML
    private Button bckBtn;

    @FXML
    private Button outBtn;

    @FXML
    public void initialize() {
        if (regBtn != null) {
            regBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene5.fxml",
                    "Marathon Skills 2016 - Register for an event"
            ));
        }

        if (canBtn != null) {
            canBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene2.fxml",
                    "Marathon Skills 2016 - Register as a runner"
            ));
        }

        if (bckBtn != null) {
            bckBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene2.fxml",
                    "Marathon Skills 2016 - Register as a runner"
            ));
        }

        if (outBtn != null) {
            outBtn.setOnAction(event -> Platform.exit());
        }
    }
}
