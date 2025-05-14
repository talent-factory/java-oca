package ch03;

public abstract class Figure {

    /**
     * Startkoordinaten der Figur.
     */
    private double x, y;
    
    /**
     * Konstruktor mit Koordinaten
     * 
     * @param x X-Koordinate
     * @param y Y-Koordinate
     */
    public Figure(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Standard-Konstruktor (setzt Koordinaten auf 0,0)
     */
    public Figure() {
        this(0.0, 0.0);
    }
    
    /**
     * Getter für die X-Koordinate
     * 
     * @return X-Koordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Setter für die X-Koordinate
     * 
     * @param x Neue X-Koordinate
     */
    public void setX(double x) {
        this.x = x;
    }
    
    /**
     * Getter für die Y-Koordinate
     * 
     * @return Y-Koordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Setter für die Y-Koordinate
     * 
     * @param y Neue Y-Koordinate
     */
    public void setY(double y) {
        this.y = y;
    }
    
    /**
     * Bewegt die Figur um den angegebenen Betrag
     * 
     * @param deltaX Änderung in X-Richtung
     * @param deltaY Änderung in Y-Richtung
     */
    public void move(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }
    
    /**
     * Berechnet den Abstand zu einer anderen Figur
     * 
     * @param other Andere Figur
     * @return Abstand als Euklidische Distanz
     */
    public double distanceTo(Figure other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Deklaration einer Zeichnungsmethode, welche später
     * durch meine spezialisierten Klassen implementiert
     * werden muss.
     */
    public abstract void draw();
}
