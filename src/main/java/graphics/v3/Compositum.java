package graphics.v3;

import java.awt.*;
import java.util.ArrayList;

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
        for (Component component : getAllComponents()) {
            if (component instanceof Figure figure) {
                figure.setLocation(component.getX() + x, component.getY() + y);
                if (component instanceof Line line) {
                    line.getEnd().setLocation(
                            line.getEnd().getX() + x,
                            line.getEnd().getY() + y);
                }
            }
        }
    }

    /**
     * Liefert alle Komponenten in unserer rekursiven Struktur.
     *
     * @return Liste aller Komponenten
     */
    public ArrayList<Component> getAllComponents() {
        Component[] components = getComponents();
        ArrayList<Component> list = new ArrayList<>();
        for (Component component : components) {
            list.add(component);
            if (component instanceof Compositum container)
                list.addAll(container.getAllComponents());
        }
        return list;
    }

}
