package graphics.v4;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.awt.*;

@Data
@EqualsAndHashCode(callSuper = false)
public abstract class Figure extends Container {

    /**
     * Das Objekt zeichnet sich selbst.
     *
     * @param graphics zu verwendendes Grafikobjekt für die Darstellung
     */
    public abstract void draw(Graphics graphics);

}
