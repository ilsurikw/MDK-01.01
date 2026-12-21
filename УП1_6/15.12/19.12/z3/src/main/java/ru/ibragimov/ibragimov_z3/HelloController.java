package ru.ibragimov.ibragimov_z3;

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
        int a = dataListView.getItems().get(0);
        int b = dataListView.getItems().get(1);
        int sum = 0;

        for (int i = a; i <= b; i++) {
            sum = sum + i;
        }

        answerLabel.setText("" + sum);
    }

    @FXML
    void cancelButtonOnAction(ActionEvent event) {
        Platform.exit();
    }
}
