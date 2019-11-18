package ch05;

public class Chef extends Mitarbeiter {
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
