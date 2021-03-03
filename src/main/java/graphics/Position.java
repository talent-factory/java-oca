package graphics;

import lombok.Data;

/**
 * Positionsobjekt für die Grafikelemente
 */
@Data
public class Position {

    /**
     * [x,y] Koordinaten des aktuellen Punktes auf unserem Koordinatennetz
     * resp. auf unserer Zeichnung.
     */
    private int x, y;

    /**
     * Erstellen eines neuen Positionsobjektes.
     *
     * @param x Koordinate auf dem Display
     * @param y Koordinate auf dem Display
     */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Position() {
        x = 0;
        y = 0;
    }

}
