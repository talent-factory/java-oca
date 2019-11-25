package ch06;

import java.io.PrintStream;
import java.util.Scanner;

public class Tastatureingabe {

    public static void main(String[] args) {

        PrintStream cons = System.out;  // Console cons = System.console();

        Scanner keyboard = new Scanner(System.in);

        try {
            cons.print(" Geben Sie Ihren Nachnamen ein: ");
            String name = keyboard.nextLine();

            cons.print(" Geben Sie Ihr Alter ein      : ");
            int alter = keyboard.nextInt();

            cons.print("\n");
            cons.printf(" %d Jahre?", alter);
            cons.printf(" Hast du auch nicht geflunkert, %s?\n", name);
        } catch (NumberFormatException e) {
            System.err.println("\n Fehler! Zahleneingabe kann nicht eingelesen werden.");
        }
    }
}
