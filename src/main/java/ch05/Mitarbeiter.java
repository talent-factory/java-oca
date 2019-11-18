package ch05;

public class Mitarbeiter {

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
