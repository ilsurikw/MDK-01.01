module ru.ibragimov.z4 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.ibragimov.z4 to javafx.fxml;
    exports ru.ibragimov.z4;
}