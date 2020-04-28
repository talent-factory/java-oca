package lists;

public class Mounds {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        String s;
        for (int i = 0; i < 1_000; i++) {
            s = " " + i;
            sb.append(s);
        }
        System.out.println(sb);
    }
}
