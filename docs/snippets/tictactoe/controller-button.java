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