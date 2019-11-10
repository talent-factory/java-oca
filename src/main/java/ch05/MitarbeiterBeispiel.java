package ch05;

@SuppressWarnings("all")
class Mitarbeiter {
    String m_name;
    String m_vorname;
    int m_gehalt;

    Mitarbeiter(String name, String vorname, int gehalt) {
        m_name = name;
        m_vorname = vorname;
        m_gehalt = gehalt;
    }

    void datenAusgeben() {
        System.out.println("\n");
        System.out.println(" Name    : " + m_name);
        System.out.println(" Vorname : " + m_vorname);
        System.out.println(" Gehalt  : " + m_gehalt + " Euro");
    }

    void gehaltErhoehen(int erhoehung) {
        m_gehalt += erhoehung;
    }
}

@SuppressWarnings("all")
class Lehrling extends Mitarbeiter {
    int abgelegtePruefungen;

    // Konstruktor setzt die Anzahl der Pr�fungen auf 0
    Lehrling(String name, String vorname, int gehalt) {
        // den Konstruktor der Basisklasse aufrufen
        super(name, vorname, gehalt);

        // Initialisierung der eigenen Felder
        abgelegtePruefungen = 0;
    }
}

@SuppressWarnings({"FieldCanBeLocal", "unused"})
class Angestellter extends Mitarbeiter {
    private final int MAX_HIERARHIE = 5;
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

    // beim Gehalt erh�lt der Chef mehr
    void gehaltErhoehen(int erhoehung) {
        m_gehalt += 2 * erhoehung;
    }
}


public class MitarbeiterBeispiel {
    public static void main(String[] args) {

        Mitarbeiter[] personalListe = new Mitarbeiter[3];

        personalListe[0] = new Chef("Groucho", "Marx", 8000);
        personalListe[1] = new Angestellter("hico", "Marx", 4000);
        personalListe[2] = new Lehrling("Harpo", "Marx", 1000);

        // Daten ausgeben
        for (Mitarbeiter mitarbeiter : personalListe) {
            mitarbeiter.datenAusgeben();
        }

        // Gehalt erh�hen
        for (Mitarbeiter mitarbeiter : personalListe) {
            mitarbeiter.gehaltErhoehen(1000);
        }

        // Daten ausgeben
        for (Mitarbeiter mitarbeiter : personalListe) {
            mitarbeiter.datenAusgeben();
        }

    }
}

