package ru.ibragimov.ibragimov_dop1;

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
        private ListView<Integer> dataListView;

        @FXML
        private TextField numberTextField;

        @FXML
        void addButtonOnAction(ActionEvent event) {
            int x = Integer.parseInt(numberTextField.getText());
            dataListView.getItems().add(x);
            numberTextField.clear();
        }

        @FXML
        void OkButtonOnAction(ActionEvent event) {
            int n = dataListView.getItems().get(0);
            int k = dataListView.getItems().get(1);

            double sum = 0;

            for (int i = 1; i <= n; i++) {
                sum = sum + Math.pow(i, k);
            }

            answerLabel.setText("" + sum);
        }

        @FXML
        void cancelButtonOnAction(ActionEvent event) {
            Platform.exit();
        }
    }
