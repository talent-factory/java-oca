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