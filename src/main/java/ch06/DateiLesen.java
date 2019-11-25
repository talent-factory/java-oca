package ch06;

import java.io.FileReader;
import java.io.IOException;

public class DateiLesen {

    public static void main(String[] args) throws IOException {
        FileReader eingabestream = new FileReader("src/main/resources/john_maynard.txt");
        StringBuilder text = new StringBuilder(10);
        int gelesen;
        boolean ende = false;

        // lese Zeichen, bis Dateiende erreicht ist
        while (!ende) {
            gelesen = eingabestream.read();

            if (gelesen == -1)
                ende = true;
            else
                text.append((char) gelesen);
        }
        System.out.printf("\n");
        System.out.printf(text.toString());

        eingabestream.close();
    }
}
