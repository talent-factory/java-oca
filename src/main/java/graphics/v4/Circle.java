package graphics.v4;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.awt.*;

@Data
@EqualsAndHashCode(callSuper = true)
public class Circle extends Figure {

    /**
     * Radius des Kreises.
     */
    private final int radius;

    /**
     * Erstellen eines neuen Kreises.
     *
     * @param radius Radius des Kreises
     */
    public Circle(int radius) {
        this(new Point(), radius);
    }

    /**
     * Erstellen eines neuen Kreises.
     *
     * @param point Position des Kreises auf dem Display
     * @param radius   Radius des Kreises
     */
    public Circle(Point point, int radius) {
        this.setLocation(point);
        this.radius = radius;
    }

    /**
     * Erstellen eines neuen Kreises.
     *
     * @param x      Position des Kreises auf dem Display
     * @param y      Position des Kreises auf dem Display
     * @param radius Radius des Kreises
     */
    public Circle(int x, int y, int radius) {
        this(new Point(x, y), radius);
    }

    @Override
    public void draw(Graphics graphics) {
        int diameter = radius * 2;
        graphics.drawOval(
                getX() - radius,
                getY() - radius,
                diameter, diameter);
    }

    /**
     * Für die Historisierung müssen wir die 'deep copy' Funktion sicherstellen.
     *
     * @return exakte Kopie (keine Referenz) des Objektes
     */
    @Override
    public Figure clone() {
        return new Circle(getLocation(), radius);
    }

}
