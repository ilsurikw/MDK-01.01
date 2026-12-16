package ru.ibragimov.ibragimov_z1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField numberInput;

    @FXML
    private Label resLabel;

    @FXML
    void checkEvenSum(ActionEvent event) {
        int num = Math.abs(Integer.parseInt(numberInput.getText()));
        if (num >= 10 && num <= 99) {
            int sum = (num / 10) + (num % 10);
            if (sum % 2 == 0) {
                resLabel.setText("Да, сумма цифр четная (" + sum + ")");
            } else {
                resLabel.setText("Нет, сумма цифр нечетная (" + sum + ")");
            }
        } else {
            resLabel.setText("Ошибка: введите двузначное число!");
        }
    }
}
