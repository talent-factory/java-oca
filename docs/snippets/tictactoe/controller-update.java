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