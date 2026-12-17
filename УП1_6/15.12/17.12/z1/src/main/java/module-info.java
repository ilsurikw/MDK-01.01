module ru.ibragimov.ibragimov_z1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.ibragimov.ibragimov_z1 to javafx.fxml;
    exports ru.ibragimov.ibragimov_z1;
}