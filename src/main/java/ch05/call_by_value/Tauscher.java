package ch05.call_by_value;

@SuppressWarnings("all")
public class Tauscher {

    void koordinatenTausch(Punkt[] pliste) {
        double tmp;

        for (int i = 0; i < pliste.length; i++) {

            // x und y vertauschen
            tmp = pliste[i].x;
            pliste[i].x = pliste[i].y;
            pliste[i].y = tmp;
        }
    }
}
