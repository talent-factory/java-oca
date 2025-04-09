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

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

/**
 * Hauptklasse für die TicTacToe-JavaFX-Anwendung.
 * Startet die Anwendung und lädt die FXML-UI-Definition.
 */
public class TicTacToeApp extends Application {

    /**
     * Hauptmethode zum Starten der Anwendung.
     *
     * @param args Kommandozeilenargumente (nicht verwendet)
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Wird aufgerufen, wenn die Anwendung gestartet wird.
     * Lädt die FXML-Datei, erstellt die Szene und zeigt das Hauptfenster an.
     *
     * @param primaryStage Das Hauptfenster der Anwendung
     * @throws Exception Wenn die FXML-Datei nicht geladen werden kann
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        // FXML-Datei laden
        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("TicTacToe.fxml")));

        // Szene erstellen
        Scene scene = new Scene(root, 400, 400);

        // Fenster konfigurieren und anzeigen
        primaryStage.setTitle("Tic Tac Toe");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }
}
