/*
 * Released under MIT License
 *
 * Copyright (©) 2023 Daniel Senften
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights to
 * use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies
 * of the Software, and to permit persons to whom the Software is furnished to
 * do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,
 * EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES
 * OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
 * NON INFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT
 * HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY,
 * WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE
 * OR OTHER DEALINGS IN THE SOFTWARE.
 */

package _40adt;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Shape;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class BinaryTreeDrawer extends Application {

    private static final int CIRCLE_RADIUS = 20;  // Radius des Kreises
    private static final int SCENE_WIDTH = 800;   // Breite des gesamten Bildes
    private static final int SCENE_HEIGHT = 600;  // Höhe des gesamten Bildes
    private static final double HORIZONTAL_CIRCLE_OFFSET = CIRCLE_RADIUS * 3.5;

    private final BinaryTree<Integer> tree = new BinaryTree<>();

    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Zentriert das Objekt im Kreis.
     *
     * @param circle der zu verwendende Kreis
     * @param shape  das zu zentrierende Objekt
     */
    private static void centerAt(Circle circle, Shape shape) {
        // Zentriere den Text innerhalb des Kreises
        double width = shape.getLayoutBounds().getWidth();
        double height = shape.getLayoutBounds().getHeight();
        shape.setLayoutX(circle.getCenterX() - width / 2);
        shape.setLayoutY(circle.getCenterY() + height / 4);
    }

    /**
     * Zeichnet die Linie mit den angegebenen Start- und Endpositionen im Hintergrund
     * des Bildes.
     */
    private static void drawLineInBackground(Pane pane, double startX, double startY, double endX, double endY) {
        Line line = new Line(startX, startY, endX, endY);
        pane.getChildren().add(line);
        line.toBack();
    }

    @NotNull
    private static Text getText(BinaryTree.Node<Integer> node) {
        Text text = new Text(String.valueOf(node.payload));
        text.setFont(Font.font("Verdana", FontWeight.BOLD, 14));
        return text;
    }

    @NotNull
    private static Circle getCircle(double centerX, double centerY) {
        Circle circle = new Circle(centerX, centerY, CIRCLE_RADIUS);
        circle.setFill(Color.WHITE);
        circle.setStroke(Color.BLACK);
        return circle;
    }

    @Override
    public void start(Stage primaryStage) {


        // Erstellen des binären Baumes
        List<Integer> values = List.of(6, 4, 8, 3, 2, 5, 7, 9);
        tree.addAll(values);

        Pane pane = new Pane();
        drawBinaryTree(tree.root, pane, SCENE_WIDTH / 2.0, 50, SCENE_WIDTH / 4.0);

        Scene scene = new Scene(pane, SCENE_WIDTH, SCENE_HEIGHT);
        primaryStage.setTitle("Binary Tree Drawer");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void drawBinaryTree(BinaryTree.Node<Integer> node, Pane pane, double centerX, double centerY, double xOffset) {

        if (node == null) {
            return;
        }

        Circle circle = getCircle(centerX, centerY);
        Text text = getText(node);

        centerAt(circle, text);

        pane.getChildren().addAll(circle, text);

        // Zeichne den linken Teilbaum
        if (node.left != null) {
            drawNode(node.left, pane, centerX, centerY, xOffset, true);
        }

        // Zeichne den rechten Teilbaum
        if (node.right != null) {
            drawNode(node.right, pane, centerX, centerY, xOffset, false);
        }
    }

    private void drawNode(BinaryTree.Node<Integer> node, Pane pane, double centerX, double centerY, double xOffset, boolean left) {

        double childX = centerX + ((left) ? -xOffset : xOffset);
        double childY = centerY + HORIZONTAL_CIRCLE_OFFSET;

        drawBinaryTree(node, pane, childX, childY, xOffset / 2);
        drawLineInBackground(pane, centerX, centerY, childX, childY);
    }

}
