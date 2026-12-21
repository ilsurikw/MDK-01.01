package ru.ibragimov.ibragimov_dop2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;

public class HelloController {
    @FXML
    private Button OkButton;

    @FXML
    private Button addButton;

    @FXML
    private Label answerLabel;

    @FXML
    private Button cancelButton;

    @FXML
    private ListView<Double> dataListView;

    @FXML
    private TextField numberTextField;

    @FXML
    void addButtonOnAction(ActionEvent event) {
        double x = Double.parseDouble(numberTextField.getText());
        dataListView.getItems().add(x);
        numberTextField.clear();
    }

    @FXML
    void OkButtonOnAction(ActionEvent event) {
        double eps = dataListView.getItems().get(0);

        double sumA = 0;
        int i = 1;
        double slag = 1.0 / (i * i);
        while (Math.abs(slag) >= eps) {
            sumA = sumA + slag;
            i++;
            slag = 1.0 / (i * i);
        }

        double sumB = 0;
        i = 1;
        slag = 1.0 / (i * (i + 1));
        while (Math.abs(slag) >= eps) {
            sumB = sumB + slag;
            i++;
            slag = 1.0 / (i * (i + 1));
        }

        double sumV = 0;
        i = 1;
        slag = -1.0;
        while (Math.abs(slag) >= eps) {
            sumV = sumV + slag;
            i++;
            slag = -slag / i;
        }

        double sumG = 0;
        i = 0;
        slag = 1.0;
        while (Math.abs(slag) >= eps) {
            sumG = sumG + slag;
            i++;
            slag = slag * (-2.0) / i;
        }

        double sumD = 0;
        i = 1;
        slag = Math.pow(-1, i + 1) / (i * (i + 1) * (i + 2));
        while (Math.abs(slag) >= eps) {
            sumD = sumD + slag;
            i++;
            slag = Math.pow(-1, i + 1) / (i * (i + 1) * (i + 2));
        }

        double sumE = 0;
        i = 0;
        slag = 1.0 / (Math.pow(4, i) + Math.pow(5, i + 2));
        while (Math.abs(slag) >= eps) {
            sumE = sumE + slag;
            i++;
            slag = 1.0 / (Math.pow(4, i) + Math.pow(5, i + 2));
        }

        answerLabel.setText(
                String.format("а) %.3f  б) %.3f  в) %.3f\nг) %.3f  д) %.3f  е) %.3f",
                        sumA, sumB, sumV, sumG, sumD, sumE)
        );
    }

    @FXML
    void cancelButtonOnAction(ActionEvent event) {
        Platform.exit();
    }
}