package games.tictactoe;

import lombok.Data;

import static java.lang.System.out;

/**
 * Abbild des Spielfeldes.
 */
@Data
public class Board {

    static final int ROWS = 3;
    static final int COLS = 3;

    private Cell[][] cells;
    private int currentRow, currentCol;

    /**
     * Initiales, leeres Spielfeld.
     */
    public Board() {
        cells = new Cell[ROWS][COLS];
        for (int row = 0; row < ROWS; row++)
            for (int col = 0; col < COLS; col++)
                cells[row][col] = new Cell();
    }

    /**
     * Initialisieren des Spielfeldes.
     */
    public void init() {
        for (int row = 0; row < ROWS; row++)
            for (int col = 0; col < COLS; col++)
                cells[row][col].clear();
    }

    /**
     * Zeichnet das aktuelle Spielfeld.
     */
    public void paint() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                cells[row][col].paint();
                if (col < COLS - 1)
                    out.print("|");
            }
            out.println();
            if (row < ROWS - 1)
                out.println("-----------");
        }
        out.println();
    }

    public boolean hasWon(Content currentPlayer) {
        return ((cells[currentRow][0].getContent() == currentPlayer
                && cells[currentRow][1].getContent() == currentPlayer
                && cells[currentRow][2].getContent() == currentPlayer)

                ||
                (cells[0][currentCol].getContent() == currentPlayer
                        && cells[1][currentCol].getContent() == currentPlayer
                        && cells[2][currentCol].getContent() == currentPlayer)

                ||
                (currentRow == currentCol
                        && cells[0][0].getContent() == currentPlayer
                        && cells[1][1].getContent() == currentPlayer
                        && cells[2][2].getContent() == currentPlayer)

                || 
                (currentRow + currentCol == 2
                        && cells[0][2].getContent() == currentPlayer
                        && cells[1][1].getContent() == currentPlayer
                        && cells[2][0].getContent() == currentPlayer));
    }

    /**
     * Überprüft, ob das Spiel unentschieden ausgegangen ist. Dies ist dann
     * der Fall, wenn keine leere Zelle mehr vorhanden ist.
     *
     * @return TRUE, wenn das Spiel unentschieden ausgegangen ist
     */
    public boolean isDraw() {
        for (int row = 0; row < ROWS; ++row) {
            for (int col = 0; col < COLS; ++col) {
                if (cells[row][col].getContent() == Content.EMPTY)
                    return false;
            }
        }
        return true;
    }
}
