package book.dietmar_ratz.ch18.s2.p6;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

@SuppressWarnings("all")
public class LiesURL {

    public static void main(String[] args) {
        try {
            URL u = new URI(args[0]).toURL();
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(u.openStream()));
            String zeile;
            while ((zeile = in.readLine()) != null)
                System.out.println(zeile);
            in.close();
        } catch (ArrayIndexOutOfBoundsException ae) {
            System.out.println("Aufruf: java LiesURL <URL>");
        } catch (MalformedURLException me) {
            System.out.println(args[0] + " ist keine zulaessige URL");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
