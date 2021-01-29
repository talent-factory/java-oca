package games.hanoi;

import stdlib.StdDraw;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repräsentation eine einzelnen Stange im Turm von Hanoi
 */
public class Pole {

    protected static int numberOfDiscs; // Anzahl Scheiben
    private final int position;         // Position/Koordinate der Stange
    private final List<Disc> discs = new ArrayList<>();

    /**
     * Erstellt eine leere Stange
     */
    public Pole(int position) {
        this.position = position;
    }

    /**
     * Erstellt eine einzelne Stange mit der angegebenen Anzahl Scheiben.
     *
     * @param numberOfDisc Anzahl Scheiben
     */
    public Pole(int position, int numberOfDisc) {
        this(position);

        Pole.numberOfDiscs = numberOfDisc;

        for (int i = 0; i < numberOfDiscs; i++) {
            Color color = Color.getHSBColor(1.0f * i / numberOfDiscs, 0.7f, 0.7f);
            discs.add(new Disc((numberOfDiscs - i), color));
        }
    }

    /**
     * Hinzufügen einer neuen Scheibe. Diese wird immer am Schluss (oben)
     * angefügt.
     *
     * @param disc Hinzuzufügende Scheibe
     */
    public void add(Disc disc) {
        discs.add(disc);
    }

    /**
     * Entfernen der obersten Scheibe. Dies ist in jedem Fall die kleinste
     * Scheibe des aktuellen Stapels.
     *
     * @return oberste Scheibe des Stapels/der Stange
     */
    public Disc remove() {
        return discs.remove(discs.size() - 1);
    }

    /**
     * Zeichnet die aktuelle Stande und alle vorhandenen Scheiben.
     */
    public void draw() {
        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.setPenRadius(0.002);
        StdDraw.line(position, 0, position, numberOfDiscs);

        for (int i = 0; i < discs.size(); i++) {
            discs.get(i).draw(position, i);
        }
    }
}
