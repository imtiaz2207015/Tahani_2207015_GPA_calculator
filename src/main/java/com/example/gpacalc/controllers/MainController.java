package com.example.gpacalc.controllers;

import com.example.gpacalc.model.Course;
import com.example.gpacalc.service.GPAService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class MainController {

    @FXML private TextField requiredCreditsField;
    @FXML private Label currentCreditsLabel;

    @FXML private TextField courseNameField;
    @FXML private TextField courseCodeField;
    @FXML private TextField creditField;
    @FXML private TextField teacher1Field;
    @FXML private TextField teacher2Field;
    @FXML private ComboBox<String> gradeCombo;

    @FXML private Button addCourseButton;
    @FXML private Button calculateButton;
    @FXML private Button resetButton;

    @FXML private TableView<Course> coursesTable;

    private ObservableList<Course> courses = FXCollections.observableArrayList();
    private double currentCredits = 0.0;

    @FXML
    public void initialize() {
        gradeCombo.getItems().addAll("A+","A","A-","B+","B","B-","C+","C","D","F");
        calculateButton.setDisable(true);

        TableColumn<Course, String> nameCol = new TableColumn<>("Course Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Course, String> codeCol = new TableColumn<>("Code");
        codeCol.setCellValueFactory(new PropertyValueFactory<>("code"));

        TableColumn<Course, Double> creditCol = new TableColumn<>("Credit");
        creditCol.setCellValueFactory(new PropertyValueFactory<>("credit"));

    TableColumn<Course, String> teachersCol = new TableColumn<>("Teachers");
    teachersCol.setCellValueFactory(cell -> new SimpleStringProperty(
        cell.getValue().getTeacher1() + " / " + cell.getValue().getTeacher2()));

        TableColumn<Course, String> gradeCol = new TableColumn<>("Grade");
        gradeCol.setCellValueFactory(new PropertyValueFactory<>("grade"));

        TableColumn<Course, Void> actionCol = new TableColumn<>("Actions");
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button deleteBtn = new Button("Delete");
            {
                deleteBtn.setOnAction(e -> {
                    Course c = getTableView().getItems().get(getIndex());
                    removeCourse(c);
                });
                deleteBtn.getStyleClass().add("delete-button");
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) setGraphic(null);
                else setGraphic(new HBox(5, deleteBtn));
            }
        });

        coursesTable.getColumns().addAll(nameCol, codeCol, creditCol, teachersCol, gradeCol, actionCol);
        coursesTable.setItems(courses);
    }

    @FXML
    private void onAddCourse(ActionEvent event) {
        String name = courseNameField.getText().trim();
        String code = courseCodeField.getText().trim();
        String creditText = creditField.getText().trim();
        String t1 = teacher1Field.getText().trim();
        String t2 = teacher2Field.getText().trim();
        String grade = gradeCombo.getValue();

        if (name.isEmpty() || code.isEmpty() || creditText.isEmpty() || grade == null) {
            Alert a = new Alert(Alert.AlertType.WARNING, "Please fill Course Name, Code, Credit and Grade.", ButtonType.OK);
            a.showAndWait();
            return;
        }

        double credit;
        try {
            credit = Double.parseDouble(creditText);
            if (credit <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            Alert a = new Alert(Alert.AlertType.ERROR, "Invalid credit value. Enter a positive number.", ButtonType.OK);
            a.showAndWait();
            return;
        }

        Course course = new Course(name, code, credit, t1, t2, grade);
        courses.add(course);
        currentCredits += credit;
        updateCurrentCreditsLabel();

        // Clear inputs (except requiredCreditsField)
        courseNameField.clear();
        courseCodeField.clear();
        creditField.clear();
        teacher1Field.clear();
        teacher2Field.clear();
        gradeCombo.getSelectionModel().clearSelection();

        Alert ok = new Alert(Alert.AlertType.INFORMATION, "Course added successfully!", ButtonType.OK);
        ok.showAndWait();

        checkEnableCalculate();
    }

    private void removeCourse(Course c) {
        if (c == null) return;
        courses.remove(c);
        currentCredits -= c.getCredit();
        updateCurrentCreditsLabel();
        checkEnableCalculate();
    }

    private void updateCurrentCreditsLabel() {
        currentCreditsLabel.setText(String.format("Current Credits: %.1f", currentCredits));
    }

    private double requiredCredits() {
        String text = requiredCreditsField.getText();
        try {
            return Double.parseDouble(text.trim());
        } catch (Exception e) {
            return 0.0;
        }
    }

    private void checkEnableCalculate() {
        double req = requiredCredits();
        boolean enabled = req > 0 && Math.abs(currentCredits - req) < 1e-6 || (currentCredits >= req && req > 0);
        calculateButton.setDisable(!enabled);
    }

    @FXML
    private void onCalculate(ActionEvent event) throws IOException {
        // validate required credits
        double req = requiredCredits();
        if (req <= 0) {
            Alert a = new Alert(Alert.AlertType.WARNING, "Please enter total required credits at top.", ButtonType.OK);
            a.showAndWait();
            return;
        }

        double gpa = GPAService.calculateGPA(List.copyOf(courses));

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/gpacalc/result.fxml"));
        Parent root = loader.load();
        ResultController ctrl = loader.getController();
        ctrl.initData(List.copyOf(courses), gpa);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root, 900, 700);
        scene.getStylesheets().add(getClass().getResource("/com/example/gpacalc/styles.css").toExternalForm());
        stage.setScene(scene);
    }

    @FXML
    private void onReset(ActionEvent event) {
        courses.clear();
        currentCredits = 0.0;
        updateCurrentCreditsLabel();
        requiredCreditsField.clear();
        calculateButton.setDisable(true);
        Alert a = new Alert(Alert.AlertType.INFORMATION, "Form reset.", ButtonType.OK);
        a.showAndWait();
    }
}
