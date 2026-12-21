package ru.ibragimov.ibragimov_z1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.ListView;

public class IbragimovController {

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
        int a = Integer.parseInt(numberTextField.getText());
        numberTextField.clear();
        dataListView.getItems().add(a);

        if (a == 0) {
            OkButtonOnAction();
        }
    }

    @FXML
    void OkButtonOnAction() {
        int min = 30001;
        for (int i = 0; i < dataListView.getItems().size(); i++) {
            int x = dataListView.getItems().get(i);
            if (x == 0) {
                break;
            }
            if (x % 3 == 0 && x < min) {
                min = x;
            }
        }
        answerLabel.setText(String.valueOf(min));
    }

    @FXML
    void cancelButtonOnAction() {
        numberTextField.clear();
        dataListView.getItems().clear();
        answerLabel.setText("нет ответа");
    }
}


