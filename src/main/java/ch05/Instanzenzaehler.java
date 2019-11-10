package ch05;

@SuppressWarnings("all")
class IchZaehlMich {
    private static int m_klassenvariable = 0;
    private int m_instanzvariable = 0;

    IchZaehlMich() {
        m_instanzvariable++;
        m_klassenvariable++;
        System.out.print(" Inst.variable = " + m_instanzvariable);
        System.out.println("\t Klas.variable = " + m_klassenvariable);
    }

    /*
     * Vom Gebrauch dieser Methode wird seit Java 9 abgeraten,
     * weil es nur schwer vorherzusagen ist, wann und ob überhaupt
     * die Methode ausgeführt wird. Sie darf aber dennoch weiter
     * verwendet werden.
     *
     * Beim Kompilieren erscheint daher eine deprecated-Fehlermeldung.
     * Danach kann das Programm aber normal ausgeführt werden.
     */
    protected void finalize() {
        m_klassenvariable--;
        System.out.println(" Klas.variable = " + m_klassenvariable);
    }
}

@SuppressWarnings("all")
public class Instanzenzaehler {

    private static void erzeugeInstanzen() {
        IchZaehlMich instanz_1 = new IchZaehlMich();
        IchZaehlMich instanz_2 = new IchZaehlMich();
        IchZaehlMich instanz_3 = new IchZaehlMich();
    }

    public static void main(String[] args)
            throws InterruptedException {
        System.out.println("\n Instanzen erzeugen: \n");
        erzeugeInstanzen();

        System.out.println("\n Instanzen aufloesen: \n");
        System.gc();
        System.runFinalization();
    }
}
