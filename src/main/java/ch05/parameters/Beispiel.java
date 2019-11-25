package ch05.parameters;

@SuppressWarnings("all")
public class Beispiel {

    int wert;

    int machWas(double para1, Dummy para2) {
        para1 = 0;
        para2.wert = 50;

        return 0;
    }
}
