/*
 * Released under MIT License
 *
 * Copyright (©) 2025. Daniel Senften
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

import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import lombok.Getter;

/**
 * Datenmodell für das TicTacToe-Spiel.
 * Diese Klasse verwaltet den Spielzustand, die Spiellogik und die Spielregeln.
 * Sie verwendet das Property-Pattern von JavaFX, um Änderungen am Spielzustand
 * zu beobachten und reagiert darauf.
 */
public class GameModel {

    /** Spielfeldgröße (3x3) */
    private final int SIZE = 3;
    
    /** Das Spielfeld als 2D-Array */
    private final Player[][] board = new Player[SIZE][SIZE];
    
    /** Property für den aktuellen Spieler (Observable) */
    private final ReadOnlyObjectWrapper<Player> currentPlayer = new ReadOnlyObjectWrapper<>(Player.X);
    
    /** Property für den Gewinner (Observable) */
    private final ReadOnlyObjectWrapper<Player> winner = new ReadOnlyObjectWrapper<>(Player.EMPTY);

    /** Gibt an, ob das Spiel beendet ist */
    @Getter
    private boolean gameOver = false;

    /**
     * Konstruktor, der das Spielfeld initialisiert.
     */
    public GameModel() {
        resetGame();
    }

    /**
     * Setzt das Spiel zurück, indem alle Felder geleert werden und
     * der erste Spieler (X) beginnt.
     */
    public void resetGame() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = Player.EMPTY;
            }
        }
        currentPlayer.set(Player.X);
        winner.set(Player.EMPTY);
        gameOver = false;
    }

    /**
     * Führt einen Spielzug an der angegebenen Position durch,
     * wenn der Zug gültig ist.
     *
     * @param row Zeilenindex (0-2)
     * @param col Spaltenindex (0-2)
     * @return true, wenn der Zug erfolgreich war, sonst false
     */
    public boolean makeMove(int row, int col) {
        // Überprüfe, ob der Zug gültig ist
        if (gameOver || row < 0 || row >= SIZE || col < 0 || col >= SIZE || board[row][col] != Player.EMPTY) {
            return false;
        }

        // Setze den Spielzug
        board[row][col] = currentPlayer.get();

        // Überprüfe, ob der aktuelle Spieler gewonnen hat
        if (checkWin(currentPlayer.get())) {
            winner.set(currentPlayer.get());
            gameOver = true;
            return true;
        }

        // Überprüfe auf Unentschieden
        boolean isFull = true;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == Player.EMPTY) {
                    isFull = false;
                    break;
                }
            }
            if (!isFull) break;
        }

        if (isFull) {
            gameOver = true;
            return true;
        }

        // Spieler wechseln
        currentPlayer.set(currentPlayer.get() == Player.X ? Player.O : Player.X);
        return true;
    }

    /**
     * Überprüft, ob ein Spieler gewonnen hat.
     *
     * @param player Der zu überprüfende Spieler
     * @return true, wenn der Spieler gewonnen hat, sonst false
     */
    private boolean checkWin(Player player) {
        // Zeilen überprüfen
        for (int i = 0; i < SIZE; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
        }

        // Spalten überprüfen
        for (int i = 0; i < SIZE; i++) {
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                return true;
            }
        }

        // Diagonalen überprüfen
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }
        return board[0][2] == player && board[1][1] == player && board[2][0] == player;
    }

    /**
     * Gibt den Spieler an der angegebenen Position zurück.
     *
     * @param row Zeilenindex (0-2)
     * @param col Spaltenindex (0-2)
     * @return Der Spieler an der Position (EMPTY, X oder O)
     */
    public Player getCell(int row, int col) {
        return board[row][col];
    }

    /**
     * Gibt die Property für den aktuellen Spieler zurück.
     * Kann für Binding und Listening verwendet werden.
     *
     * @return ReadOnlyObjectProperty des aktuellen Spielers
     */
    public ReadOnlyObjectProperty<Player> currentPlayerProperty() {
        return currentPlayer.getReadOnlyProperty();
    }

    /**
     * Gibt den aktuellen Spieler zurück.
     *
     * @return Der aktuelle Spieler (X oder O)
     */
    public Player getCurrentPlayer() {
        return currentPlayer.get();
    }

    /**
     * Gibt die Property für den Gewinner zurück.
     * Kann für Binding und Listening verwendet werden.
     *
     * @return ReadOnlyObjectProperty des Gewinners
     */
    public ReadOnlyObjectProperty<Player> winnerProperty() {
        return winner.getReadOnlyProperty();
    }

    /**
     * Gibt den Gewinner zurück.
     *
     * @return Der Gewinner (EMPTY, wenn kein Gewinner)
     */
    public Player getWinner() {
        return winner.get();
    }

    /**
     * Enum für die möglichen Spieler und Feldzustände.
     * EMPTY: Leeres Feld
     * X: Spieler X
     * O: Spieler O
     */
    public enum Player {EMPTY, X, O}
}
