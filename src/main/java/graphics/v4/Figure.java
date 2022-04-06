package graphics.v4;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.awt.*;

@Data
@EqualsAndHashCode(callSuper = false)
public abstract class Figure extends Container implements Cloneable {

    /**
     * Das Objekt zeichnet sich selbst.
     *
     * @param graphics zu verwendendes Grafikobjekt für die Darstellung
     */
    public abstract void draw(Graphics graphics);

    /**
     * Für die Historisierung müssen wir die 'deep copy' Funktion sicherstellen.
     *
     * @return exakte Kopie (keine Referenz) des Objektes
     */
    @Override
    abstract public Figure clone();
}
