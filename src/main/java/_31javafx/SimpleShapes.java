package _31javafx;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class SimpleShapes extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        // Linie erstellen
        Line line = new Line();
        line.setStartX(100.0);
        line.setStartY(150.0);
        line.setEndX(500.0);
        line.setEndY(150.0);
        line.setStrokeWidth(2);
        line.setStroke(Color.BLACK);

        // Kreis erstellen
        Circle circle = new Circle();
        circle.setCenterX(300.0);
        circle.setCenterY(300.0);
        circle.setRadius(50.0);
        circle.setFill(Color.BLUE);

        // Rechteck erstellen
        Rectangle rectangle = new Rectangle();
        rectangle.setX(200.0);
        rectangle.setY(350.0);
        rectangle.setWidth(200.0);
        rectangle.setHeight(100.0);
        rectangle.setFill(Color.RED);

        // Gruppieren der Formen in einer Wurzelgruppe (Root Group)
        Group root = new Group(line, circle, rectangle);

        // Erstellen der Szene
        Scene scene = new Scene(root, 600, 600);

        // Stage konfigurieren
        primaryStage.setTitle("Einfache Formen in JavaFX");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
