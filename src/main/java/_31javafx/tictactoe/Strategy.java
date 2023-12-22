/*
 * Released under MIT License
 *
 * Copyright (©) 2023. Daniel Senften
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

package _31javafx.tictactoe;

import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

/**
 * The Strategy class represents a strategy for playing the game.
 * It provides methods for performing the computer's turn, finding winning and blocking moves,
 * and checking patterns on the game board.
 */
public class Strategy {

    private final ObservableList<Node> buttonList;

    /**
     * This class represents a strategy for playing the game.
     * It provides methods for performing the computer's turn, finding winning and blocking moves,
     * and checking patterns on the game board.
     */
    public Strategy(GridPane gameBoard) {
        buttonList = gameBoard.getChildren();
    }

    /**
     * Performs the computer's turn in the game by selecting the best possible move.
     *
     * @return the button where "O" should be set, or null if no move is available
     */
    public Button computerPlay() {
        Button nextMove = getWinningMove(); // Step 1

        if (nextMove == null) {
            nextMove = getBlockingMove();   // Step 2
        }

        if (nextMove == null && centerButton().getText().isEmpty()) {
            nextMove = centerButton();      // Step 3
        }

        if (nextMove == null) {
            nextMove = getOppositeCorner(); // Step 4
        }

        if (nextMove == null) {
            nextMove = getAvailableCorner(); // Step 5
        }

        if (nextMove == null) {
            nextMove = getAvailableSide(); // Step 6
        }

        if (nextMove != null) {
            nextMove.setText("O");
        }

        return nextMove;
    }

    /**
     * Retrieves the center button from the button list.
     *
     * @return the center button
     */
    private Button centerButton() {
        return (Button) buttonList.get(4);
    }

    /**
     * Retrieves an available side button from the button list.
     *
     * @return the available side button, or null if no side button is available
     */
    private Button getAvailableSide() {
        // Die Seitenflächen sind in den Positionen 1, 3, 5 und 7.
        int[] sides = new int[]{1, 3, 5, 7};

        for (int i : sides) {
            Button button = (Button) buttonList.get(i);
            if (button.getText().isEmpty()) {
                return button; // Eine freie Seitenfläche wurde gefunden.
            }
        }

        return null; // Es sind keine freien Seitenflächen vorhanden.
    }

    /**
     * Retrieves an available corner button from the button list.
     *
     * @return the available corner button, or null if no corner button is available
     */
    private Button getAvailableCorner() {
        // Die Ecken sind in den Positionen 0, 2, 6 und 8.
        int[] corners = new int[]{0, 2, 6, 8};

        for (int i : corners) {
            Button button = (Button) buttonList.get(i);
            if (button.getText().isEmpty()) {
                return button; // Eine freie Ecke wurde gefunden.
            }
        }

        return null; // Es sind keine freien Ecken vorhanden.
    }

    /**
     * Retrieves the opposite corner button for the computer player.
     *
     * @return the opposite corner button, or null if there is no opposite corner available
     */
    private Button getOppositeCorner() {
        // Überprüfe, ob eine Ecke vom computergesteuerten Spieler besetzt wurde
        // und das gegenüberliegende Feld noch frei ist.
        if (isO(0) && isEmpty(8)) {
            return (Button) buttonList.get(8);
        }

        if (isO(8) && isEmpty(0)) {
            return (Button) buttonList.get(0);
        }

        if (isO(2) && isEmpty(6)) {
            return (Button) buttonList.get(6);
        }

        if (isO(6) && isEmpty(2)) {
            return (Button) buttonList.get(2);
        }

        return null;  // Es gibt keine gegenüberliegende Ecke zum Belegen

    }

    /**
     * Checks if the button at the specified index is empty.
     *
     * @param index the index of the button to check
     * @return {@code true} if the button is empty, {@code false} otherwise
     */
    private boolean isEmpty(int index) {
        return ((Button) buttonList.get(index)).getText().isEmpty();
    }

    /**
     * Checks if the button at the specified index contains the value "O".
     *
     * @param index the index of the button to check
     * @return true if the button at the specified index contains "O", false otherwise
     */
    private boolean isO(int index) {
        return ((Button) buttonList.get(index)).getText().equals("O");
    }

    /**
     * This method is used to find a blocking move for the player.
     *
     * @return A Button object representing the blocking move. Returns null if no blocking move is found.
     */
    private Button getBlockingMove() {
        for (Node node : buttonList) {
            Button button = (Button) node;
            if (button.getText().isEmpty()) {
                button.setText("X"); // Setze temporär "X" für den USER Spieler.
                if (find3InARow()) { // Überprüfen, ob dieser Zug zu einem Gewinn für den USER führt.
                    button.setText(""); // Setze den Text wieder zurück.
                    return button; // Es gibt einen möglichen Gewinnzug für den USER Spieler, also blockiere diesen Zug.
                }
                button.setText(""); // Setze den Text zurück, falls dieser Zug nicht zum Gewinn Zug führt.
            }
        }
        return null; // Es wurde kein blockierender Zug gefunden.
    }

    /**
     * This method searches for a winning move for the computer player.
     * It iterates through the buttonList and checks if setting "O" at any button
     * will result in a win for the computer player.
     *
     * @return Button - the button where "O" should be set to win the game, or null if no winning move is found.
     */
    private Button getWinningMove() {
        for (Node node : buttonList) {
            Button button = (Button) node;
            if (button.getText().isEmpty()) {
                button.setText("O"); // Setze temporär "X" für den COMPUTER Spieler.
                if (find3InARow()) { // Überprüfen, ob dieser Zug zu einem Gewinn führt.
                    button.setText(""); // Setze den Text wieder zurück.
                    return button; // COMPUTER hat einen Gewinnzug, also returniere diesen Button.
                }
                button.setText(""); // Setze den Text zurück, falls dieser Zug nicht zum Gewinn führt.
            }
        }
        return null; // Es wurde kein Gewinnzug gefunden.
    }

    /**
     * Checks if there is a three-in-a-row pattern in the game.
     *
     * @return true if there is a three-in-a-row pattern, false otherwise
     */
    private boolean find3InARow() {
        // Reihen
        if (check3Buttons(0, 1, 2)) return true;
        if (check3Buttons(3, 4, 5)) return true;
        if (check3Buttons(6, 7, 8)) return true;

        // Spalten
        if (check3Buttons(0, 3, 6)) return true;
        if (check3Buttons(1, 4, 7)) return true;
        if (check3Buttons(2, 5, 8)) return true;

        // Diagonalen
        if (check3Buttons(0, 4, 8)) return true;
        return check3Buttons(2, 4, 6);// Keine Dreierreihe gefunden.
    }

    /**
     * Checks if three buttons have the same text.
     *
     * @param a the index of the first button in the buttonList
     * @param b the index of the second button in the buttonList
     * @param c the index of the third button in the buttonList
     * @return true if all three buttons have the same text, false otherwise
     */
    private boolean check3Buttons(int a, int b, int c) {
        String btn1 = ((Button) buttonList.get(a)).getText();
        String btn2 = ((Button) buttonList.get(b)).getText();
        String btn3 = ((Button) buttonList.get(c)).getText();

        if (btn1.isEmpty() || btn2.isEmpty() || btn3.isEmpty()) {
            return false; // Wenn eines der Felder leer ist, können sie nicht 3 gleiche Symbole haben.
        }

        // Prüft, ob alle drei Schaltflächen das gleiche Symbol haben.
        return (btn1.equals(btn2) && btn2.equals(btn3));
    }
}
