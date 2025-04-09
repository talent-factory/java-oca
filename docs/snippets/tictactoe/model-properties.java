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