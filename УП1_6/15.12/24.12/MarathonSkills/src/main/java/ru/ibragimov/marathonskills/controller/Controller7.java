package ru.ibragimov.marathonskills.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.VBox;
import ru.ibragimov.marathonskills.util.Manager;

public class Controller7 {

    @FXML
    private VBox cntBox;

    @FXML
    private Button regBtn;

    @FXML
    private Button cntBtn;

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

        if (cntBtn != null) {
            cntBtn.setOnAction(this::onCntClick);
        }

        if (bckBtn != null) {
            bckBtn.setOnAction(event -> Manager.switchScene(
                    event,
                    "scene6.fxml",
                    "Marathon Skills 2016 - Registration confirmation"
            ));
        }

        if (outBtn != null) {
            outBtn.setOnAction(event -> Platform.exit());
        }
    }

    @FXML
    void onCntClick(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.NONE);
        alert.setTitle("Контакты");
        alert.getDialogPane().setContent(cntBox);
        alert.getDialogPane().setStyle("-fx-background-color: #FFFFFF;");
        alert.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
        alert.getDialogPane().lookupButton(ButtonType.CLOSE).setVisible(false);
        alert.showAndWait();
    }
}