package book.dietmar_ratz.ch07.s6;

public class RefIntKlasse {

    public IntKlasse x;
    public double y;

    public RefIntKlasse(int u, int v) {
        x = new IntKlasse(u);
        y = v;
    }
}
