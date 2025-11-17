package com.example.gpacalc.controllers;

import com.example.gpacalc.model.Course;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.util.List;

public class ResultController {

    @FXML private Label gpaLabel;
    @FXML private VBox coursesBox;
    @FXML private GridPane headerPane;

    public void initData(List<Course> courses, double gpa) {
        gpaLabel.setText(String.format("GPA: %.3f", gpa));

        // Create a neat table-like listing
        coursesBox.getChildren().clear();
        GridPane grid = new GridPane();
        grid.getStyleClass().add("result-grid");
        grid.setHgap(10);
        grid.setVgap(8);

        // Headers
        grid.add(new javafx.scene.control.Label("Course"), 0, 0);
        grid.add(new javafx.scene.control.Label("Code"), 1, 0);
        grid.add(new javafx.scene.control.Label("Credit"), 2, 0);
        grid.add(new javafx.scene.control.Label("Teachers"), 3, 0);
        grid.add(new javafx.scene.control.Label("Grade"), 4, 0);

        int row = 1;
        for (Course c : courses) {
            grid.add(new javafx.scene.control.Label(c.getName()), 0, row);
            grid.add(new javafx.scene.control.Label(c.getCode()), 1, row);
            grid.add(new javafx.scene.control.Label(String.valueOf(c.getCredit())), 2, row);
            grid.add(new javafx.scene.control.Label(c.getTeacher1() + " / " + c.getTeacher2()), 3, row);
            grid.add(new javafx.scene.control.Label(c.getGrade()), 4, row);
            row++;
        }

        coursesBox.getChildren().add(grid);
    }
}
