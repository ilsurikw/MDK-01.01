module ru.ibragimov.z2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.ibragimov.z2 to javafx.fxml;
    exports ru.ibragimov.z2;
}