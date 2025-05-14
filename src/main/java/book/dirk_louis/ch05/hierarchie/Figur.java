package book.dirk_louis.ch05.hierarchie;


public abstract class Figur {

    // Klassenvariable - Diese existiert nur einmal.
    private static int count = 0;

    private final int m_xKoord, m_yKoord;  // xy-Koordinate der Figur

    public Figur(int x, int y) {
        m_xKoord = x;
        m_yKoord = y;
        count++;
    }

    /**
     * Abstrakte Methode zum Zeichnen der Figur
     */
    abstract void zeichnen();
    
    /**
     * Gibt die aktuelle Position der Figur aus
     */
    public void zeigePosition() {
        System.out.println("Position: (" + m_xKoord + ", " + m_yKoord + ")");
    }
    
    /**
     * Berechnet den Abstand zu einer anderen Figur
     * @param andereFigur Die andere Figur
     * @return Abstand als Euklidische Distanz
     */
    public double berechneAbstand(Figur andereFigur) {
        int dx = this.m_xKoord - andereFigur.getX();
        int dy = this.m_yKoord - andereFigur.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    /**
     * Getter für die X-Koordinate
     * @return X-Koordinate
     */
    public int getX() {
        return m_xKoord;
    }
    
    /**
     * Getter für die Y-Koordinate
     * @return Y-Koordinate
     */
    public int getY() {
        return m_yKoord;
    }

    /**
     * Gibt die Anzahl der erstellten Figuren zurück
     * @return Anzahl der Figuren
     */
    public static int getCount() {
        return count;
    }
}
