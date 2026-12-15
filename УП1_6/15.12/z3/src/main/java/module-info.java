module ru.ibragimov.z3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.ibragimov.z3 to javafx.fxml;
    exports ru.ibragimov.z3;
}