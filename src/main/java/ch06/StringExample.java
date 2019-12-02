package ch06;

public class StringExample {

    public static void main(String[] args) {

        var x = 5;


        Integer s = 5;

        Integer t = s;
        System.out.println("s: " + s + ", t: " + t);

        t = 6;
        System.out.println("s: " + s + ", t: " + t);

        t = s;
        System.out.println("s: " + s + ", t: " + t);
    }
}
