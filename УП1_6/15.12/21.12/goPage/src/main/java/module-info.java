module ru.ibragimov.ibragimov_z1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens ru.ibragimov.ibragimov_z1 to javafx.fxml;
    exports ru.ibragimov.ibragimov_z1;
    exports ru.ibragimov.ibragimov_z1.util;
    opens ru.ibragimov.ibragimov_z1.util to javafx.fxml;
    exports ru.ibragimov.ibragimov_z1.controller;
    opens ru.ibragimov.ibragimov_z1.controller to javafx.fxml;
}