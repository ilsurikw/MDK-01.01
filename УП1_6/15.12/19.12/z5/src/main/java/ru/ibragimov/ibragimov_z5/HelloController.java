package ru.ibragimov.ibragimov_z5;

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

            double u1 = 0;
            double u2 = 0;
            double v1 = 1;
            double v2 = 1;
            double u = 0;
            double v = 0;

            for (int i = 3; i <= n; i++) {
                u = (u2 - u1 * v2 - v1) / (1 + u2 * u2 + v2 * v2);
                v = (u2 - v2) / (Math.abs(u1 + v2) + 2);

                u1 = u2;
                u2 = u;
                v1 = v2;
                v2 = v;
            }

            answerLabel.setText("" + v);
        }

        @FXML
        void cancelButtonOnAction(ActionEvent event) {
            Platform.exit();
        }
    }
