package ch05;

@SuppressWarnings("all")
public abstract class Angestellter extends Mitarbeiter {

    private final int MAX_HIERARCHY = 5;
    private int hierarchiestufe;

    // Konstruktor
    Angestellter(String name, String vorname, int gehalt) {
        // den Konstruktor der Basisklasse aufrufen
        super(name, vorname, gehalt);

        // Initialisierung der eigenen Felder
        hierarchiestufe = 0;
    }

    void befoerdern() {
        // falls noch möglich, befördern
        if (hierarchiestufe < MAX_HIERARCHY)
            hierarchiestufe++;
    }
}
