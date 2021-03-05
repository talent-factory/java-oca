package graphics.v1;

import graphics.Position;

import java.awt.*;

public abstract class Figure {

    /**
     * Position der Figur(en) auf dem Display. Pro Zeichnungselement wird
     * jeweils ein Referenzpunkt angenommen.
     */
    protected Position position;

    /**
     * Das Objekt zeichnet sich selbst.
     *
     * @param graphics zu verwendendes Grafikobjekt für die Darstellung
     */
    abstract public void draw(Graphics graphics);

}
