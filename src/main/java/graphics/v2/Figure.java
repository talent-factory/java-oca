package graphics.v2;

import graphics.Position;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.awt.*;

@Data
@EqualsAndHashCode(callSuper = false)
public abstract class Figure extends Container {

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
