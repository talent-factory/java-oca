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