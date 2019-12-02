package ch06;

import java.io.Console;

/**
 * Beispiel auf Seite 116
 * <p>
 * Dieses Beispiel funktioniert leider nicht aus einer IDE, da keine
 * Konsole mit der IDE verbunden ist. Wenn wir das vorliegende Programm
 * jedoch von einem Terminal aus starten, dann funktioniert es.
 */
public class ConsoleExample {

    public static void main(String[] args) {

        Console console = System.console();
        console.printf("Liebe Grüsse aus Bern.\n");
    }
}
