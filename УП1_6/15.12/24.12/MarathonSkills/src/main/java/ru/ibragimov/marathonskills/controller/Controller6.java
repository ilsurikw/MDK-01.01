package ru.ibragimov.marathonskills.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import ru.ibragimov.marathonskills.util.Manager;

public class Controller6 {

    @FXML
    private Button okBtn;

    @FXML
    private Button bckBtn;

    @FXML
    private Button outBtn;

    @FXML
    public void initialize() {
        if (okBtn != null) {
            okBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene7.fxml",
                    "Marathon Skills 2016 - Runner menu"
            ));
        }

        if (bckBtn != null) {
            bckBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene5.fxml",
                    "Marathon Skills 2016 - Register for an event"
            ));
        }

        if (outBtn != null) {
            outBtn.setOnAction(event -> Platform.exit());
        }
    }
}
