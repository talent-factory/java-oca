package graphics.v4;

import javax.swing.*;
import java.awt.*;

/**
 * Die Klasse Display stellt ein Fenster auf dem Bildschirm zur Verfügung, in welchem
 * Figur-Objekte dargestellt werden können. Man könnte auch sagen: Die ist unser
 * Editor, mit welchem wir unsere Grafikobjekte zeichnen.
 */
public class Display extends JFrame {

    /**
     * Die Liste der dargestellten Figur-Objekte
     */
    private Compositum content;

    /**
     * Konstruktor. Initialisiert das Fenster in der Mitte des Bildschirms und erzeugt ein
     * JFrame-Objekt, auf welchem die Figuren gezeichnet werden.
     */
    public Display(Compositum compositum) {

        this.content = compositum;

        Dimension windowSize = new Dimension(600, 600);
        setSize(windowSize);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int windowPositionX = (screenSize.width - windowSize.width) / 2;
        int windowPositionY = (screenSize.height - windowSize.height) / 2;
        Point windowPosition = new Point(windowPositionX, windowPositionY);
        setLocation(windowPosition);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        createAndAddDrawingPanel();

        setTitle("Zeichenbrett");
        setResizable(false);
        setVisible(true);
    }

    /**
     * Erstellt und fügt unser 'Zeichenbrett' hinzu.
     */
    private void createAndAddDrawingPanel() {
        add(new JPanel() {
            // Die paintComponent()-Methode wird automatisch aufgerufen, wenn
            // irgendwer die repaint()-Methode beim display aufruft.
            @Override
            protected void paintComponent(Graphics graphics) {
                super.paintComponent(graphics);
                draw(graphics);
            }
        });
    }

    /**
     * Zeichnet alle Figuren.
     *
     * @param graphics Referenz auf das Graphics-Objekt zum zeichnen.
     */
    private void draw(Graphics graphics) {
        for (Component component : content.getComponents()) {
            if (component instanceof Figure) {
                Figure figure = (Figure) component;
                figure.draw(graphics);
            }
        }
    }

    /**
     * Zeichnet alle Figuren auf dem Display.
     */
    public void display() {
        repaint();
    }

    /**
     * Erstellt ein neues Zustandsobt gemäss Memento-Pattern
     *
     * @return Aktueller Zustand
     */
    public CompositumState createState() {
        return new CompositumState(content);
    }

    /**
     * Macht die letzte Statusänderung wieder rükgängig.
     *
     * @param state Letzter Zustand
     */
    public void undo(CompositumState state) {
        content = state.getContent();
    }
}
