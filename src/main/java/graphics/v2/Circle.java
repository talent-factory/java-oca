package graphics.v2;

import graphics.Position;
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
        this(new Position(), radius);
    }

    /**
     * Erstellen eines neuen Kreises.
     *
     * @param position Position des Kreises auf dem Display
     * @param radius   Radius des Kreises
     */
    public Circle(Position position, int radius) {
        this.setPosition(position);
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
        this(new Position(x, y), radius);
    }

    @Override
    public void draw(Graphics graphics) {
        int diameter = radius * 2;
        graphics.drawOval(
                position.getX() - radius,
                position.getY() - radius,
                diameter, diameter);
    }

}
