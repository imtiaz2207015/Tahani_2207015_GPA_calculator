package com.example.gpacalc.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Alert;

import java.io.IOException;

public class HomeController {

    @FXML
    private void onStart(ActionEvent event) throws IOException {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/gpacalc/main.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root, 1000, 650);
            scene.getStylesheets().add(getClass().getResource("/com/example/gpacalc/styles.css").toExternalForm());
            stage.setScene(scene);
        } catch (Exception ex) {
            // Show an alert so the user sees why navigation failed
            ex.printStackTrace();
            javafx.application.Platform.runLater(() -> {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setTitle("Navigation Error");
                a.setHeaderText("Failed to open GPA Calculator");
                a.setContentText(ex.getClass().getSimpleName() + ": " + ex.getMessage());
                a.showAndWait();
            });
        }
    }
}
