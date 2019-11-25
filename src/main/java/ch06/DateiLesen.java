package ch06;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class DateiLesen {

    public static void main(String[] args) throws IOException {

        try (FileReader eingabestream =
                     new FileReader("src/main/resources/john_maynard.txt")) {

            StringBuilder text = new StringBuilder(10);
            int gelesen;

            // lese Zeichen, bis Dateiende erreicht ist
            while (true) {
                gelesen = eingabestream.read();

                if (gelesen == -1)
                    break;
                else
                    text.append((char) gelesen);
            }
            System.out.print(text);
        } catch (FileNotFoundException ignored) {
        }

    }
}
