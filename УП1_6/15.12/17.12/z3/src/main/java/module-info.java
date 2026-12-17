module ru.ibragimov.ibragimov_z3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.ibragimov.ibragimov_z3 to javafx.fxml;
    exports ru.ibragimov.ibragimov_z3;
}