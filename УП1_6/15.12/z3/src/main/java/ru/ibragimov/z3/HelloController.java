package ru.ibragimov.z3;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML private TextField xField;
    @FXML private TextField aField;
    @FXML private TextField yField;
    @FXML private TextField bField;
    @FXML private Label chocoLabel;
    @FXML private Label toffeeLabel;
    @FXML private Label ratioLabel;

    @FXML
    private void onCalculateAction() {
        double x = Double.parseDouble(xField.getText());
        double a = Double.parseDouble(aField.getText());
        double y = Double.parseDouble(yField.getText());
        double b = Double.parseDouble(bField.getText());

        double chocoPrice = a / x;
        double toffeePrice = b / y;

        chocoLabel.setText("1 кг конфет: " + chocoPrice + " руб.");
        toffeeLabel.setText("1 кг ирисок: " + toffeePrice + " руб.");
        ratioLabel.setText("Конфеты дороже ирисок в " + chocoPrice / toffeePrice + " раз");
    }
}

