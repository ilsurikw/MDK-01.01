package ru.ibragimov.ibragimov_z1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.ibragimov.ibragimov_z1.HelloApplication;

import java.io.IOException;

public class Controller5 {

    @FXML
    private TextField nmbX;

    @FXML
    private TextField nmbY;

    @FXML
    private Label resLabel;

    @FXML
    private void resBtnOnAction(ActionEvent event) {
        double x = Double.parseDouble(nmbX.getText());
        double y = Double.parseDouble(nmbY.getText());
        double r2 = x * x + y * y;

        if (r2 < 100 && y > -x) {
            resLabel.setText("Да");
        } else if ((r2 == 100 && y >= -x) || (y == -x && r2 <= 100)) {
            resLabel.setText("На границе");
        } else {
            resLabel.setText("Нет");
        }
    }

    @FXML
    private void goToScene6(ActionEvent event) throws IOException {
        HelloApplication.getScene().switchTo("scene6.fxml", "Доп. задание 1");
    }
}
