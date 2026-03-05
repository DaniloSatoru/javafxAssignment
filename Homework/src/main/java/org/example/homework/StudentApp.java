package org.example.homework;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class StudentApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("FSC CSC325 _ Full Stack Project");

        // Menu Bar
        MenuBar menuBar = new MenuBar();
        menuBar.getStyleClass().add("menu-bar");

        Menu fileMenu  = new Menu("File");
        Menu editMenu  = new Menu("Edit");
        Menu themeMenu = new Menu("Theme");
        Menu helpMenu  = new Menu("Help");

        fileMenu.getItems().addAll(new MenuItem("New"), new MenuItem("Open"), new SeparatorMenuItem(), new MenuItem("Exit"));
        editMenu.getItems().addAll(new MenuItem("Cut"), new MenuItem("Copy"), new MenuItem("Paste"));
        themeMenu.getItems().addAll(new MenuItem("Default"), new MenuItem("Dark"), new MenuItem("Light"));
        helpMenu.getItems().addAll(new MenuItem("About"), new MenuItem("Help"));

        menuBar.getMenus().addAll(fileMenu, editMenu, themeMenu, helpMenu);


        LeftsideBar leftSidebar = new LeftsideBar();


        StudentTable studentTable = new StudentTable();

        rightPanel rightPanel = new rightPanel(studentTable.getTableView());

        // Content Area
        HBox contentArea = new HBox();
        contentArea.getStyleClass().add("content-area");
        HBox.setHgrow(studentTable, Priority.ALWAYS);
        contentArea.getChildren().addAll(leftSidebar, studentTable, rightPanel);


        VBox root = new VBox();
        root.getStyleClass().add("root-pane");
        VBox.setVgrow(contentArea, Priority.ALWAYS);

        // Status Bar
        HBox statusBar = new HBox();
        statusBar.getStyleClass().add("status-bar");
        statusBar.setPrefHeight(22);

        root.getChildren().addAll(menuBar, contentArea, statusBar);

        // Scene
        Scene scene = new Scene(root, 920, 620);
        scene.getStylesheets().add(getClass().getResource("/org/example/homework/style.css").toExternalForm());

        primaryStage.setScene(scene);
        primaryStage.setMinWidth(700);
        primaryStage.setMinHeight(500);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}