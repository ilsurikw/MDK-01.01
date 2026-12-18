package ru.ibragimov.ibragimov_z2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField nmbOne;

    @FXML
    private Label resLbl;

    @FXML
    private Button resBtn;

    @FXML
    protected void resBtn() {
        int n = Integer.parseInt(nmbOne.getText());
        int d = n / 10;
        int e = n % 10;
        String s1 = "";
        String s2 = "";

        switch (d) {
            case 2:
                s1 = "двадцать ";
                break;
            case 3:
                s1 = "тридцать ";
                break;
            case 4:
                s1 = "сорок ";
                break;
            case 5:
                s1 = "пятьдесят ";
                break;
            case 6:
                s1 = "шестьдесят ";
                break;
        }

        switch (e) {
            case 0:
                s2 = "лет";
                break;
            case 1:
                s2 = "один год";
                break;
            case 2:
                s2 = "два года";
                break;
            case 3:
                s2 = "три года";
                break;
            case 4:
                s2 = "четыре года";
                break;
            case 5:
                s2 = "пять лет";
                break;
            case 6:
                s2 = "шесть лет";
                break;
            case 7:
                s2 = "семь лет";
                break;
            case 8:
                s2 = "восемь лет";
                break;
            case 9:
                s2 = "девять лет";
                break;
        }

        resLbl.setText(s1 + s2);
    }
}
