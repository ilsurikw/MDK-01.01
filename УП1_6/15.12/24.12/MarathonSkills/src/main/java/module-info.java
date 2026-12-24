module ru.ibragimov.marathonskills {
    requires javafx.controls;
    requires javafx.fxml;

    opens ru.ibragimov.marathonskills to javafx.fxml;
    opens ru.ibragimov.marathonskills.controller to javafx.fxml;

    exports ru.ibragimov.marathonskills;
}
