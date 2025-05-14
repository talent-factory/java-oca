package book.dirk_louis.ch05;

public class IchZaehlMich {

    static int m_klassenvariable = 0;
    int m_instanzvariable = 0;
    private final int id;

    public IchZaehlMich() {
        m_instanzvariable++;
        m_klassenvariable++;
        this.id = m_klassenvariable; // Jede Instanz bekommt eine eindeutige ID
        System.out.print(" Inst.variable = " + m_instanzvariable);
        System.out.println("\t Klas.variable = " + m_klassenvariable);
    }
    
    /**
     * Gibt die ID dieser Instanz zurück
     * @return ID der Instanz
     */
    public int getId() {
        return id;
    }
    
    /**
     * Gibt die Gesamtzahl der erstellten Instanzen zurück
     * @return Anzahl der Instanzen
     */
    public static int getAnzahlInstanzen() {
        return m_klassenvariable;
    }
}
