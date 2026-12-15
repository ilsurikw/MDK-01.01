package ru.ibragimov.ibragimov_task1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField A;

    @FXML
    private TextField B;

    @FXML
    private TextField C;

    @FXML
    private Label resultLabel;

    @FXML
    protected void onCalculateAction() {
        try {

            double a = Double.parseDouble(A.getText().replace(',', '.'));
            double b = Double.parseDouble(B.getText().replace(',', '.'));
            double c = Double.parseDouble(C.getText().replace(',', '.'));

            double v = a * b * c;
            double s = 2 * (a * b + b * c + a * c);

            resultLabel.setText(String.format("Объем V = %.2f | Площадь S = %.2f", v, s));

        } catch (NumberFormatException e) {
            resultLabel.setText("Ошибка: введите корректные числа во все поля!");
        }
    }
}
