package ru.ibragimov.marathonskills.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import ru.ibragimov.marathonskills.util.Manager;

public class Controller2 {

    @FXML
    private Button oldBtn;

    @FXML
    private Button newBtn;

    @FXML
    private Button logBtn;

    @FXML
    private Button bckBtn;

    @FXML
    private Button outBtn;

    @FXML
    public void initialize() {
        if (oldBtn != null) {
            oldBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene3.fxml",
                    "Marathon Skills 2016 - Login"
            ));
        }

        if (newBtn != null) {
            newBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene4.fxml",
                    "Marathon Skills 2016 - Register as a runner"
            ));
        }

        if (logBtn != null) {
            logBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene3.fxml",
                    "Marathon Skills 2016 - Login"
            ));
        }

        if (bckBtn != null) {
            bckBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene1.fxml",
                    "Marathon Skills 2016"
            ));
        }

        if (outBtn != null) {
            outBtn.setOnAction(event -> Platform.exit());
        }
    }
}
