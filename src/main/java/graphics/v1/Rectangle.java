package graphics.v1;

import graphics.Figure;
import graphics.Position;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.awt.*;

@Data
@EqualsAndHashCode(callSuper = true)
public class Rectangle extends Figure {

    /**
     * Länge und Breite des Rechteckes.
     */
    private final int height, width;

    /**
     * Erstellen eines neuen Rechteckes an der Position [0,0].
     *
     * @param height Länge des Rechteckes
     * @param width  Breite des Rechteckes
     */
    public Rectangle(int height, int width) {
        this(new Position(), height, width);
    }

    /**
     * Erstellen eines neuen Rechteckes. Die Position [x,y] entspricht
     * der oberen, linken Ecke des Rechteckes.
     *
     * @param position Position des Rechteckes auf dem Display
     * @param height   Länge des Rechteckes
     * @param width    Breite des Rechteckes
     */
    public Rectangle(Position position, int height, int width) {
        this.setPosition(position);
        this.height = height;
        this.width = width;
    }

    /**
     * Erstellen eines neuen Rechteckes. Die Position [x,y] entspricht
     * der oberen, linken Ecke des Rechteckes.
     *
     * @param x      Position des Rechteckes auf dem Display
     * @param y      Position des Rechteckes auf dem Display
     * @param height Länge des Rechteckes
     * @param width  Breite des Rechteckes
     */
    public Rectangle(int x, int y, int height, int width) {
        this(new Position(x, y), height, width);
    }

    @Override
    public void draw(Graphics graphics) {
        graphics.drawRect(
                position.getX(),
                position.getY(),
                width, height);
    }

}
