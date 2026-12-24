package ru.ibragimov.marathonskills.util;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Manager {
    public static void switchScene(ActionEvent event, String fxmlName, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(Manager.class.getResource("/ru/ibragimov/marathonskills/" + fxmlName));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
