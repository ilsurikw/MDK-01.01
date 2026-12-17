package ru.ibragimov.ibragimov_dop1;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField nmbOne;

    @FXML
    private TextField nmbTwo;

    @FXML
    private TextField nmbThree;

    @FXML
    private Button resBtn;

    @FXML
    private Label resLbl;

    @FXML
    void resBtn(ActionEvent event) {
        int a = Integer.parseInt(nmbOne.getText());
        int b = Integer.parseInt(nmbTwo.getText());
        int c = Integer.parseInt(nmbThree.getText());

        int k = (a / c) * (b / c);
        int s = a * b - k * c * c;

        resLbl.setText("Квадратов: " + k + ", Остаток площади: " + s);
    }
}

