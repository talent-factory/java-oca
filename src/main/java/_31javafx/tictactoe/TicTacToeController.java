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

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;

/**
 * Controller-Klasse für das TicTacToe-Spiel.
 * Verbindet die FXML-View mit dem Spielmodell und stellt
 * die Interaktionslogik bereit.
 */
public class TicTacToeController {

    /** GridPane, das als Spielfeld dient */
    @FXML
    private GridPane gameBoard;

    /** Label zur Anzeige des Spielstatus */
    @FXML
    private Label statusLabel;

    /** Button zum Zurücksetzen des Spiels */
    @FXML
    private Button resetButton;

    /** Das Spielmodell mit der Spiellogik */
    private GameModel gameModel;
    
    /** 2D-Array mit Spielfeldbuttons */
    private Button[][] buttons;

    /**
     * Wird beim Laden der FXML-Datei automatisch aufgerufen.
     * Initialisiert das Spielmodell, erstellt das Spielfeld und
     * richtet Event-Listener ein.
     */
    @FXML
    private void initialize() {
        gameModel = new GameModel();
        buttons = new Button[3][3];

        // Spielfeld erstellen
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                Button button = createButton(row, col);
                buttons[row][col] = button;
                gameBoard.add(button, col, row);
            }
        }

        // Spielstatus anzeigen
        updateStatusLabel();

        // Listener für Spielerwechsel einrichten
        gameModel.currentPlayerProperty().addListener((obs, oldPlayer, newPlayer) -> {
            updateStatusLabel();
        });

        // Listener für Gewinner einrichten
        gameModel.winnerProperty().addListener((obs, oldWinner, newWinner) -> {
            if (newWinner != GameModel.Player.EMPTY) {
                statusLabel.setText("Spieler " + newWinner + " hat gewonnen!");
            } else if (gameModel.isGameOver()) {
                statusLabel.setText("Unentschieden!");
            }
        });
    }

    /**
     * Erstellt einen Button für das Spielfeld an der angegebenen Position.
     *
     * @param row Zeilenindex des Buttons
     * @param col Spaltenindex des Buttons
     * @return Der erstellte Button
     */
    private Button createButton(int row, int col) {
        Button button = new Button();
        button.setMinSize(80, 80);
        button.setPrefSize(80, 80);
        button.setFont(Font.font(36));
        button.setAlignment(Pos.CENTER);

        // Event-Handler für Klicks auf den Button
        button.setOnAction(event -> {
            if (!gameModel.isGameOver() && gameModel.makeMove(row, col)) {
                updateButton(row, col);
            }
        });

        return button;
    }

    /**
     * Aktualisiert die Anzeige eines Buttons basierend auf dem Spielfeldinhalt.
     *
     * @param row Zeilenindex des zu aktualisierenden Buttons
     * @param col Spaltenindex des zu aktualisierenden Buttons
     */
    private void updateButton(int row, int col) {
        GameModel.Player player = gameModel.getCell(row, col);
        Button button = buttons[row][col];

        switch (player) {
            case X:
                button.setText("X");
                button.getStyleClass().add("x-button");
                break;
            case O:
                button.setText("O");
                button.getStyleClass().add("o-button");
                break;
            default:
                button.setText("");
                break;
        }
    }

    /**
     * Aktualisiert das Status-Label basierend auf dem aktuellen Spielzustand.
     */
    private void updateStatusLabel() {
        if (!gameModel.isGameOver()) {
            statusLabel.setText("Spieler " + gameModel.getCurrentPlayer() + " ist am Zug");
        }
    }

    /**
     * Event-Handler für den Reset-Button.
     * Setzt das Spiel zurück und aktualisiert die Benutzeroberfläche.
     */
    @FXML
    private void handleReset() {
        gameModel.resetGame();

        // Spielfeld zurücksetzen
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setText("");
                buttons[row][col].getStyleClass().removeAll("x-button", "o-button");
            }
        }

        updateStatusLabel();
    }
}
