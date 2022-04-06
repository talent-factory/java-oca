package graphics.v4;

import java.awt.*;

@SuppressWarnings("all")
public class Compositum extends Container {

    /**
     * Moves this component to a new location. The top-left corner of
     * the new location is specified by the {@code x} and {@code y}
     * parameters in the coordinate space of this component's parent.
     *
     * @param x the <i>x</i>-coordinate of the new location's
     *          top-left corner in the parent's coordinate space
     * @param y the <i>y</i>-coordinate of the new location's
     *          top-left corner in the parent's coordinate space
     */
    @Override
    public void setLocation(int x, int y) {
        super.setLocation(x, y);
        for (Component component : getComponents()) {
            if (component instanceof Figure) {
                Figure figure = (Figure) component;
                figure.setLocation(component.getX() + x, component.getY() + y);
                if (component instanceof Line) {
                    Line line = (Line) figure;
                    line.getEnd().setLocation(
                            line.getEnd().getX() + x,
                            line.getEnd().getY() + y);
                }
            }
        }
    }

    /**
     * Erstellen einer 'deep copy' des Compositums.
     *
     * @return Kopie (Clone) des Compositums
     */
    @Override
    public Compositum clone() throws CloneNotSupportedException {
        Compositum clone = new Compositum();
        for (Component component : getComponents())
            if (component instanceof Figure figure)
                clone.add(figure.clone());
        return clone;
    }
}
