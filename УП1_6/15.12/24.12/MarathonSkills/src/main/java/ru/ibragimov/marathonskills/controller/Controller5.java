package ru.ibragimov.marathonskills.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import ru.ibragimov.marathonskills.util.Manager;

public class Controller5 {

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
                    "scene6.fxml",
                    "Marathon Skills 2016 - Registration confirmation"
            ));
        }

        if (canBtn != null) {
            canBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene4.fxml",
                    "Marathon Skills 2016 - Register as a runner"
            ));
        }

        if (bckBtn != null) {
            bckBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene4.fxml",
                    "Marathon Skills 2016 - Register as a runner"
            ));
        }

        if (outBtn != null) {
            outBtn.setOnAction(event -> Platform.exit());
        }
    }
}
