package org.example.homework;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;

public class LeftsideBar extends VBox {

    public LeftsideBar() {
        getStyleClass().add("left-sidebar");
        setPrefWidth(135);
        setAlignment(Pos.TOP_CENTER);
        setPadding(new Insets(12, 8, 8, 8));

        StackPane avatarPane = new StackPane();
        avatarPane.getStyleClass().add("avatar-pane");
        avatarPane.setPrefSize(100, 100);
        avatarPane.setMaxSize(100, 100);

        Label avatarIcon = new Label("\uD83D\uDC64"); // 👤
        avatarIcon.setStyle("-fx-font-size: 52px; -fx-text-fill: #555555;");

        Circle clipCircle = new Circle(50, 50, 47);
        avatarPane.setClip(clipCircle);
        avatarPane.getChildren().add(avatarIcon);

        getChildren().add(avatarPane);
    }
}