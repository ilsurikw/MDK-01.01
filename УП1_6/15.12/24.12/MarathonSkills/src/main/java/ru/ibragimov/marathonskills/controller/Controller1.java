package ru.ibragimov.marathonskills.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import ru.ibragimov.marathonskills.util.Manager;

public class Controller1 {

    @FXML
    private Button runBtn;

    @FXML
    private Button logBtn;

    @FXML
    private Button outBtn;

    @FXML
    public void initialize() {
        if (runBtn != null) {
            runBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene2.fxml",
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

        if (outBtn != null) {
            outBtn.setOnAction(event -> Platform.exit());
        }
    }
}
