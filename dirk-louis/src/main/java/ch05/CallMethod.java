package ch05;

import edu.princeton.stdlib.StdOut;
import lombok.Data;

@SuppressWarnings("all")
public class CallMethod {

    /*
     * Java ist IMMER call-by-value
     */
    private static void increaseValue(int value) {
        value += 100;
    }

    private static void changeMember(final Member member) {
        // member = new Member(); // Zuweisung ist nicht erlaubt (final)
        member.setName("Daniel");
    }

    public static void main(String[] args) {

        int value = 57;
        StdOut.printf("Value: %d\n", value); // 57

        increaseValue(value);
        StdOut.printf("Value: %d\n", value); // 57

        Member member = new Member();
        StdOut.println(member);              // Hallo

        changeMember(member);
        StdOut.println(member);              // Daniel
    }

    @Data
    private static class Member {
        private String name = "Hallo";
    }
}
