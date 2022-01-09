package _9inheritance;

import java.time.LocalDateTime;

interface Interviewer {

    int MIN_SAL = 9999;

    static void bookConferenceRoom(LocalDateTime dateTime, int duration) {
        System.out.println("Interview scheduled on:   " + dateTime);
        System.out.println("Book conference room for: " + duration + " hrs");
    }

    void conductInterview();

    default void submitInterviewStatus() {
        System.out.println(this);
        System.out.println(this.MIN_SAL);
        System.out.println(this.print());
    }

    String print();
}
