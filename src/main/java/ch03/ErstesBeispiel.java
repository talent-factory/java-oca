package ch03;

@SuppressWarnings("all")
public class ErstesBeispiel {

    private final double PI = 3.14159;


    public static void main(String[] args) {

        String firstName = "Daniel";

        char zeichen = 'c';
        int ersteZahl = 0;                           // Deklaration
        int zweiteZahl = 0;
        final int ergebnis;

        float f = (float) 3.14;

        long l = 5;

        int i = (int) l;


        boolean niceWeather = false;

        if ( ersteZahl > 5 || zweiteZahl == 7) {

        }


        ersteZahl--; // Initialisierung
        zweiteZahl = 398444444;

        ergebnis = ersteZahl + zweiteZahl * 54444;       // Verwendung
        System.out.println(" 8754 - 398  = " + ergebnis);
    }
}

