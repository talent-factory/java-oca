package enums;

public class TestDays {

    public static void main(String[] args) {

        for (Days d : Days.values()) {
            System.out.println(d);
        }

        Days[] d2 = Days.values();
        System.out.println(d2[2]);
    }

    ;

    public enum Days {MON, TUE, WED}
}

