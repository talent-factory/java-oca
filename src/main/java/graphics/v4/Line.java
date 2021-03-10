package graphics.v4;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.awt.*;

@Data
@EqualsAndHashCode(callSuper = true)
public class Line extends Figure {

    /**
     * Endposition der Linie auf dem Display.
     */
    private Point end;

    /**
     * Erstellen einer neuen Linie. Die Position [x,y] entspricht der
     * Startposition der Linie auf dem Display.
     *
     * @param start Startposition der Linie auf dem Display
     * @param end   Endposition der Linie auf dem Display
     */
    public Line(Point start, Point end) {
        this.setLocation(start);
        this.end = end;
    }

    /**
     * Erstellen einer neuen Linie. Die Position [x,y] entspricht der
     * Startposition der Linie auf dem Display.
     *
     * @param x    Startposition der Linie auf dem Display
     * @param y    Startposition der Linie auf dem Display
     * @param endX Endposition der Linie auf dem Display
     * @param endY Endposition der Linie auf dem Display
     */
    public Line(int x, int y, int endX, int endY) {
        this(new Point(x, y), new Point(endX, endY));
    }

    @Override
    public void draw(Graphics graphics) {
        graphics.drawLine(
                getX(), getY(),
                end.x, end.y);
    }

    /**
     * Für die Historisierung müssen wir die 'deep copy' Funktion sicherstellen.
     *
     * @return exakte Kopie (keine Referenz) des Objektes
     */
    @Override
    public Figure clone() {
        return new Line(getLocation(), end.getLocation());
    }

}
