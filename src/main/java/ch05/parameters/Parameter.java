package ch05.parameters;

public class Parameter {

    public static void main(String[] args) {
        System.out.println();

        Beispiel hugo = new Beispiel();
        Dummy uebergabe = new Dummy();
        int ergebnis;
        double wert = 10.5;

        uebergabe.wert = 100;
        System.out.println(" Parameter vor  Aufruf: \t"
                + wert + "\t" + uebergabe.wert);
        ergebnis = hugo.machWas(wert, uebergabe);
        System.out.println(" Parameter nach Aufruf: \t"
                + wert + "\t" + uebergabe.wert);
    }
}
