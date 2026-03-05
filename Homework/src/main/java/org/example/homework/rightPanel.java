package org.example.homework;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class rightPanel extends VBox {

    public rightPanel(TableView<Student> tableView) {
        getStyleClass().add("right-panel");
        setPrefWidth(210);
        setMaxWidth(210);
        setPadding(new Insets(8));
        setAlignment(Pos.TOP_CENTER);
        setSpacing(6);

        TextField firstNameField  = new TextField();
        firstNameField.setPromptText("First Name");
        firstNameField.getStyleClass().add("form-field");

        TextField lastNameField   = new TextField();
        lastNameField.setPromptText("Last Name");
        lastNameField.getStyleClass().add("form-field");

        TextField departmentField = new TextField();
        departmentField.setPromptText("Department");
        departmentField.getStyleClass().add("form-field");

        TextField majorField      = new TextField();
        majorField.setPromptText("Major");
        majorField.getStyleClass().add("form-field");

        TextField emailField      = new TextField();
        emailField.setPromptText("Email");
        emailField.getStyleClass().add("form-field");

        TextField imageURLField   = new TextField();
        imageURLField.setPromptText("imageURL");
        imageURLField.getStyleClass().add("form-field");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button clearBtn  = new Button("Clear");
        Button addBtn    = new Button("Add");
        Button deleteBtn = new Button("Delete");
        Button editBtn   = new Button("Edit");

        for (Button btn : new Button[]{clearBtn, addBtn, deleteBtn, editBtn}) {
            btn.getStyleClass().add("action-button");
            btn.setMaxWidth(Double.MAX_VALUE);
        }

        getChildren().addAll(
                firstNameField, lastNameField, departmentField,
                majorField, emailField, imageURLField,
                spacer,
                clearBtn, addBtn, deleteBtn, editBtn
        );

        // Button Actions
        clearBtn.setOnAction(e -> {
            firstNameField.clear();
            lastNameField.clear();
            departmentField.clear();
            majorField.clear();
            emailField.clear();
            imageURLField.clear();
        });

        addBtn.setOnAction(e -> {
            String id   = String.valueOf(tableView.getItems().size() + 1);
            String fn   = firstNameField.getText().trim();
            String ln   = lastNameField.getText().trim();
            String dept = departmentField.getText().trim();
            String maj  = majorField.getText().trim();
            String em   = emailField.getText().trim();

            if (!fn.isEmpty() || !ln.isEmpty()) {
                tableView.getItems().add(new Student(id, fn, ln, dept, maj, em));
                clearBtn.fire();
            }
        });

        deleteBtn.setOnAction(e -> {
            Student selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) tableView.getItems().remove(selected);
        });

        editBtn.setOnAction(e -> {
            Student selected = tableView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                firstNameField.setText(selected.getFirstName());
                lastNameField.setText(selected.getLastName());
                departmentField.setText(selected.getDepartment());
                majorField.setText(selected.getMajor());
                emailField.setText(selected.getEmail());
                tableView.getItems().remove(selected);
            }
        });
    }
}