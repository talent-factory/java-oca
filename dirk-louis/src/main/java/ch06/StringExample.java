package ch06;

/**
 * Verschiedene Beispiele aus dem Buch (s.132) und noch mehr...
 */
public class StringExample {

    public static void main(String[] args) {

        // Definieren einer Zeichenkette
        String text = "Dies ist ein Text";

        // Ein String kann NICHT verändert werden. Somit ist 'text' ein
        // neues Objekt geworden (s. Debugging)
        text = text + ", und noch mehr Text.";

        // Umwandung einer (String) Zahl in eine echte Zahl.
        String value = "1234";
        int intValue = Integer.parseInt(value);


    }
}
