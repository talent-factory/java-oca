package _31javafx._03snowman;
//************************************************************************
//  Snowman.java
//  Author: Lewis/Loftus
//
//  Demonstrates the translation of a set of shapes.
//************************************************************************

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 * Snowman class represents a graphical snowman with various parts.
 */
@SuppressWarnings("all")
public class Snowman extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage primaryStage) {

        Group snowman = new Group(createBase(),
                createMiddle(),
                createHead(),
                createEyes(),
                createMouth(),
                createButtons(),
                createArms(),
                createHat());

        snowman.setTranslateX(170);
        snowman.setTranslateY(50);

        Circle sun = new Circle(50, 50, 30);
        sun.setFill(Color.GOLD);

        Rectangle ground = new Rectangle(0, 250, 500, 100);
        ground.setFill(Color.STEELBLUE);

        Group root = new Group(ground, sun, snowman);
        Scene scene = new Scene(root, 500, 350, Color.LIGHTBLUE);

        primaryStage.setTitle("Snowman");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Creates the body of the snowman.
     *
     * @return the body as an Ellipse object
     */
    private Ellipse createBase() {
        Ellipse base = new Ellipse(80, 210, 80, 60);
        base.setFill(Color.WHITE);
        return base;
    }

    /**
     * Creates the middle part of the snowman.
     *
     * @return the middle part as an Ellipse object
     */
    private Ellipse createMiddle() {
        Ellipse middle = new Ellipse(80, 130, 50, 40);
        middle.setFill(Color.WHITE);
        return middle;
    }

    /**
     * Creates the head of the snowman.
     *
     * @return the head as a Circle object
     */
    private Circle createHead() {
        Circle head = new Circle(80, 70, 30);
        head.setFill(Color.WHITE);
        return head;
    }

    /**
     * Creates the eyes for the snowman.
     *
     * @return the eyes as a Group object containing two Circle objects representing the left and right eyes
     */
    private Group createEyes() {
        Circle rightEye = new Circle(70, 60, 5);
        Circle leftEye = new Circle(90, 60, 5);
        return new Group(rightEye, leftEye);
    }

    /**
     * Creates the mouth for the snowman.
     *
     * @return the mouth as a Line object
     */
    private Line createMouth() {
        return new Line(70, 80, 90, 80);
    }

    /**
     * Creates the buttons for the snowman.
     *
     * @return the buttons as a Group object
     */
    private Group createButtons() {
        Circle topButton = new Circle(80, 120, 6);
        topButton.setFill(Color.RED);
        Circle bottomButton = new Circle(80, 140, 6);
        bottomButton.setFill(Color.RED);
        return new Group(topButton, bottomButton);
    }

    /**
     * Creates the arms of the snowman.
     *
     * @return the arms as a Group object
     */
    private Group createArms() {
        Line leftArm = new Line(110, 130, 160, 130);
        leftArm.setStrokeWidth(3);
        Line rightArm = new Line(50, 130, 0, 100);
        rightArm.setStrokeWidth(3);
        return new Group(leftArm, rightArm);
    }

    /**
     * Creates a hat for the snowman.
     *
     * @return the hat as a Group object
     */
    private Group createHat() {
        Rectangle stovepipe = new Rectangle(60, 0, 40, 50);
        Rectangle brim = new Rectangle(50, 45, 60, 5);
        Group hat = new Group(stovepipe, brim);
        hat.setTranslateX(10);
        hat.setRotate(15);
        return hat;
    }
}
