package org.example.homework;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class StudentTable extends VBox {

    private final TableView<Student> tableView;

    public StudentTable() {
        tableView = new TableView<>();
        tableView.getStyleClass().add("student-table");
        tableView.setPlaceholder(new Label("No content in table"));
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Student, String> idCol         = new TableColumn<>("ID");
        TableColumn<Student, String> firstNameCol  = new TableColumn<>("First Name");
        TableColumn<Student, String> lastNameCol   = new TableColumn<>("Last Name");
        TableColumn<Student, String> departmentCol = new TableColumn<>("Department");
        TableColumn<Student, String> majorCol      = new TableColumn<>("Major");
        TableColumn<Student, String> emailCol      = new TableColumn<>("Email");

        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        firstNameCol.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        lastNameCol.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        departmentCol.setCellValueFactory(new PropertyValueFactory<>("department"));
        majorCol.setCellValueFactory(new PropertyValueFactory<>("major"));
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        tableView.getColumns().addAll(idCol, firstNameCol, lastNameCol, departmentCol, majorCol, emailCol);

        VBox.setVgrow(tableView, Priority.ALWAYS);
        getChildren().add(tableView);
        VBox.setVgrow(this, Priority.ALWAYS);
    }

    public TableView<Student> getTableView() {
        return tableView;
    }
}