/*
 * Released under MIT License
 *
 * Copyright (©) 2024. Daniel Senften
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

package _31javafx;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;

/**
 * The MineSweeper class is a JavaFX application that represents the game Minesweeper.
 * It contains methods to initialize the game board, handle user actions, and manage the game state.
 * <p>
 * The game board is represented by a grid of buttons that the user can click to reveal fields.
 * Each field can either contain a {@code mine} or be empty. Fields with mines will cause the game to end if revealed,
 * while empty fields will display the number of neighboring mines when revealed.
 * <p>
 * The MineSweeper class also provides a debugging option to display mines on the game board,
 * as well as a static inner class Field that represents an individual field on the game board.
 * Each Field object contains information about whether it is a {@code mine}, the number of neighboring mines,
 * and whether it has been revealed.
 *
 * @see <a href="https://de.wikipedia.org/wiki/Minesweeper">Wikipedia</a>
 */
public class MineSweeper extends Application {

    // Anzeige der Hilfestellug für den Entwickler und Spieler
    private static final boolean DEBUG = true;

    // 20 % der Felder sind mit Minen bedeckt
    private static final int MINES = 20;

    // Grösse unseres Spielfeldes (n x n)
    private final int SIZE = 15;
    private final Map<Button, Field> fields = new HashMap<>();
    private final Field[][] fieldArray = new Field[SIZE][SIZE];


    /**
     * Starts the application by initializing the game board and displaying it on the stage.
     *
     * @param primaryStage the primary stage for this application, onto which
     *                     the application scene can be set.
     *                     Applications may create other stages, if needed, but they will not be
     *                     primary stages.
     * @throws Exception if an exception occurs during the start of the application
     */
    @Override
    public void start(Stage primaryStage) throws Exception {

        // Spielfläche mit den einzelnen Feldern
        GridPane grid = new GridPane();
        initFields(grid);

        // Einrichten der Bühne und Anzeigen des UI
        Scene scene = new Scene(grid); // Größe der Szene anpassen
        primaryStage.setScene(scene);
        primaryStage.setTitle("Minesweeper");
        primaryStage.sizeToScene();
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    /**
     * Initializes the fields in the grid with buttons and sets their properties.
     * Also creates Field objects for each button and stores them in the fields HashMap.
     * Finally, places mines on the grid and initializes the neighbor counts for each field.
     *
     * @param grid the GridPane to initialize the fields in
     */
    private void initFields(GridPane grid) {

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {

                Button node = new Button();
                node.setMinWidth(30);  // Setzt die Breite des Buttons auf 30
                node.setMinHeight(30); // Setzt die Höhe des Buttons auf 30
                node.setOnAction(this::handleAction);

                Field field = new Field(row, col);
                field.node = node;

                fields.put(node, field);
                fieldArray[row][col] = field;

                grid.add(node, col, row); // Hinzufügen des Textfelds zum Grid
            }
        }

        placeMines();
        initNeighbours();
    }

    /**
     * Handles the action event triggered by a button.
     *
     * @param event the ActionEvent triggered by the button
     */
    private void handleAction(ActionEvent event) {
        Button node = (Button) event.getSource();
        Field field = fields.get(node);

        // Falls das Feld bereits besucht wurde, sind keine Aktionen notwendig
        if (field.revealed) {
            return;
        }

        if (DEBUG) {
            System.out.format("Feld [%2d,%2d], Mine=%b, Nachbarn=%d%n", field.row, field.col, field.mine, field.neighbours);
        }

        // Wir haben eine 💣 erwischt
        if (field.mine) {
            System.exit(0);
        }

        // `0` Felder können alle aufgedeckt werden.
        if (field.neighbours == 0) {
            revealRecursively(field);
            return;
        }

        field.revealed = true;
        field.node.setText("" + field.neighbours);

        if (DEBUG) {
            field.node.setStyle("-fx-background-color: yellow;");
        }
    }

    /**
     * Recursively reveals fields and their neighbors.
     * <p>
     * If the given field is null or already revealed, the method returns without further action.
     * If the given field has no neighboring mines, it gets revealed and its neighbors are recursively revealed as well.
     *
     * @param field the field to reveal
     */
    private void revealRecursively(Field field) {

        if (field == null || field.revealed) {
            return;
        }

        if (field.neighbours == 0) {

            field.revealed = true;
            field.node.setText("");
            field.node.setStyle("-fx-background-color: lightgray;");

            revealRecursively(getField(field.row - 1, field.col - 1));
            revealRecursively(getField(field.row - 1, field.col));
            revealRecursively(getField(field.row - 1, field.col + 1));
            revealRecursively(getField(field.row, field.col - 1));
            revealRecursively(getField(field.row, field.col + 1));
            revealRecursively(getField(field.row + 1, field.col - 1));
            revealRecursively(getField(field.row + 1, field.col));
            revealRecursively(getField(field.row + 1, field.col + 1));
        }

        field.revealed = true;
        if (field.neighbours != 0) {
            field.node.setText("" + field.neighbours);
            if (DEBUG) {
                field.node.setStyle("-fx-background-color: yellow;");
            }
        }
    }

    /**
     * Retrieves the Field object at the specified row and column.
     *
     * @param row the row index of the field
     * @param col the column index of the field
     * @return the Field object at the specified row and column, or null if the row and column are out of bounds
     */
    private Field getField(int row, int col) {
        Field field = null;
        try {
            field = fieldArray[row][col];
        } catch (ArrayIndexOutOfBoundsException ignored) {
        }
        return field;
    }

    /**
     * Initializes the neighbors of each field in the grid.
     * Neighbors are determined by counting the number of fields with mines in the adjacent positions.
     */
    private void initNeighbours() {

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                fieldArray[row][col].neighbours = getNeighbours(row, col);
                if (!fieldArray[row][col].mine && DEBUG) {
                    fieldArray[row][col].node.setText("" + fieldArray[row][col].neighbours);
                }
            }
        }
    }

    /**
     * Computes the number of neighboring cells that contain a {@code mine}.
     *
     * @param row the row index of the cell
     * @param col the column index of the cell
     * @return the number of neighboring cells that contain a {@code mine}
     */
    private int getNeighbours(int row, int col) {
        return getMineCount(row - 1, col - 1) +
                getMineCount(row - 1, col) +
                getMineCount(row - 1, col + 1) +
                getMineCount(row, col - 1) +
                getMineCount(row, col + 1) +
                getMineCount(row + 1, col - 1) +
                getMineCount(row + 1, col) +
                getMineCount(row + 1, col + 1);
    }

    /**
     * Returns the number of mines in the specified field of the given array.
     *
     * @param row the row index of the field
     * @param col the column index of the field
     * @return the number of mines in the specified field, or 0 if the field is out of bounds
     */
    private int getMineCount(int row, int col) {
        int count = 0;
        try {
            count = (fieldArray[row][col].mine) ? 1 : 0;
        } catch (ArrayIndexOutOfBoundsException ignored) {
        }
        return count;
    }

    /**
     * Places mines on the game board.
     * <p>
     * This method iterates over the fields in the game and randomly sets the {@code mine} variable
     * of each field to 1 if a random number between 0 and 100 is less than {@code MINES}.
     * Additionally, if the {@code DEBUG} flag is set to true, it sets the graphic of each field with a {@code mine}
     * to a bomb image.
     */
    private void placeMines() {
        Random random = new Random();

        fields.forEach((button, field) -> {
            if (random.nextInt(100) < MINES) {
                field.mine = true;
                if (DEBUG) {
                    Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("bomb.png")));
                    ImageView imageView = new ImageView(image);
                    field.node.setGraphic(imageView);
                }
            }
        });
    }

    /**
     * Represents a single field in a game board.
     * Each field has a graphical representation on the UI,
     * as well as information about whether it is a {@code mine},
     * the number of neighboring mines, and whether it has been revealed.
     * <p>
     * The field is represented by a Button object on the UI.
     * The minefield can be set using the {@code mine}' variable, with a value of 1 indicating that the field is a {@code mine}.
     * The number of neighboring mines can be set using the {@code neighbours} variable.
     * The 'revealed' variable indicates whether the field has been visited.
     * <p>
     * The coordinates of the field on the game board are represented by the 'row' and 'col' variables.
     */
    private static class Field {
        Button node;      // Darzstellender Knoten auf dem UI
        boolean mine;     // True, falls dies Feld mit einer Mine belegt ist
        int neighbours;   // Anzahl Minen in der Nachbarschaft
        boolean revealed; // Der Knoten wurde bereits besucht

        final int row, col;

        public Field(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
}
