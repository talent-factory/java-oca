package games.tictactoe;

import lombok.Data;

import static java.lang.System.out;

/**
 * Abbild einer einzelnen Zelle.
 */
@Data
public class Cell {

    // Zelleninhalt
    private Content content;

    /**
     * Erstellen einer neuen Zelle.
     */
    public Cell() {
        clear();
    }

    /**
     * Löscht den Inhalt dieser Zelle
     */
    public void clear() {
        content = Content.EMPTY;
    }

    /**
     * Ausgabe der aktuellen Zelle.
     */
    public void paint() {
        switch (content) {
            case CROSS -> out.print(" X ");
            case CIRCLE -> out.print(" O ");
            case EMPTY -> out.print("   ");
        }
    }

}
