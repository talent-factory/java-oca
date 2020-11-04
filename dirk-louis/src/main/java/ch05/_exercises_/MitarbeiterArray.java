package ch05._exercises_;

@SuppressWarnings("unused")
class Mitarbeiter {

    private final String name;
    private final String vorname;
    protected int gehalt;

    Mitarbeiter(String name, String vorname, int gehalt) {
        this.name = name;
        this.vorname = vorname;
        this.gehalt = gehalt;
    }

    void datenAusgeben() {
        System.out.println("\n");
        System.out.println(" Name    : " + name);
        System.out.println(" Vorname : " + vorname);
        System.out.println(" Gehalt  : " + gehalt + " Euro");
    }

    void gehaltErhoehen(int erhoehung) {
        gehalt += erhoehung;
    }
}

// Die abgeleitete Klassen
class Lehrling extends Mitarbeiter {
    int abgelegtePruefungen;

    //Konstruktor setzt die Anzahl der Pr�fungen auf 0
    Lehrling(String name, String vorname, int gehalt) {
        // den Konstruktor der Basisklasse aufrufen
        super(name, vorname, gehalt);

        // Initialisierung der eigenen Datenelemente
        abgelegtePruefungen = 0;
    }
}

@SuppressWarnings("unused")
class Angestellter extends Mitarbeiter {
    final int MAX_HIERARHIE = 5;
    int hierarchiestufe;

    // Konstruktor
    Angestellter(String name, String vorname, int gehalt) {
        // den Konstruktor der Basisklasse aufrufen
        super(name, vorname, gehalt);

        // Initialisierung der eigenen Datenelemente
        hierarchiestufe = 0;
    }

    void befoerdern() {
        // falls noch möglich, befördern
        if (hierarchiestufe < MAX_HIERARHIE)
            hierarchiestufe++;
    }
}

class Chef extends Mitarbeiter {
    // keine Erweiterungen

    // Konstruktor von Chef ruft nur den Konstruktor
    // der Basisklasse auf
    Chef(String name, String vorname, int gehalt) {
        super(name, vorname, gehalt);
    }

    // beim Gehalt erhölt der Chef mehr
    void gehaltErhoehen(int erhoehung) {
        gehalt += 2 * erhoehung;
    }
}


public class MitarbeiterArray {
    public static void main(String[] args) {
        Mitarbeiter[] personalListe = new Mitarbeiter[5];

        personalListe[0] = new Angestellter("Holger", "Lehrling", 3000);
        personalListe[1] = new Angestellter("Hans", "Angestellter", 3000);
        personalListe[2] = new Lehrling("Kuno", "Lehrling", 700);
        personalListe[3] = new Chef("El", "Chef", 7000);
        personalListe[4] = new Angestellter("Hugo", "Angestellter", 3500);

        // alle Mitarbeiter ausgeben
        for (Mitarbeiter mitarbeiter : personalListe)
            mitarbeiter.datenAusgeben();
    }
}
