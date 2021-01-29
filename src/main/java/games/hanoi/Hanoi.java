package games.hanoi;

import stdlib.StdDraw;

/**
 * Erstellt einen Turm von Hanoi mit einer vordefinierten Anzahl an Scheiben.
 */
public class Hanoi {

    // Konstanten
    private static final int WIDTH = 200; // Maximale Breite der Scheiben
    private static final int HEIGHT = 20; // Höhe der Scheiben

    // Eigenschaft(en)
    private final int numberOfDiscs;
    private final Pole a, b, c;

    /**
     * Erstellt den Turm von Hanoi mit der angegebenen Anzahl Scheinem
     *
     * @param numberOfDiscs Anzahl darzustellender Scheiben
     */
    public Hanoi(int numberOfDiscs) {
        this.numberOfDiscs = numberOfDiscs;

        a = new Pole(0, numberOfDiscs);
        b = new Pole(1);
        c = new Pole(2);
        draw();
    }

    /**
     * Methode zum Lösen des Turms von Hanoi.
     */
    private void solve() {
        hanoi(numberOfDiscs, a, b, c);
    }

    /**
     * Rekursiver Funktionsaufruf zur Lösung des Turms von Hanoi. Dieser
     * Algorithmus ist unter Wikipedia sehr gur erklärt.
     *
     * @see <a href="https://de.wikipedia.org/wiki/T%C3%BCrme_von_Hanoi">Türme von Hanoi</a>
     *
     * @param i Anzahl Scheiben
     * @param a Startstange
     * @param b Temporäre Stange
     * @param c Zielstange
     */
    private void hanoi(int i, Pole a, Pole b, Pole c) {
        if (i == 0) return;
        hanoi(i - 1, a, c, b);
        c.add(a.remove());
        draw();
        hanoi(i - 1, b, a, c);
    }

    /**
     * Zeichnet den aktuallen Status der Türme.
     */
    private void draw() {
        StdDraw.clear();

        a.draw();
        b.draw();
        c.draw();

        StdDraw.show();
        StdDraw.pause(500);
    }

    /**
     * Starten des Turms von Hanoi.
     *
     * @param args Anzahle Scheiben auf dem Turm
     */
    public static void main(String[] args) {

        int n = (args.length > 0) ? Integer.parseInt(args[0]) : 5;

        // Setzen der Fenstergrösse und der Skalierung
        StdDraw.setCanvasSize(4 * WIDTH, (n + 3) * HEIGHT);
        StdDraw.setXscale(-1, 3);
        StdDraw.setYscale(-0.5, n + 4);
        StdDraw.enableDoubleBuffering();

        Hanoi tower = new Hanoi(n);
        tower.solve();
    }
}
