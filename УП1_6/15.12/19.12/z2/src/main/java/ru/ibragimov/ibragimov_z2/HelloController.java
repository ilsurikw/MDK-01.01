package ru.ibragimov.ibragimov_z2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField numberTextField;

    @FXML
    private Button addButton;

    @FXML
    private Button OkButton;

    @FXML
    private Button cancelButton;

    @FXML
    private Label answerLabel;

    @FXML
    private ListView<Integer> dataListView;

    @FXML
    void addButtonOnAction() {
        int x = Integer.parseInt(numberTextField.getText());
        numberTextField.clear();
        dataListView.getItems().add(x);
    }

    @FXML
    void OkButtonOnAction() {
        int a = dataListView.getItems().get(0);
        int b = dataListView.getItems().get(1);
        int k = 0;

        for (int i = a; i <= b; i++) {
            if (i % 2 == 0) {
                k++;
            }
        }

        answerLabel.setText(String.valueOf(k));
    }

    @FXML
    void cancelButtonOnAction() {
        numberTextField.clear();
        dataListView.getItems().clear();
        answerLabel.setText("нет ответа");
    }
}


