package games.hanoi;

import stdlib.StdDraw;

import java.awt.*;

public class Disc {

    private final double size; // Grösse/Dicke der Scheibe
    private final Color color; // Farbe der Scheibe

    public Disc(int discNumber, Color color) {
        this.size = 0.5 * discNumber / Pole.numberOfDiscs;
        this.color = color;
    }

    /**
     * Zeichnet die aktuelle Scheibe.
     *
     * @param pole Position des Stabes
     * @param disc Position der Scheibe
     */
    public void draw(int pole, int disc) {
        StdDraw.setPenColor(color);
        StdDraw.setPenRadius(0.035); // Stiftgrösse für die Scheibe
        
        StdDraw.line(pole - size / 2, disc, pole + size / 2, disc);
    }
}
