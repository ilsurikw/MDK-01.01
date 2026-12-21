package ru.ibragimov.ibragimov_z4;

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
            double x = dataListView.getItems().get(0);
            double n = dataListView.getItems().get(1);

            double sum = 1;
            double slag = 1;

            for (int i = 1; i <= n; i++) {
                slag = slag * x / i;
                sum = sum + slag;
            }

            answerLabel.setText("" + sum);
        }

        @FXML
        void cancelButtonOnAction(ActionEvent event) {
            Platform.exit();
        }
    }