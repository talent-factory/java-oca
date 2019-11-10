package ch05;

// Die Basisklasse
@SuppressWarnings({"FieldCanBeLocal", "unused"})
abstract class Figur {
    private int m_xKoord, m_yKoord;  //xy.Koordinate der Figur

    Figur(int x, int y) {
        m_xKoord = x;
        m_yKoord = y;
    }

    abstract void zeichnen();
}

// Abgeleitete Klasse
@SuppressWarnings({"FieldCanBeLocal", "unused"})
class Kreis extends Figur {
    private int m_radius;

    Kreis(int x, int y, int r) {
        super(x, y);
        m_radius = r;
    }

    void zeichnen() {
        System.out.println(" Zeichnen-Methode fuer Kreise");
    }
}

// Abgeleitete Klasse
@SuppressWarnings({"FieldCanBeLocal", "unused"})
class Rechteck extends Figur {
    private int m_breite, m_laenge;

    Rechteck(int x, int y, int l, int b) {
        super(x, y);
        m_laenge = l;
        m_breite = b;
    }

    void zeichnen() {
        System.out.println(" Zeichnen-Methode fuer Rechtecke");
    }
}

// Abgeleitete Klasse
@SuppressWarnings({"FieldCanBeLocal", "unused"})
class Linie extends Figur {
    private int m_endpX, m_endpY;

    Linie(int ax, int ay, int ex, int ey) {
        super(ax, ay);
        m_endpX = ex;
        m_endpY = ey;
    }

    void zeichnen() {
        System.out.println(" Zeichnen-Methode fuer Linien");
    }
}

public class Zeichnen {
    private static Figur[] zeichenobjekte = new Figur[5];

    public static void main(String[] args) {
        System.out.println();

        zeichenobjekte[0] = new Kreis(20, 30, 10);
        zeichenobjekte[1] = new Rechteck(2, 78, 50, 50);
        zeichenobjekte[2] = new Kreis(99, 30, 10);
        zeichenobjekte[3] = new Linie(201, 44, 201, 66);
        zeichenobjekte[4] = new Linie(10, 50, 50, 50);

        for (Figur figur : zeichenobjekte) figur.zeichnen();
    }
}    

