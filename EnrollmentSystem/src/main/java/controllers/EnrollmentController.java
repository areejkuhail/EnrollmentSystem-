/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

/**
 *
 * @author SAMSUNG
 */


import dao.EnrollmentDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import models.Enrollment;

import java.time.LocalDate;

public class EnrollmentController {

    @FXML private TextField studentIdField;
    @FXML private TextField courseIdField;
    @FXML private DatePicker enrollmentDatePicker;
    @FXML private TableView<Enrollment> enrollmentTable;
    @FXML private TableColumn<Enrollment, Integer> colId;
    @FXML private TableColumn<Enrollment, String> colStudent;
    @FXML private TableColumn<Enrollment, String> colCourse;
    @FXML private TableColumn<Enrollment, LocalDate> colDate;
    @FXML private Label messageLabel;

    private final EnrollmentDAO dao = new EnrollmentDAO();
    private final ObservableList<Enrollment> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colStudent.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colCourse.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("enrollmentDate"));
        enrollmentTable.setItems(data);
        loadData();

        enrollmentTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldVal, newVal) -> {
                if (newVal != null) {
                    studentIdField.setText(newVal.getStudentId());
                    courseIdField.setText(newVal.getCourseId());
                    enrollmentDatePicker.setValue(newVal.getEnrollmentDate());
                }
            }
        );
    }

    private void loadData() {
        data.setAll(dao.getAllEnrollments());
    }

    @FXML
    private void handleAdd() {
        if (!validateInputs()) return;
        Enrollment e = new Enrollment(0,
            studentIdField.getText().trim(),
            courseIdField.getText().trim(),
            enrollmentDatePicker.getValue());

        if (dao.addEnrollment(e)) {
            showMessage("Enrollment added successfully!", "success");
            loadData();
            handleClear();
        } else {
            showMessage("Duplicate! Student already enrolled in this course.", "error");
        }
    }
@FXML
private void handleUpdate() {
    Enrollment selected = enrollmentTable.getSelectionModel().getSelectedItem();
    if (selected == null) { showMessage("Please select a record to update.", "error"); return; }
    if (!validateInputs()) return;

    String newStudentId = studentIdField.getText().trim();
    String newCourseId  = courseIdField.getText().trim();

    boolean duplicate = dao.getAllEnrollments().stream()
        .anyMatch(e -> e.getId() != selected.getId()
               && e.getStudentId().equals(newStudentId)
               && e.getCourseId().equals(newCourseId));

    if (duplicate) {
        showMessage("Duplicate! This student is already enrolled in this course.", "error");
        return;
    }

    selected.setStudentId(newStudentId);
    selected.setCourseId(newCourseId);
    selected.setEnrollmentDate(enrollmentDatePicker.getValue());

    if (dao.updateEnrollment(selected)) {
        showMessage("Enrollment updated successfully!", "success");
        loadData();
        handleClear();
    } else {
        showMessage("Update failed.", "error");
    }
}

    @FXML
    private void handleDelete() {
        Enrollment selected = enrollmentTable.getSelectionModel().getSelectedItem();
        if (selected == null) { showMessage("Please select a record to delete.", "error"); return; }

        if (dao.deleteEnrollment(selected.getId())) {
            showMessage("Enrollment deleted successfully!", "success");
            loadData();
            handleClear();
        } else {
            showMessage("Delete failed.", "error");
        }
    }

    @FXML
    private void handleClear() {
        studentIdField.clear();
        courseIdField.clear();
        enrollmentDatePicker.setValue(null);
        enrollmentTable.getSelectionModel().clearSelection();
        messageLabel.setText("");
    }

    private boolean validateInputs() {
        if (studentIdField.getText().trim().isEmpty() ||
            courseIdField.getText().trim().isEmpty() ||
            enrollmentDatePicker.getValue() == null) {
            showMessage("All fields are required!", "error");
            return false;
        }
        return true;
    }

    private void showMessage(String msg, String type) {
        messageLabel.setText(msg);
        messageLabel.getStyleClass().removeAll("success", "error");
        messageLabel.getStyleClass().add(type);
    }
}